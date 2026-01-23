package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;

/**
 * The Train class extends the Vehicle class to simulate the behavior of a train
 * traveling on a route. It manages the train's capacity, speed, CO2 emissions,
 * and its interaction with stops and passengers.
 */
public class Train extends Vehicle {
  public static final String TRAIN_VEHICLE = "TRAIN_VEHICLE";
  public static final double SPEED = 1;
  public static final int CAPACITY = 120;

  protected Line line;
  double distanceRemaining;
  private Stop nextStop;
  public static int co2 = 0;

  /**
   * Gets the CO2 emissions for the train, based on the number of passengers.
   *
   * @return the CO2 emissions
   */
  public int getCo2() {
    return 3 * getPassengers().size() + 6;
  }

  /**
   * Constructor for a Train.
   *
   * @param id       train identifier
   * @param line     inbound and outbound routes
   * @param capacity capacity of the train
   * @param speed    speed of the train
   * @param co2      CO2 emissions factor for the train
   */
  public Train(int id, Line line, int capacity, double speed, int co2) {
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
   * Reports the statistics of the train including ID, name, speed, capacity,
   * CO2 emissions, position, distance to the next stop, and passenger information.
   *
   * @param out the stream for printing the train information
   */
  public void report(PrintStream out) {
    out.println("####Train Info Start####");
    out.println("ID: " + getId());
    out.println("Name: " + getName());
    out.println("Speed: " + getSpeed());
    out.println("Capacity: " + getCapacity());
    out.println("CO2: " + getCo2());
    out.println("Position: " + (getPosition().getLatitude() + "," + getPosition().getLongitude()));
    out.println("Distance to next stop: " + distanceRemaining);
    out.println("****Passengers Info Start****");
    out.println("Num of passengers: " + getPassengers().size());
    for (Passenger pass : getPassengers()) {
      pass.report(out);
    }
    out.println("****Passengers Info End****");
    out.println("####Train Info End####");
  }

  /**
   * Checks if the train's trip is complete by verifying if both the outbound
   * and inbound routes have reached their end.
   *
   * @return true if the trip is complete, false otherwise
   */
  public boolean isTripComplete() {
    return line.getOutBoundRoute().isAtEnd() && line.getInBoundRoute().isAtEnd();
  }

  /**
   * Loads a passenger onto the train.
   *
   * @param newPassenger the passenger to load onto the train
   * @return the number of passengers loaded
   */
  public int loadPassenger(Passenger newPassenger) {
    return getPassengerLoader().loadPassenger(newPassenger, getCapacity(), getPassengers());
  }

  /**
   * Moves the train along its route and updates its position.
   */
  public void move() {
    for (Passenger passenger : getPassengers()) {
      passenger.pasUpdate();
    }

    double speed = updateDistance();
    if (!isTripComplete() && distanceRemaining <= 0) {
      int passengersHandled = handleTrainStop();
      if (passengersHandled >= 0) {
        distanceRemaining = 0;
      }
      toNextStop();
    }

    // Determine the correct route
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
   * Updates the simulation state for the train by moving it along its route.
   */
  public void update() {
    move();
  }

  /**
   * Unloads passengers from the train at the current stop.
   *
   * @return the number of passengers unloaded
   */
  public int unloadPassengers() {
    return getPassengerUnloader().unloadPassengers(getPassengers(), nextStop);
  }

  /**
   * Handles loading and unloading passengers at a train stop.
   *
   * @return the total number of passengers handled (loaded/unloaded)
   */
  private int handleTrainStop() {
    int passengersHandled = 0;
    passengersHandled += unloadPassengers();
    passengersHandled += nextStop.loadPassengers(this);

    if (passengersHandled != 0) {
      distanceRemaining = 0;
    }
    return passengersHandled;
  }

  /**
   * Moves the train to the next stop along the route.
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
   * Updates the remaining distance to the next stop based on the train's speed.
   *
   * @return the effective speed of the train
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
   * Gets the current route (outbound or inbound) of the train.
   *
   * @return the current route
   */
  private Route currentRoute() {
    if (!line.getOutBoundRoute().isAtEnd()) {
      return line.getOutBoundRoute();
    }
    return line.getInBoundRoute();
  }

  /**
   * Gets the next stop for the train.
   *
   * @return the next stop
   */
  public Stop getNextStop() {
    return nextStop;
  }

}
