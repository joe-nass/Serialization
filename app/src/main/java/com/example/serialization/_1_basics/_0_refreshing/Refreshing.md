# Serialization 
The process of converting a "live" object in your computer's memory into a format that can be stored or transmitted (like a string of text or a file).

# Deserialization
The reverse: taking that stored format and reconstructing it back into a live object.

# How `@Serializable` Works Under the Hood

When you add the `@Serializable` annotation to a class in Kotlin, you are flipping a switch that activates the **Kotlin Compiler Plugin**.

It is **not** just a passive label. It triggers a "ghostwriter" inside the compiler that automatically generates the necessary serialization code during the build process, avoiding the performance cost of runtime reflection.

---

## 1. The "Ghostwriter" (Compiler Plugin)

When the compiler sees `@Serializable`, it silently generates three specific things:

1.  **A "Shadow" Serializer Class:** A singleton usually named something like `YourClass$$serializer`.
2.  **The `serialize()` and `deserialize()` logic:** Hard-coded instructions on how to read/write every field.
3.  **A Bridge in the Companion Object:** A generated method to easily locate that serializer.

---

## 2. Code Comparison: "Before" vs "After"

To understand this, let's look at what you write versus what the compiler conceptually generates.

### What You Write
```kotlin
@Serializable
data class User(val name: String, val age: Int)
```

## What the Compiler Generates (Conceptually)
The compiler modifies your class to link it to the serializer and creates a hidden companion class to handle the work.

```kotlin
// 1. Your class is modified to link to the serializer
data class User(val name: String, val age: Int) {
    companion object {
        // The compiler adds this method so the framework can find the serializer
        fun serializer(): KSerializer<User> = User$$serializer
    }
}

// 2. A hidden "Shadow" class is created to handle the actual work
public object User$$serializer : KSerializer<User> {
    
    // A Schema that describes the data (names, types, order)
    override val descriptor: SerialDescriptor = ...

    // WRITING: The logic to turn Object -> JSON
    override fun serialize(encoder: Encoder, value: User) {
        val composite = encoder.beginStructure(descriptor)
        composite.encodeStringElement(descriptor, 0, value.name) // Field 0 is Name
        composite.encodeIntElement(descriptor, 1, value.age)     // Field 1 is Age
        composite.endStructure(descriptor)
    }

    // READING: The logic to turn JSON -> Object
    override fun deserialize(decoder: Decoder): User {
        val composite = decoder.beginStructure(descriptor)
        var name: String? = null
        var age: Int = 0
        
        // Loop through the data stream
        while (true) {
            when (val index = composite.decodeElementIndex(descriptor)) {
                0 -> name = composite.decodeStringElement(descriptor, 0)
                1 -> age = composite.decodeIntElement(descriptor, 1)
                -1 -> break // End of data
            }
        }
        composite.endStructure(descriptor)
        return User(name!!, age)
    }
}
```

---

### Most standard data types in Kotlin (String, Int, List, Map) work out of the box. However, kotlinx.serialization will fail either at _`compile time or runtime`_ if you try to serialize the following types without extra configuration.
## Computed Properties (No Backing Field)

```kotlin
@Serializable
data class User(val name: String, val age: Int) {
    val isAdult: Boolean get() = age >= 18
}
```

```kotlin
val user = User("John", 25)
println(json.encodeToString(user))
```

```json
{"name":"John","age":25}
```

## Inner Classes (Non-static nested classes)

```kotlin
@Serializable
data class Outer(val name: String) {
    @Serializable
    inner class Inner(val value: Int)
}
```

```kotlin
val outer = Outer("John")
val inner = outer.Inner(25)
println(json.encodeToString(inner))
```

```json
{"name":"John","value":25}
```

