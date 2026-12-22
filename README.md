# OS Scheduling Problems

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

## Tech

Java, `java.util` queues, threads and `synchronized` blocks
