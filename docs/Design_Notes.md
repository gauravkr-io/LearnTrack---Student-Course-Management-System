# Design Notes

## Why ArrayList instead of an array

An array has a fixed size that has to be decided when it is created. In LearnTrack we do not know how many students, courses or enrollments will be added, so an array would mean guessing a size or copying everything into a bigger array every time it fills up.

An `ArrayList` grows on its own as we call `add()`. It also gives us ready-made methods like `remove()`, `isEmpty()` and `size()`, so the code stays short and easy to read. The repositories keep their data in `ArrayList`s for this reason.

## Where static members are used and why

- `IdGenerator` keeps static counters (`studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`) and static methods like `getNextStudentId()`. The counter belongs to the whole program and not to one object, so every new student gets a different ID no matter which service creates it.
- `InputValidator` has only static methods such as `parseInt()` and `requireText()`. They do not need any object state, so we can call them directly without creating an object.
- `AppConstants` and `MenuOptions` hold `static final` values. These are fixed values shared by the whole application, so they live in one place instead of being typed again and again.
- `Student` has a `private static final` value for the text used when no email is given.

## Where inheritance is used and what we gained

`Person` is the base class with `id`, `firstName`, `lastName` and `email`. `Student` extends `Person` and only adds `batch` and `active`.

- The common fields and getters/setters are written once in `Person` and `Student` reuses them.
- `Student` constructors call `super(...)` to set up the `Person` part.
- `Student` overrides `getDisplayName()`. `Person` returns just the full name, while `Student` adds the batch. This is simple polymorphism, the same method call gives a different result depending on the object.
- If we add a `Trainer` later, it can extend `Person` too and reuse the same fields.

## Other small decisions

- Code is split into layers. `entity` holds the data classes, `repository` stores them in lists, `service` has the rules, and `Main` only shows menus, reads input and calls services.
- Students are never deleted. Deactivating sets `active = false`, as asked in the brief, and `removeStudent()` in the service does the same thing, so existing enrollments never point to a missing student.
- Invalid input throws `InvalidInputException` and missing records throw `EntityNotFoundException`. `Main` catches them and prints a short message, so the program does not crash.
