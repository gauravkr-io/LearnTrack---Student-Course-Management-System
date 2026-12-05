# JVM Basics

## JDK, JRE and JVM

**JVM (Java Virtual Machine)** is the program that actually runs Java code. It reads bytecode and turns it into instructions that the computer's processor understands. Each operating system has its own JVM.

**JRE (Java Runtime Environment)** is the JVM plus the standard Java libraries (things like `String`, `ArrayList` and `Scanner`). It is what you need if you only want to run Java programs.

**JDK (Java Development Kit)** is the JRE plus the tools needed to write Java programs, mainly the `javac` compiler. If you want to develop in Java you install the JDK.

A simple way to remember it: JDK contains JRE, and JRE contains JVM.

## What is bytecode

When we run `javac Main.java`, the compiler does not produce machine code for our computer. It produces a `.class` file that contains bytecode. Bytecode is a set of instructions for the JVM, not for a real processor. The JVM reads this bytecode and runs it.

## Write once, run anywhere

Because Java is compiled to bytecode and not to machine code, the same `.class` file can run on any system that has a JVM. I can compile my program on a Mac and someone else can run the same compiled files on Windows or Linux without changing the code.

The only thing that differs between systems is the JVM itself. Each operating system has its own JVM that knows how to turn the same bytecode into instructions for that system. That is why Java programs are called portable.
