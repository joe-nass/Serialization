# The @Contextual annotation 
it is basically Dependency Injection for Serializers.
Normally, when you annotate a class with @Serializable, the compiler hard-codes exactly how to serialize it. But sometimes, you cannot or do not want to hard-code the serializer.

## Use @Contextual when:
- You don't own the class: It comes from a third-party library (like java.util.Date, java.util.UUID, or a generic File object) so you can't add @Serializable to it.
- You want different formats in different situations: You might want Date to be a timestamp (Long) for your internal database but an ISO string ("2023-10-01") for your public API.

## How it works (The 3-Step Process)
Instead of the compiler deciding the serializer immediately, it defers the decision until runtime.
1. **Annotate:** Mark the property as @Contextual.
2. **Register:** Add the specific serializer to a SerializersModule.
3. **Configure:** Pass that module to your Json instance.