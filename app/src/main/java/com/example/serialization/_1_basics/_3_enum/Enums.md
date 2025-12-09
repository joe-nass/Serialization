# Why Enums are supporting Serialization by Default?
1. Enums are just Labels
   An Enum has no "internal state" that matters for serialization. It is defined by its identity.
   - Live Object: Color.RED
   - Serialized Form: "RED"
   The serializer doesn't need to look inside Color.RED. It just grabs the name.

2. They are Singletons 
   - Every time you use Status.OPEN in your code, it is the exact same object in memory. You never create "new" instances of an Enum. 
   - Therefore, the serializer doesn't need to "reconstruct" an object (like allocating memory for a new User). 
   - It simply points to the pre-existing constant that already lives in memory.