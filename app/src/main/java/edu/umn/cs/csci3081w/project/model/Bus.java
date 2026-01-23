package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

/**
 * A Bus class that extends the Vehicle class.
 * This class simulates the behavior of a bus that moves along a line,
 * loads/unloads passengers at stops, and keeps track of CO2 emissions.
 */
public class Bus extends Vehicle {
  public static final String BUS_VEHICLE = "BUS_VEHICLE";
  public static final double SPEED = 0.5;
  public static final int CAPACITY = 60;
  protected Line line;
  private double distanceRemaining;
  private Stop nextStop;
  public static int co2 = 0;

  /**
   * Constructor for a bus.
   *
   * @param id       bus identifier
   * @param line     line containing outbound and inbound routes
   * @param capacity capacity of the bus
   * @param speed    speed of the bus
   * @param co2      CO2 emissions factor for the bus
   */
  public Bus(int id, Line line, int capacity, double speed, int co2) {
    super(id, capacity, speed, new PassengerLoader(), new PassengerUnloader(), co2);
    this.line = line;
    this.distanceRemaining = 0;
    this.nextStop = line.getOutBoundRoute().getnextStop();
    this.co2 = 0;
    setName(line.getOutBoundRoute().getName() + id);
    setPosition(new Position(nextStop.getPosition().getLongitude(),
        nextStop.getPosition().getLatitude()));
  }

  /**
   * Reports the statistics of the bus including passengers, position, and CO2 emissions.
   *
   * @param out the output stream for printing bus information
   */
  public void report(PrintStream out) {
    out.println("####Bus Info Start####");
    out.println("ID: " + getId());
    out.println("Name: " + getName());
    out.println("Speed: " + getSpeed());
    out.println("Capacity: " + getCapacity());
    out.println("Position: " + (getPosition().getLatitude() + "," + getPosition().getLongitude()));
    out.println("Distance to next stop: " + distanceRemaining);
    out.println("****Passengers Info Start****");
    out.println("Num of passengers: " + getPassengers().size());
    out.println("Co2: " + getCo2());
    for (Passenger pass : getPassengers()) {
      pass.report(out);
    }
    out.println("****Passengers Info End****");
    out.println("####Bus Info End####");
  }

  /**
   * Checks if the bus trip is complete.
   *
   * @return true if both outbound and inbound routes are at the end, otherwise false
   */
  public boolean isTripComplete() {
    return line.getOutBoundRoute().isAtEnd() && line.getInBoundRoute().isAtEnd();
  }

  /**
   * Loads a passenger onto the bus.
   *
   * @param newPassenger the new passenger to load onto the bus
   * @return the number of passengers loaded
   */
  public int loadPassenger(Passenger newPassenger) {
    return getPassengerLoader().loadPassenger(newPassenger, getCapacity(), getPassengers());
  }

  /**
   * Calculates the CO2 emissions for the bus based on the number of passengers.
   *
   * @return the CO2 emissions value
   */
  public int getCo2() {
    return 2 * getPassengers().size() + 2;
  }

  /**
   * Moves the bus along its route and updates its position.
   */
  public void move() {
    for (Passenger passenger : getPassengers()) {
      passenger.pasUpdate();
    }

    double speed = updateDistance();
    if (!isTripComplete() && distanceRemaining <= 0) {
      int passengersHandled = handleBusStop();
      if (passengersHandled >= 0) {
        distanceRemaining = 0;
      }
      toNextStop();
    }

    Route currentRoute = line.getOutBoundRoute();
    if (line.getOutBoundRoute().isAtEnd()) {
      if (line.getInBoundRoute().isAtEnd()) {
        return;
      }
      currentRoute = line.getInBoundRoute();
    }
    Stop prevStop = currentRoute.prevStop();
    Stop nextStop = currentRoute.getnextStop();
    double distanceBetween = currentRoute.getNextStopDistance();

    double ratio;
    if (distanceBetween - 0.00001 < 0) {
      ratio = 1;
    } else {
      ratio = distanceRemaining / distanceBetween;
      if (ratio < 0) {
        ratio = 0;
        distanceRemaining = 0;
      }
    }

    double newLongitude = nextStop.getPosition().getLongitude() * (1 - ratio)
        + prevStop.getPosition().getLongitude() * ratio;
    double newLatitude = nextStop.getPosition().getLatitude() * (1 - ratio)
        + prevStop.getPosition().getLatitude() * ratio;
    setPosition(new Position(newLongitude, newLatitude));
  }

  /**
   * Updates the simulation state for this bus.
   */
  public void update() {
    move();
  }

  /**
   * Unloads passengers from the bus at the current stop.
   *
   * @return the number of passengers unloaded
   */
  private int unloadPassengers() {
    return getPassengerUnloader().unloadPassengers(getPassengers(), nextStop);
  }

  /**
   * Handles loading and unloading passengers at a bus stop.
   *
   * @return the total number of passengers handled (loaded/unloaded)
   */
  private int handleBusStop() {
    int passengersHandled = 0;
    passengersHandled += unloadPassengers();
    passengersHandled += nextStop.loadPassengers(this);

    if (passengersHandled != 0) {
      distanceRemaining = 0;
    }
    return passengersHandled;
  }

  /**
   * Switches to the next stop along the bus route.
   */
  private void toNextStop() {
    currentRoute().nextStop();
    if (!isTripComplete()) {
      nextStop = currentRoute().getnextStop();
      distanceRemaining += currentRoute().getNextStopDistance();
    } else {
      nextStop = null;
      distanceRemaining = 999;
    }
  }

  /**
   * Updates the distance remaining to the next stop based on the bus's speed.
   *
   * @return the effective speed of the bus
   */
  private double updateDistance() {
    if (isTripComplete()) {
      return 0;
    }
    if (getSpeed() < 0) {
      return 0;
    }
    distanceRemaining -= getSpeed();
    return getSpeed();
  }

  /**
   * Gets the current route (outbound or inbound) of the bus.
   *
   * @return the current route the bus is on
   */
  private Route currentRoute() {
    if (!line.getOutBoundRoute().isAtEnd()) {
      return line.getOutBoundRoute();
    }
    return line.getInBoundRoute();
  }

  /**
   * Gets the next stop along the route.
   *
   * @return the next stop on the bus route
   */
  public Stop getNextStop() {
    return nextStop;
  }

}