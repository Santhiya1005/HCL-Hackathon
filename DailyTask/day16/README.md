# Day 16 – Concurrency Essentials: Price Aggregator

## Project Overview
This project demonstrates Java concurrency concepts by fetching prices from three simulated suppliers. It compares sequential execution, ExecutorService with Callable, and CompletableFuture asynchronous execution.

## Concepts Covered
- Threads vs Executors
- Runnable vs Callable
- Future and Future.get()
- ExecutorService and thread pools
- CompletableFuture
- supplyAsync()
- thenApply()
- thenCombine()
- allOf()
- exceptionally()
- Exception handling in asynchronous tasks

## Project Structure
```text
Day16/
│
├── PriceAggregator.java
└── README.md
```

## Implementation

### 1. Sequential Execution
- Fetches prices from suppliers one after another.
- Handles supplier failures using try-catch.
- Takes more time because each task waits for the previous task.

### 2. ExecutorService + Callable
- Uses a fixed thread pool of three threads.
- Executes supplier requests concurrently.
- Callable returns price values.
- Future.get() retrieves the results.
- Handles failed tasks using ExecutionException.

### 3. CompletableFuture
- Uses supplyAsync() to execute supplier requests asynchronously.
- Uses allOf() to wait for all supplier tasks.
- Uses exceptionally() to handle supplier failures.
- Continues execution even if one supplier fails.

## Sample Supplier Details

| Supplier | Simulated Delay | Price |
|---|---:|---:|
| Supplier 1 | 2 seconds | ₹1,000 |
| Supplier 2 | 2 seconds | ₹950 |
| Supplier 3 | 1.5 seconds | Failure |

## Execution Time Comparison

| Approach | Expected Execution Time |
|---|---:|
| Sequential | 5.5 seconds |
| ExecutorService | 2 seconds |
| CompletableFuture | 2 seconds |

*Execution times are approximate and may vary depending on the system.*

## How to Run

### Prerequisites
- Java JDK 21 or later
- VS Code or any Java IDE

### Compile
```powershell
javac PriceAggregator.java
```

### Execute
```powershell
java PriceAggregator
```

## Expected Result
- Sequential execution takes longer.
- ExecutorService executes supplier tasks concurrently.
- CompletableFuture executes tasks asynchronously.
- Supplier failure is handled without crashing the complete program.
- Successfully fetched prices are aggregated.

## Key Learning Outcome
Learned how Java concurrency improves application performance by executing independent I/O-bound tasks concurrently and handling asynchronous failures effectively.

## Author
Java Concurrency Practice – Day 16