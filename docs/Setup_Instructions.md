# Setup Instructions

## JDK version used

I used OpenJDK 26.0.2.1 on macOS. You can check the version on your own machine with these two commands:

```
java -version
javac -version
```

Both should print a version number. If `javac` is not found, only a JRE is installed and you need to install a full JDK.

## Installing and checking Java

1. Download a JDK (I used OpenJDK) and install it.
2. Make sure the `bin` folder of the JDK is on your PATH. On macOS and Linux this is usually done by the installer or the package manager.
3. Open a new terminal and run `java -version` and `javac -version` to confirm.

## Hello World run

Before starting the project I wrote a small test program to confirm everything works. I saved this as `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Then I compiled and ran it from the terminal:

```
javac HelloWorld.java
java HelloWorld
```

`javac` created a file called `HelloWorld.class` (the bytecode) and `java` ran it. The output was:

```
Hello, World!
```

After this I was sure the JDK was set up properly and moved on to LearnTrack.
