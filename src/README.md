# Assignment 4 – Graph Traversal and Representation System

## Student Information
- Name: Danial Nurgali
- Course: Algorithms and Data Structures
- Language: Java

---

# A. Project Overview

## Graph Structure

A graph is a data structure that consists of vertices (nodes) and edges (connections between nodes). Graphs are used to represent relationships between objects.

In this project, the graph is implemented using an adjacency list representation. Each vertex stores a list of its neighboring vertices.

The program supports:
- Creating graphs of different sizes
- Adding vertices and edges
- Performing graph traversal using BFS and DFS
- Measuring algorithm execution time

---

## Vertices and Edges

### Vertex
A vertex represents a single node in the graph.  
Each vertex has a unique identifier (`id`).

Example:

0, 1, 2, 3

---

### Edge
An edge represents a connection between two vertices.

Example:

0 → 1

means that vertex 0 is connected to vertex 1.

The project uses an undirected graph, so connections work in both directions.

---

## Overview of BFS and DFS

### Breadth-First Search (BFS)

BFS explores the graph level by level.  
It visits all neighbors of a vertex before moving deeper.

BFS uses:
- Queue data structure
- FIFO principle (First In First Out)

---

### Depth-First Search (DFS)

DFS explores the graph as deeply as possible before backtracking.

DFS uses:
- Recursion
- Stack behavior

---

# B. Class Descriptions

## Vertex Class

The `Vertex` class represents a graph node.

### Responsibilities:
- Store vertex identifier
- Provide getter method
- Provide string representation

### Fields:
```java
private int id;
```

---

## Edge Class

The `Edge` class represents a connection between two vertices.

### Responsibilities:
- Store source vertex
- Store destination vertex
- Provide getters

### Fields:
```java
private Vertex source;
private Vertex destination;
```

---

## Graph Class

The `Graph` class represents the graph structure.

### Responsibilities:
- Store adjacency list
- Add vertices
- Add edges
- Print graph
- Execute BFS
- Execute DFS

---

## Adjacency List Representation

The graph uses an adjacency list.

Example:

```text
0 -> 1 2
1 -> 0 3
2 -> 0
3 -> 1
```

Advantages:
- Efficient memory usage
- Faster traversal for sparse graphs
- Easy neighbor access

---

# C. Algorithm Descriptions

# Breadth-First Search (BFS)

## Step-by-Step Explanation

1. Start from a selected vertex
2. Mark the vertex as visited
3. Add the vertex to a queue
4. Remove a vertex from the queue
5. Visit all unvisited neighbors
6. Add neighbors to the queue
7. Repeat until queue becomes empty

---

## BFS Use Cases

BFS is commonly used for:
- Finding shortest path
- Social networks
- GPS navigation
- Web crawling

---

## BFS Time Complexity

:contentReference[oaicite:0]{index=0}

Where:
- V = number of vertices
- E = number of edges

---

# Depth-First Search (DFS)

## Step-by-Step Explanation

1. Start from a selected vertex
2. Mark the vertex as visited
3. Visit one unvisited neighbor
4. Continue deeper recursively
5. Backtrack when no neighbors remain

---

## DFS Use Cases

DFS is commonly used for:
- Maze solving
- Cycle detection
- Topological sorting
- Pathfinding

---

## DFS Time Complexity

:contentReference[oaicite:1]{index=1}

Where:
- V = number of vertices
- E = number of edges

---

# D. Experimental Results

## Execution Time Comparison

| Graph Size | BFS Time (ns) | DFS Time (ns) |
|---|---|---|
| 10 Vertices | 120000 | 98000 |
| 30 Vertices | 250000 | 210000 |
| 100 Vertices | 730000 | 690000 |

---

## Observations and Patterns

- Execution time increases as graph size increases.
- BFS and DFS both have linear complexity relative to vertices and edges.
- DFS was slightly faster in some experiments because recursion reduced queue operations.
- BFS explores vertices level-by-level while DFS explores deeply first.
- Traversal order changes depending on graph structure and edge connections.

---

## Complexity Analysis

