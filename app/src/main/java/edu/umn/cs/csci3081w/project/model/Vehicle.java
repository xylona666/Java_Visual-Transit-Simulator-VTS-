package edu.umn.cs.csci3081w.project.model;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

/**
 * The Vehicle class represents an abstract vehicle that carries passengers and moves
 * along a route. It serves as the base class for specific types of vehicles such as
 * buses and trains. This class includes functionality for loading/unloading passengers,
 * moving, and reporting its status.
 */
public abstract class Vehicle {
  private int id;
  private int capacity;
  // The speed is measured in distance over a time unit
  private double speed;
  private PassengerLoader loader;
  private PassengerUnloader unloader;
  private List<Passenger> passengers;
  private String name;
  private Position position;
  private int co2 = 0;

  /**
   * Constructor for a Vehicle.
   *
   * @param id       the vehicle identifier
   * @param capacity the capacity of the vehicle
   * @param speed    the speed of the vehicle
   * @param loader   the PassengerLoader for the vehicle
   * @param unloader the PassengerUnloader for the vehicle
   * @param co2      the CO2 emission factor for the vehicle
   */
  public Vehicle(int id, int capacity, double speed, PassengerLoader loader,
                 PassengerUnloader unloader, int co2) {
    this.id = id;
    this.capacity = capacity;
    this.speed = speed;
    this.loader = loader;
    this.unloader = unloader;
    this.passengers = new ArrayList<Passenger>();
    this.co2 = co2;
  }

  /**
   * Abstract method for reporting vehicle statistics.
   * Subclasses must implement their own reporting logic.
   *
   * @param out the output stream for printing vehicle information
   */
  public abstract void report(PrintStream out);

  /**
   * Abstract method to check if the trip is complete.
   *
   * @return true if the trip is complete, otherwise false
   */
  public abstract boolean isTripComplete();

  /**
   * Abstract method for loading a passenger onto the vehicle.
   *
   * @param newPassenger the passenger to load
   * @return the number of passengers loaded
   */
  public abstract int loadPassenger(Passenger newPassenger);

  /**
   * Abstract method to move the vehicle along its route.
   * Subclasses must define the movement logic.
   */
  public abstract void move();

  /**
   * Abstract method to update the simulation state of the vehicle.
   * Subclasses must define the update logic.
   */
  public abstract void update();

  /**
   * Gets the vehicle's ID.
   *
   * @return the vehicle's ID
   */
  public int getId() {
    return id;
  }

  /**
   * Gets the capacity of the vehicle.
   *
   * @return the vehicle's capacity
   */
  public int getCapacity() {
    return capacity;
  }

  /**
   * Gets the CO2 emission value for the vehicle.
   *
   * @return the CO2 emission value
   */
  public int getCo2() {
    return co2;
  }

  /**
   * Gets the speed of the vehicle.
   *
   * @return the speed of the vehicle
   */
  public double getSpeed() {
    return speed;
  }

  /**
   * Gets the PassengerLoader for the vehicle.
   *
   * @return the PassengerLoader
   */
  public PassengerLoader getPassengerLoader() {
    return loader;
  }

  /**
   * Gets the PassengerUnloader for the vehicle.
   *
   * @return the PassengerUnloader
   */
  public PassengerUnloader getPassengerUnloader() {
    return unloader;
  }

  /**
   * Gets the list of passengers currently on the vehicle.
   *
   * @return the list of passengers
   */
  public List<Passenger> getPassengers() {
    return passengers;
  }

  /**
   * Gets the name of the vehicle.
   *
   * @return the vehicle's name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the name of the vehicle.
   *
   * @param name the name to set for the vehicle
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Gets the current position of the vehicle.
   *
   * @return the vehicle's position
   */
  public Position getPosition() {
    return position;
  }

  /**
   * Sets the current position of the vehicle.
   *
   * @param position the position to set for the vehicle
   */
  public void setPosition(Position position) {
    this.position = position;
  }
}
