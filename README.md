# HelloCodex Java Calculator

A simple command-line calculator project built in Java. It demonstrates basic object-oriented organization by keeping arithmetic operations in a `Calculator` class and user interaction in `Main`.

## Features

- Addition, subtraction, multiplication, and division
- Reads two numbers and an operation from the user
- Handles division by zero with a clear message
- Reports invalid numeric input and unsupported operations
- Prints a greeting when the program starts

## Technologies Used

- Java
- `Scanner` from the Java standard library for console input
- `javac` and `java` for compiling and running

## Project Structure

```text
HelloCodex/
├── Main.java        # Program entry point and console interaction
├── Calculator.java  # Arithmetic operation methods
└── README.md        # Project documentation
```

## How to Compile and Run

Open a terminal in the project directory and compile both Java files:

```bash
javac Main.java Calculator.java
```

Then start the program:

```bash
java Main
```

Enter the first number, choose an operation (`+`, `-`, `*`, or `/`), and enter the second number when prompted.

## Example Output

```text
Hello Swejal! My first project using OpenAI Codex.
Enter the first number: 20
Enter an operation (+, -, *, /): +
Enter the second number: 10
Result: 30.0
```

For division by zero, the program displays:

```text
Cannot divide by zero.
```

## Author

Swejal Ghodkhande

## Repository

[https://github.com/swej13/HelloCodex](https://github.com/swej13/HelloCodex)
