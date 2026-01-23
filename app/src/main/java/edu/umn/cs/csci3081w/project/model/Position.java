package edu.umn.cs.csci3081w.project.model;

/**
 * The Position class represents a geographic position with a longitude and latitude.
 * It is used to store and retrieve the location of entities such as vehicles or stops.
 */
public class Position {

  private double longitude;
  private double latitude;

  /**
   * Constructor for the Position class.
   *
   * @param longitude the longitude of the position
   * @param latitude  the latitude of the position
   */
  public Position(double longitude, double latitude) {
    this.longitude = longitude;
    this.latitude = latitude;
  }

  /**
   * Gets the longitude of the position.
   *
   * @return the longitude
   */
  public double getLongitude() {
    return longitude;
  }

  /**
   * Gets the latitude of the position.
   *
   * @return the latitude
   */
  public double getLatitude() {
    return latitude;
  }

}
