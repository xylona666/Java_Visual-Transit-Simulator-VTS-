package edu.umn.cs.csci3081w.project.model;

import java.util.ArrayList;
import java.util.List;

/**
 * The PassengerGenerator class is an abstract
 * class that represents the base for passenger
 * generation at different stops with certain probabilities.
 * Subclasses should implement the
 * passenger generation logic.
 */
public abstract class PassengerGenerator {
  private List<Stop> stops;
  private List<Double> probabilities;

  /**
   * Constructor for the PassengerGenerator abstract class.
   *
   * @param stops         the list of stops where passengers can be generated
   * @param probabilities the list of probabilities associated with each
   *                      stop for generating passengers
   */
  public PassengerGenerator(List<Stop> stops, List<Double> probabilities) {
    this.probabilities = new ArrayList<>();
    this.stops = new ArrayList<>();

    // Copy the stops and probabilities to avoid reference issues
    for (Stop s : stops) {
      this.stops.add(s);
    }
    for (Double probability : probabilities) {
      this.probabilities.add(probability);
    }
  }

  /**
   * Abstract method for generating passengers at stops.
   * Each subclass must implement the logic for passenger generation.
   *
   * @return the number of passengers generated
   */
  public abstract int generatePassengers();

  /**
   * Gets the list of stops associated with the passenger generator.
   *
   * @return the list of stops
   */
  public List<Stop> getStops() {
    return stops;
  }

  /**
   * Gets the list of probabilities associated with generating passengers at each stop.
   *
   * @return the list of probabilities
   */
  public List<Double> getProbabilities() {
    return probabilities;
  }

}