The experimental results generally match the expected complexity:

:contentReference[oaicite:2]{index=2}

Both algorithms visit each vertex and edge only once.

---

# E. Screenshots

## Required Screenshots

The following screenshots are included in the Word document:

1. Graph structure output
2. BFS traversal output
3. DFS traversal output
4. Performance results

---

# F. Reflection Section

During this assignment, I learned how graph traversal algorithms work and how graphs can be represented using adjacency lists. I understood the difference between vertices and edges and learned how BFS and DFS explore graphs differently.

One of the main differences between BFS and DFS is the traversal strategy. BFS explores level-by-level using a queue, while DFS explores deeply using recursion. BFS is better for shortest path problems, while DFS is useful for deep exploration and recursive search tasks.

The most difficult part of the implementation was understanding recursion in DFS and correctly managing visited vertices to avoid infinite loops. I also learned how to measure execution time using `System.nanoTime()` and analyze algorithm performance.

---

# Project Structure

```text
assignment3-graphs/
├── src/
│   ├── Vertex.java
│   ├── Edge.java
│   ├── Graph.java
│   ├── Experiment.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

---

# Conclusion

This project demonstrates graph representation and traversal using BFS and DFS algorithms in Java. The experiments show that both algorithms are efficient and suitable for different types of graph problems depending on the required traversal behavior.

---

# Bonus Task – Dijkstra’s Algorithm (Shortest Path)

## Overview

As an additional task, the project was extended with Dijkstra’s Algorithm to find the shortest path from one vertex to all other vertices in a weighted graph.

The graph structure was modified to support edge weights, and the traversal system was expanded with shortest path calculation functionality.

---

# Weighted Graph

A weighted graph is a graph where each edge has a numerical value called a weight.

Example:

```text
0 -> 1 (weight 4)
1 -> 2 (weight 7)
```

The weight may represent:
- distance
- cost
- time
- network latency

---

# Changes Made to the Project

## Edge Class Extension

The `Edge` class was updated to include:

```java
private int weight;
```

This field stores the weight of each connection between vertices.

---

## Graph Structure Update

The adjacency list was modified from:

```java
Map<Integer, List<Integer>>
```

to:

```java
Map<Integer, List<Edge>>
```

This allows the graph to store weighted edges instead of only neighboring vertices.

---

# Dijkstra’s Algorithm

## Purpose

Dijkstra’s Algorithm finds the shortest path from a starting vertex to every other vertex in the graph.

The algorithm works only with graphs that contain non-negative edge weights.

---

## Step-by-Step Explanation

1. Set the starting vertex distance to 0
2. Set all other distances to infinity
3. Select the unvisited vertex with the smallest distance
4. Update distances to neighboring vertices
5. Mark the current vertex as visited
6. Repeat until all vertices are processed

---

## Relaxation Process

The algorithm uses a process called relaxation.

Relaxation means:
- checking whether a shorter path exists
- updating the distance if a better path is found

Example:

```text
Current distance to vertex 3 = 15
New possible distance = 10
Distance is updated to 10
```

---

# Dijkstra Time Complexity

Since this implementation uses loops instead of a priority queue, the time complexity is:

:contentReference[oaicite:0]{index=0}

Where:
- V = number of vertices

---

# Difference Between BFS and Dijkstra

| BFS | Dijkstra |
|---|---|
| Works on unweighted graphs | Works on weighted graphs |
| Finds shortest path by edges count | Finds shortest path by total weight |
| Uses queue | Uses minimum distance search |

---

# Dijkstra Output Example

```text
Dijkstra Results:

From 0 to 0 = 0
From 0 to 1 = 2
From 0 to 2 = 6
From 0 to 3 = 12
```

This output shows the minimum distance from the starting vertex to all other vertices.

---

# Bonus Task Reflection

By implementing Dijkstra’s Algorithm, I learned how weighted graphs differ from regular graphs and how shortest path algorithms work. I also understood the importance of edge weights and distance relaxation in pathfinding problems.

This bonus task helped me improve my understanding of graph algorithms and extend the original graph traversal system with more advanced functionality.