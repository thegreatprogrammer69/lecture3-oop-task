# OOP Practice Task - December 31

## Part 1. Comparison table

| Feature | Inheritance | Composition | Aggregation |
|---|---|---|---|
| Relationship | IS-A | HAS-A (strong) | HAS-A (weak) |
| Meaning | One class extends another. | An object owns its parts. | An object uses independent parts. |
| Ownership | No part ownership. | The whole owns the part. | The part exists independently. |
| Object lifetime | One object with inherited behavior. | The part belongs to the whole. | The part can exist without the whole. |
| Java implementation | `extends` | An object created inside the owner. | A reference passed from outside. |
| Advantages | Code reuse and polymorphism. | Encapsulation and flexibility. | Parts can be reused and shared. |
| Disadvantages | Depends on the parent class. | Parts are harder to share. | Parts must be managed separately. |
| Example | A Dog is an Animal. | A Car has its own Engine. | A Group has Students. |

## Part 2. Code examples

1. **Inheritance:** Dog extends Animal. It uses the `eat()` method from Animal and overrides `makeSound()`.
2. **Composition:** Car creates and owns an Engine.
3. **Aggregation:** Group stores references to Student objects created outside the group. A student can belong to more than one group.

## How to run

Open the project in IntelliJ IDEA, mark `src` as the Sources Root and run `Main.java`.

Or compile and run in a terminal:

```bash
javac -d out src/Main.java src/inheritance/*.java src/composition/*.java src/aggregation/*.java
java -cp out Main
```

## Expected output

```text
Inheritance:
Animal is eating
Dog is barking

Composition:
Engine started
Car started

Aggregation:
Alex
Alex
```

<img width="371" height="343" alt="image" src="https://github.com/user-attachments/assets/cc88cd23-2d7a-4c02-810e-7fce8c9596a2" />
