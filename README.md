# Custom Exception Class in Java

This component demonstrates how to extend Java's core object capabilities to build domain-specific error tracking systems by designing a custom exception class.

## 🏗️ Structural Flow

* **Extending `Exception` vs. `RuntimeException`:** By inheriting from `java.lang.Exception`, `InvalidAgeException` becomes a **Checked Exception**. This forces a compile-time design agreement where methods must declare or immediate blocks must handle the condition.
* **Super Constructor Delegation:** The class invokes `super(message)` inside its constructor, safely routing custom message context up to the base `Throwable` error tracing framework so it integrates perfectly with standard tracking like `.getMessage()`.
