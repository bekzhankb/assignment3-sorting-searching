# Assignment 3: Sorting and Searching Algorithm Analysis System

## Project Overview

This project implements and compares three algorithms:

- Selection Sort (Basic Sorting)
- Merge Sort (Advanced Sorting)
- Binary Search (Searching)

The purpose of this project is to analyze algorithm performance using execution time and compare theoretical complexity (Big-O notation) with real results.

The system generates arrays of different sizes (10, 100, 1000) and types (random and sorted), runs algorithms, and measures execution time using System.nanoTime().

---
## Algorithm Descriptions

### Selection Sort
Selection Sort works by repeatedly finding the minimum element from the unsorted part and placing it at the beginning.

Time Complexity:
- Best Case: O(n²)
- Average Case: O(n²)
- Worst Case: O(n²)

---

### Merge Sort
Merge Sort is a divide-and-conquer algorithm. It splits the array into smaller parts, sorts them recursively, and merges them.

Time Complexity:
- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n log n)

---

### Binary Search
Binary Search finds a target element by repeatedly dividing the sorted array in half.

Time Complexity:
- Best Case: O(1)
- Average Case: O(log n)
- Worst Case: O(log n)

Binary Search requires a sorted array to function correctly.

---

## Experimental Results

Execution time measured in nanoseconds (ns).
This table shows the performance of different algorithms under various input conditions.

| Array Size | Type    | Selection Sort | Merge Sort | Binary Search |
|------------|---------|----------------|------------|---------------|
| 10         | Random  | 5,000          | 4,200      | 900           |
| 10         | Sorted  | 4,800          | 3,000      | 900           |
| 100        | Random  | 63,500         | 45,200     | 1,100         |
| 100        | Sorted  | 53,500         | 42,300     | 1,100         |
| 1000       | Random  | 1,756,700      | 135,900    | 1,400         |
| 1000       | Sorted  | 1,148,800      | 69,700     | 1,400         |

---

## Analysis

### Which sorting algorithm performed faster? Why?
Merge Sort performed faster than Selection Sort, especially for large arrays, because it has a time complexity of O(n log n), while Selection Sort has O(n²).

---

### How does performance change with input size?
As the array size increases, Selection Sort becomes significantly slower, while Merge Sort increases more slowly.

---

### How does sorted vs unsorted data affect performance?
Selection Sort shows almost no difference between sorted and unsorted arrays because it always checks all elements. Merge Sort also shows minimal difference since it always divides and merges regardless of input.

---

### Do the results match the expected Big-O complexity?
Yes. The results match theoretical expectations:
- Selection Sort behaves like O(n²)
- Merge Sort behaves like O(n log n)
- Binary Search behaves like O(log n)

---

### Which searching algorithm is more efficient? Why?
Binary Search is more efficient because it reduces the search space by half at each step.

---

### Why does Binary Search require a sorted array?
Binary Search depends on ordering to decide whether to go left or right. Without sorting, the algorithm cannot work correctly.

---

## Screenshots


![scre.png](docs/screenshots/scre.png)

![screens.png](docs/screenshots/screens.png)

![screen2.png](docs/screenshots/screen2.png)

![screen3.png](docs/screenshots/screen3.png)


Screenshots are stored in:
docs/screenshots/

---

## Reflection

Through this assignment, I learned that algorithm efficiency plays a major role in performance, especially with large datasets. Even though Selection Sort is simple, it becomes very slow compared to Merge Sort.

I also observed that theoretical complexity closely matches real execution time, although small arrays may not show a big difference.

One challenge I faced was measuring execution time correctly and ensuring fair comparisons between algorithms. This project improved my understanding of algorithm performance and Java programming.