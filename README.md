# OS Scheduling Problems

![Java](https://img.shields.io/badge/Java-E76F00?style=flat&logo=openjdk&logoColor=white)

A Java console program that demonstrates three classic operating system problems, each followed by a solution.

| Problem | Solution shown |
| --- | --- |
| Starvation | Aging |
| Overload | Limiting the load |
| Deadlock | Resource ordering (same lock order) |

## Run

```bash
javac -encoding UTF-8 -d build src/process/SchedulerProject.java
java -cp build process.SchedulerProject
```

`main` runs the deadlock solution. Remove the `//` in front of the other calls to run them. `deadlockProblem()` can freeze on purpose, because it creates a real deadlock.

## Preview

```text
--- Deadlock Solution (Resource Ordering) ---
P1 got A
P1 got B
P2 got A
P2 got B
Solution: No deadlock (same lock order)
```

## Tech

Java, `java.util` queues, threads and `synchronized` blocks
