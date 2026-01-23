package edu.umn.cs.csci3081w.project.model;

/**
 * The Counter class provides counters for various
 * entities such as routes, stops, buses, and trains.
 * Each counter starts from a specific value and
 * increments as new entities are created.
 */
public class Counter {

  // Counter values for different entities
  public int routeIdCounter = 10;
  public int stopIdCounter = 100;
  public int busIdCounter = 1000;
  public int trainIdCounter = 2000;

  /**
   * Constructor for the Counter class.
   * Initializes the counter for routes, stops, buses, and trains.
   */
  public Counter() {
    // Default constructor
  }

  /**
   * Gets the current route ID counter value and increments it.
   *
   * @return the current route ID and then increments the counter
   */
  public int getRouteIdCounterAndIncrement() {
    return routeIdCounter++;
  }

  /**
   * Gets the current stop ID counter value and increments it.
   *
   * @return the current stop ID and then increments the counter
   */
  public int getStopIdCounterAndIncrement() {
    return stopIdCounter++;
  }

  /**
   * Gets the current bus ID counter value and increments it.
   *
   * @return the current bus ID and then increments the counter
   */
  public int getBusIdCounterAndIncrement() {
    return busIdCounter++;
  }

  /**
   * Gets the current train ID counter value and increments it.
   *
   * @return the current train ID and then increments the counter
   */
  public int getTrainIdCounterAndIncrement() {
    return trainIdCounter++;
  }

}
