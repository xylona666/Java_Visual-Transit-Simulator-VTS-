# Visual Transit Simulator (VTS)

A Java simulation of buses and trains moving around the University of Minnesota campus, with a browser view that updates in real time over WebSocket.

> Team project for CSCI 3081W (Program Design & Development), University of Minnesota. We extended a course-provided simulation framework with new features, refactorings and unit tests. Built with Thomas and Scarlett.

![VTS screenshot](images/vts_iteration_1.png)

## What it does
- Models **lines, routes, stops, vehicles and passengers**. Each line is an outbound route plus an inbound route; a vehicle runs at most one full loop and then leaves the simulation.
- Advances in **discrete time steps**: each tick, vehicles move, passengers arrive at stops at random, and boarding and alighting happen.
- Is **configured by a file** (`config.txt`): lines, stops and passenger arrival probabilities can change without touching the code.
- Lets the **browser control the run**: start, pause and resume go to the server as JSON commands over WebSocket, and the server streams the new state back.

## Design
| Area | Classes | Idea |
|---|---|---|
| Vehicles | `Vehicle` → `Bus`, `Train` | Shared base class, type-specific behaviour |
| Passenger arrivals | `PassengerGenerator` → `RandomPassengerGenerator`, `PassengerFactory` | Swappable generation strategy, factory for passengers |
| Boarding & alighting | `PassengerLoader`, `PassengerUnloader` | Kept out of `Vehicle` so each class has one job |
| Fleet | `StorageFacility` | Caps how many buses and trains can be in service |
| Server | `SimulatorCommand` → `StartCommand`, `PauseCommand`, `UpdateCommand`, … | Command pattern: one class per WebSocket message |

UML: [model](docs/diagrams/UML-Model.jpg) · [web server](docs/diagrams/UML-WebServer.jpg)

## Tech stack
Java · Gradle · WebSocket · JUnit · Checkstyle (Google style) · JavaScript/HTML

## Run it
```bash
./gradlew appRun      # starts the simulator server
./gradlew test        # unit tests
./gradlew javadoc     # API docs in app/doc/
```
Then open the visualization page in a browser; it connects to the server over WebSocket.
