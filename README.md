# LeetCode Easy Practice

Java solutions for LeetCode easy problems.

## Branch

Current branch: `main`. The latest committed solution is **Remove Element**. The workspace also includes **Search Insert Position** and a Java compile-and-run script.

## Solutions

| Problem | Implementation |
| --- | --- |
| [Two Sum](./Arrays/two-sum/TwoSum.java) | Brute-force pair search |
| [Remove Duplicates from Sorted Array](./Arrays/RemoveDuplicatesFromArray/RemoveDuplicatesSolution.java) | Two in-place two-pointer approaches |
| [Remove Element](./Arrays/RemoveElement/RemoveElement.java) | Two in-place approaches |
| [Search Insert Position](./Arrays/SearchInsertPosition/SearchInsertPosition.java) | Binary search |

Each problem folder contains its solution and, where available, a README with the problem statement.

## Compile and run a solution

From the repository root in PowerShell, pass the Java source path to `run-java.bat`:

```powershell
.\run-java.bat .\Arrays\RemoveElement\RemoveElement.java
```

The script compiles the source, runs its `main` method, and saves the program output as `output.txt` beside the source. It detects a declared Java package and launches the fully qualified class; sources without a package are supported too.
