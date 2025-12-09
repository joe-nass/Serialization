package com.example.serialization.advanced.complex

import kotlinx.serialization.Contextual
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

// ==========================================
// 1. The "Third-Party" Data Type (Contextual)
// ==========================================
// Imagine this is a class you can't annotate with @Serializable (e.g., from a library)
data class Color(val hex: String)

// We write a custom serializer for it
object ColorSerializer : KSerializer<Color> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("Color", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: Color) = encoder.encodeString(value.hex)
    override fun deserialize(decoder: Decoder): Color = Color(decoder.decodeString())
}

// ==========================================
// 2. The Polymorphic Hierarchies
// ==========================================

// --- Hierarchy A: UI Components ---
interface UIComponent

@Serializable
@SerialName("ui.text") // Custom name for JSON discriminator
data class TextComponent(
    val content: String,
    @Contextual val color: Color // Uses Contextual serializer
) : UIComponent

@Serializable
@SerialName("ui.image")
data class ImageComponent(val url: String) : UIComponent

@Serializable
@SerialName("ui.column")
data class ColumnComponent(
    // Recursive Polymorphism: A column contains a list of UIComponents
    val children: List<UIComponent>
) : UIComponent

@Serializable
@SerialName("ui.button")
data class ButtonComponent(
    val label: String,
    val action: Action // Nested Polymorphism: Reference to Hierarchy B
) : UIComponent

// --- Hierarchy B: Actions ---
interface Action

@Serializable
@SerialName("action.toast")
data class ShowToast(val message: String) : Action

@Serializable
@SerialName("action.navigate")
data class Navigate(val destination: String) : Action

// ==========================================
// 3. The Root Container
// ==========================================
@Serializable
data class ScreenResponse(
    val screenName: String,
    val layout: UIComponent
)

// ==========================================
// 4. The Complex Serializers Module
// ==========================================
val uiModule = SerializersModule {
    // Register Hierarchy A
    polymorphic(UIComponent::class) {
        subclass(TextComponent::class)
        subclass(ImageComponent::class)
        subclass(ColumnComponent::class)
        subclass(ButtonComponent::class)
    }

    // Register Hierarchy B
    polymorphic(Action::class) {
        subclass(ShowToast::class)
        subclass(Navigate::class)
    }

    // Register Contextual Serializer for Color
    contextual(Color::class, ColorSerializer)
}

// ==========================================
// 5. Execution
// ==========================================
val json = Json {
    serializersModule = uiModule
    prettyPrint = true
    classDiscriminator = "type" // The JSON key used to distinguish classes
}

fun main() {
    // Constructing a deep, recursive object graph
    val screen = ScreenResponse(
        screenName = "HomePage",
        layout = ColumnComponent(
            children = listOf(
                TextComponent("Welcome Back!", Color("#000000")),
                ImageComponent("https://logo.png"),
                ColumnComponent( // Nested Column
                    children = listOf(
                        TextComponent("Sub-section", Color("#888888")),
                        ButtonComponent("Click Me", ShowToast("Hello World"))
                    )
                ),
                ButtonComponent("Go Settings", Navigate("/settings"))
            )
        )
    )

    // Encode
    val string = json.encodeToString(screen)
    println("--- Serialized JSON ---")
    println(string)

    // Decode
    val decoded = json.decodeFromString<ScreenResponse>(string)
    println("\n--- Type Verification ---")
    val rootColumn = decoded.layout as ColumnComponent
    println("Root layout is Column? ${decoded.layout is ColumnComponent}")
    println("Number of children: ${rootColumn.children.size}")

    val nestedButton = rootColumn.children.last() as ButtonComponent
    println("Last child action type: ${nestedButton.action}")
}