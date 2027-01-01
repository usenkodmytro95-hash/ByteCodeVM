# ByteCodeVM

A small learning project in Java: building a simple bytecode virtual machine step by step, starting from the basics.

## Current state

Work in progress.

- `uByte`: an unsigned byte implemented on top of `boolean[8]`
- Bit-level arithmetic (addition, subtraction, multiplication, division)
- A stack and a simple processor

## Goals

- Understand how numbers and arithmetic work at the bit level
- Understand how a virtual machine executes bytecode
- Practice Git, testing and automation

## How to run

Requires JDK 17 or newer.

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```
