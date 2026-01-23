# Visual Transit Simulator (VTS)

## Project Overview

The Visual Transit Simulator (VTS) is a modular, web-based transit simulation system that models vehicle and passenger movement across a real-world geographic area. In this project, I work with and extend an existing simulation framework that represents public transit behavior around the University of Minnesota campus.

The simulator focuses on modeling how vehicles operate along predefined transit lines, how passengers are generated and served at stops, and how system state evolves over discrete time steps. Through this project, I explore object-oriented design, system decomposition, and simulation-driven state management in a realistic transportation domain.

Rather than treating the system as a black box, I approach VTS as an evolving software system: understanding its architecture, refactoring core abstractions, and incrementally adding new features that improve realism, extensibility, and observability.

## System Architecture

The VTS system is composed of two loosely coupled modules:

- **Simulator Module**: a Java-based backend responsible for executing the simulation logic, maintaining system state, and advancing the simulation over time.
- **Visualization Module**: a browser-based frontend implemented in JavaScript and HTML that renders the simulation state and provides user interaction.

The two modules communicate through WebSocket connections, allowing the simulator to push real-time updates to the visualization layer. This separation enables a clear boundary between simulation logic and presentation, making the system easier to extend and reason about.
## Simulation Model

At the core of the simulator is a set of model classes that represent real-world transit concepts, including vehicles, routes, stops, passengers, and lines.

- **Vehicles** (buses and trains) operate along a transit line.
- A **line** consists of an outbound route and an inbound route, forming a complete service loop.
- **Routes** define ordered sequences of stops, while **stops** serve as passenger generation and service points.
- The simulation advances in discrete time units, during which vehicles move, passengers are created probabilistically, and boarding and alighting events occur.

Each vehicle maintains its own progression along a route, while stops may be shared across multiple vehicles serving the same line. Vehicles complete at most one full loop (outbound + inbound) before exiting the simulation.
## Configuration-Driven Simulation

The behavior of the simulation is driven by a configuration file, which defines transit lines, routes, stops, and passenger arrival probabilities. This design allows the simulation to be reconfigured without modifying source code, enabling experimentation with different transit layouts and demand patterns.

Routes are defined in inbound–outbound pairs to ensure realistic vehicle circulation. While the terminal stops of paired routes share locations, intermediate stops may differ, reflecting asymmetric transit paths commonly seen in real-world systems.

## Running the System

The simulator module runs as a containerized web server, while the visualization module runs in the browser. The simulator must be started first, after which the visualization interface connects to it via WebSocket.

This deployment model reflects real-world web applications, where backend services and frontend clients are developed and evolved independently.
## Execution Workflow

The system follows an event-driven execution model. When the visualization interface loads, it establishes a WebSocket connection to the simulator, triggering session initialization on the backend.

User interactions—such as starting, pausing, or resuming the simulation—are sent as JSON-based commands. The simulator processes these commands, updates the simulation state, and streams updated state information back to the visualization module in real time.
# Visual Transit Simulator (VTS)

## Project Overview

The Visual Transit Simulator (VTS) is a modular, web-based transit simulation system that models vehicle and passenger movement across a real-world geographic area. In this project, I work with and extend an existing simulation framework that represents public transit behavior around the University of Minnesota campus.

The simulator focuses on modeling how vehicles operate along predefined transit lines, how passengers are generated and served at stops, and how system state evolves over discrete time steps. Through this project, I explore object-oriented design, system decomposition, and simulation-driven state management in a realistic transportation domain.

Rather than treating the system as a black box, I approach VTS as an evolving software system: understanding its architecture, refactoring core abstractions, and incrementally adding new features that improve realism, extensibility, and observability.

## System Architecture

The VTS system is composed of two loosely coupled modules:

- **Simulator Module**: a Java-based backend responsible for executing the simulation logic, maintaining system state, and advancing the simulation over time.
- **Visualization Module**: a browser-based frontend implemented in JavaScript and HTML that renders the simulation state and provides user interaction.

The two modules communicate through WebSocket connections, allowing the simulator to push real-time updates to the visualization layer. This separation enables a clear boundary between simulation logic and presentation, making the system easier to extend and reason about.
## Simulation Model

At the core of the simulator is a set of model classes that represent real-world transit concepts, including vehicles, routes, stops, passengers, and lines.

- **Vehicles** (buses and trains) operate along a transit line.
- A **line** consists of an outbound route and an inbound route, forming a complete service loop.
- **Routes** define ordered sequences of stops, while **stops** serve as passenger generation and service points.
- The simulation advances in discrete time units, during which vehicles move, passengers are created probabilistically, and boarding and alighting events occur.

Each vehicle maintains its own progression along a route, while stops may be shared across multiple vehicles serving the same line. Vehicles complete at most one full loop (outbound + inbound) before exiting the simulation.
## Configuration-Driven Simulation

The behavior of the simulation is driven by a configuration file, which defines transit lines, routes, stops, and passenger arrival probabilities. This design allows the simulation to be reconfigured without modifying source code, enabling experimentation with different transit layouts and demand patterns.

Routes are defined in inbound–outbound pairs to ensure realistic vehicle circulation. While the terminal stops of paired routes share locations, intermediate stops may differ, reflecting asymmetric transit paths commonly seen in real-world systems.

## Running the System

The simulator module runs as a containerized web server, while the visualization module runs in the browser. The simulator must be started first, after which the visualization interface connects to it via WebSocket.

This deployment model reflects real-world web applications, where backend services and frontend clients are developed and evolved independently.
## Execution Workflow

The system follows an event-driven execution model. When the visualization interface loads, it establishes a WebSocket connection to the simulator, triggering session initialization on the backend.

User interactions—such as starting, pausing, or resuming the simulation—are sent as JSON-based commands. The simulator processes these commands, updates the simulation state, and streams updated state information back to the visualization module in real time.
## Running the Project

The Visual Transit Simulator consists of two components that must be started in sequence: the simulator backend and the visualization frontend.

### Prerequisites
- Java (JDK 8 or later)
- Gradle
- A Unix-like environment (Linux or macOS)
- A modern web browser

### Step 1: Start the Simulator Module
The simulator module runs as a containerized web server responsible for executing the simulation logic.

From the root directory of the project, run:

```bash
./gradlew appRun
