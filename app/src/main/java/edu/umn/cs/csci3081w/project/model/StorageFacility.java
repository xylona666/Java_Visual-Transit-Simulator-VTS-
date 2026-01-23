package edu.umn.cs.csci3081w.project.model;

import java.util.List;

/**
 * This class keeps track of the number of buses and trains that are currently
 * active in the simulator and determines if there are available vehicles (Bus
 * or Train) to create and deploy. If all the available vehicles are being used,
 * no new vehicles will be added to the simulator.
 */
public class StorageFacility {
  private int busesNum;
  private int trainsNum;

  /**
   * Constructor for StorageFacility.
   *
   * @param busesNum  number of available buses
   * @param trainsNum number of available trains
   */
  public StorageFacility(int busesNum, int trainsNum) {
    this.busesNum = busesNum;
    this.trainsNum = trainsNum;
  }

  // Getters and setters
  public int getBusesNum() {
    return busesNum;
  }

  public void setBusesNum(int busesNum) {
    this.busesNum = busesNum;
  }

  public int getTrainsNum() {
    return trainsNum;
  }

  public void setTrainsNum(int trainsNum) {
    this.trainsNum = trainsNum;
  }

  /**
   * Creates a Bus if available.
   *
   * @param line outbound and inbound routes
   * @return a Bus if available, otherwise null
   */
  public Bus createBusIfAvailable(Line line) {
    if (busesNum > 0) {
      busesNum--;
      return new Bus(busesNum, line, Bus.CAPACITY, Bus.SPEED, Bus.co2);
    }
    System.out.println("No buses available.");
    return null;
  }

  /**
   * Creates a Train if available.
   *
   * @param line outbound and inbound routes
   * @return a Train if available, otherwise null
   */
  public Train createTrainIfAvailable(Line line) {
    if (trainsNum > 0) {
      trainsNum--;
      return new Train(trainsNum, line, Train.CAPACITY, Train.SPEED, Train.co2);
    }
    System.out.println("No trains available.");
    return null;
  }

  /**
   * Returns a Bus to storage.
   */
  public void returnBusToStorage() {
    busesNum++;
  }

  /**
   * Returns a Train to storage.
   */
  public void returnTrainToStorage() {
    trainsNum++;
  }

}
