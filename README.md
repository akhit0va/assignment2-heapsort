# Assignment 2 - Heap Sort

This repository contains the implementation of **Heap Sort** as part of *Assignment 2: Algorithmic Analysis and Peer Code Review*.  
The project includes algorithm implementation, performance tracking, benchmarking, unit testing, and analysis documentation.

---

## 📂 Repository Structure

assignment2-heapsort/
├── src/main/java/
│ ├── algorithms/HeapSort.java # Heap Sort implementation
│ ├── metrics/PerformanceTracker.java # Performance metrics collection
│ └── cli/BenchmarkRunner.java # Command-line interface for benchmarks
├── src/test/java/
│ └── algorithms/HeapSortTest.java # Unit tests
├── docs/
│ ├── analysis-report.pdf # Analysis report (theory + results)
│ └── performance-plots/ # Benchmark plots and screenshots
├── README.md
└── pom.xml # Maven build configuration


---

## 🚀 How to Run

1. Compile and run benchmarks:

   ```bash
   mvn clean install
   java -cp target/classes cli.BenchmarkRunner
Enter an array size when prompted.
The program will generate a random array, sort it using Heap Sort, and display metrics.

✅ Features
In-place Heap Sort algorithm

Performance tracking (comparisons, swaps, execution time)

CLI interface for user input and benchmarking

Unit tests with JUnit5 for correctness

Ready for optimization and peer analysis

📊 Assignment Goals
Implement Heap Sort algorithm with performance tracking

Analyze asymptotic complexity (O, Ω, Θ)

Run empirical benchmarks and validate theory

Provide peer code review for partner’s algorithm

Submit analysis report with results and optimizations

👩‍💻 Author
Student: Shugyla Akhit

Pair 2, Student B — Heap Sort Implementation