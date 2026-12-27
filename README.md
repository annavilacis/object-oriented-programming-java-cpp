# Object-Oriented Programming — Java & C++

Two collaborative object-oriented programming projects developed for the Object-Oriented Programming course at Universitat Pompeu Fabra (UPF) in 2024 and 2025.

The projects demonstrate the progressive design and implementation of object-oriented systems in Java, followed by corresponding C++ implementations. The two applications address different domains: a Logo-style graphics interpreter and a linear regression framework.

## Projects

### 1. Logo Interpreter and Turtle Graphics (2024)

A Logo-style programming environment that models a virtual turtle, instructions, programs, functions and an interpreter. The Java implementation progressively incorporates graphics rendering using Swing and AWT.

| Lab | Focus |
| --- | --- |
| [Lab 1](logo-interpreter/lab-01/) | Basic Java classes for turtle instructions and movement |
| [Lab 2](logo-interpreter/lab-02/) | Class diagram implementation, programs and instruction validation |
| [Lab 3](logo-interpreter/lab-03/) | Inheritance, polymorphism and interpretation of instructions |
| [Lab 4](logo-interpreter/lab-04/) | Drawing Logo programs on screen using Swing/AWT |
| [Lab 5](logo-interpreter/lab-05/) | Object-oriented implementation in C++ |

### 2. Linear Regression Framework (2025)

A supervised learning application designed using object-oriented abstractions for vectors, records, datasets, models and learning algorithms. The project implements linear regression, data standardization, gradient descent and stochastic gradient descent in Java and C++.

| Lab | Focus |
| --- | --- |
| [Lab 1](linear-regression-framework/lab-01/) | Vector operations and records |
| [Lab 2](linear-regression-framework/lab-02/) | Datasets, standardization and class relationships |
| [Lab 3](linear-regression-framework/lab-03/) | Linear regression, supervised learner and model abstraction |
| [Lab 4](linear-regression-framework/lab-04/) | Abstract learning algorithms, gradient descent and stochastic gradient descent |
| [Lab 5](linear-regression-framework/lab-05/) | C++ implementation of the supervised learning framework |

## Key concepts

- Encapsulation, inheritance and polymorphism
- Abstract classes and object-oriented design
- Class diagrams and composition
- Separation of responsibilities across classes
- Java and C++ programming
- Graphics and instruction interpretation
- Dataset preprocessing, linear regression and optimization

## Repository structure

```text
object-oriented-programming-java-cpp/
├── logo-interpreter/
│   ├── lab-01/
│   ├── lab-02/
│   ├── lab-03/
│   ├── lab-04/
│   └── lab-05/
├── linear-regression-framework/
│   ├── lab-01/
│   ├── lab-02/
│   ├── lab-03/
│   ├── lab-04/
│   └── lab-05/
└── README.md
```

The lab directories are separate snapshots of the progressive implementations. Some classes appear in multiple directories intentionally so each stage retains its original source files and context. Original lab reports are included where available.

## Exploring the final implementations

Each lab should be compiled separately because several classes share names across the successive lab versions.

### Java

The final Java implementations are in Lab 4 of each project. With a JDK installed, from the repository root:

```bash
cd logo-interpreter/lab-04
javac *.java
java TestLogo
```

The Logo graphical demo requires a desktop graphical environment.

For the linear regression project, from the repository root:

```bash
cd linear-regression-framework/lab-04
javac *.java
java TestLearner
```

### C++

The C++ implementations are in Lab 5. Compile each test program with a compatible C++ compiler (GCC/G++ recommended, since the learner uses a GCC-specific header).

From the repository root:

```bash
cd logo-interpreter/lab-05
g++ -std=c++17 TestLogo.cpp -o test-logo
./test-logo
```

For linear regression:

```bash
cd linear-regression-framework/lab-05
g++ -std=c++17 TestLearner.cpp -o test-learner
./test-learner
```

Both C++ test source files passed a GCC C++17 syntax check when preparing this portfolio. The Java implementations and runtime behavior have not been independently validated for this presentation.

## Academic context

Both projects were developed collaboratively as original academic coursework. The source files and available lab reports are preserved without content modifications. Reports are in Catalan. The source collection retains the progressive stages of each project while excluding local IDE settings, Git metadata, generated debug artifacts and unrelated exam practice.
