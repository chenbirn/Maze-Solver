# SpongeBob Maze Solver 🧽

A Java-based maze generation and solving system, featuring multiple search algorithms, client-server architecture, compression techniques, and a JavaFX GUI built with the MVVM pattern.

This project was developed as part of an Advanced Programming course and focuses on clean architecture, algorithm design, and system integration.

---

## 🚀 Overview

The system allows users to generate, solve, and interact with mazes through a graphical interface.

It combines:
- Maze generation algorithms
- Generic search algorithms
- Client-server communication
- Custom compression/decompression
- A SpongeBob-themed interactive UI

---

## 🧠 Core Concepts

- **Search Algorithms**: BFS, DFS, Best First Search  
- **Object-Oriented Design**: Abstraction, encapsulation, modularity  
- **Design Patterns**: Adapter, MVVM  
- **Concurrency**: Multi-threaded server handling multiple clients  
- **Streams**: Custom compression/decompression  
- **Separation of Concerns**: Clean layering between logic, UI, and communication  

---

## 🏗️ Architecture

The project is divided into several modules:

### 🔹 Maze Generation
Implements multiple maze generation strategies:
- `EmptyMazeGenerator`
- `SimpleMazeGenerator`
- `MyMazeGenerator`

---

### 🔹 Search Algorithms
A generic search framework:
- `ISearchable`, `ISearchingAlgorithm`
- `AState`, `ASearchingAlgorithm`, `Solution`

Algorithms implemented:
- **Breadth First Search (BFS)** – guarantees shortest path  
- **Depth First Search (DFS)** – explores deeply first  
- **Best First Search** – heuristic-based (e.g., Manhattan distance)  

---

### 🔹 Adapter Pattern
- `SearchableMaze` converts a Maze into a searchable problem  
👉 allows reuse of generic algorithms on maze data

---

### 🔹 Client-Server System
- Server generates and solves mazes
- Handles multiple clients using threads
- Uses strategy pattern for flexible server behavior

---

### 🔹 Compression
Custom streams:
- `MyCompressorOutputStream`
- `MyDecompressorInputStream`

👉 Efficiently reduce maze size for transmission

---

### 🔹 GUI (JavaFX + MVVM)
- Built using **MVVM architecture**
- Separates:
  - View (UI)
  - ViewModel (logic binding)
  - Model (data + algorithms)

🎨 Designed with a **SpongeBob theme** for a playful user experience

---

## 🛠️ Technologies

- Java
- JavaFX
- Maven
- JUnit
- Multithreading
- Sockets (Client-Server)
- Log4j2
