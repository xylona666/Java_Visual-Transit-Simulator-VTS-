package edu.umn.cs.csci3081w.project.model;

import java.util.List;

/**
 * The Line class represents a transit line with an inbound and outbound route.
 * It manages the two routes and provides access to them.
 */
public class Line {
  private Route outBoundRoute;
  private Route inBoundRoute;

  /**
   * Constructor for a Line.
   *
   * @param in  the inbound route
   * @param out the outbound route
   */
  public Line(Route in, Route out) {
    setInBoundRoute(in);
    setOutBoundRoute(out);
  }

  /**
   * Sets the inbound route for the line.
   *
   * @param inBoundRoute the inbound route to be set
   */
  public void setInBoundRoute(Route inBoundRoute) {
    this.inBoundRoute = inBoundRoute;
  }

  /**
   * Sets the outbound route for the line.
   *
   * @param outBoundRoute the outbound route to be set
   */
  public void setOutBoundRoute(Route outBoundRoute) {
    this.outBoundRoute = outBoundRoute;
  }

  /**
   * Gets the outbound route of the line.
   *
   * @return the outbound route
   */
  public Route getOutBoundRoute() {
    return outBoundRoute;
  }

  /**
   * Gets the inbound route of the line.
   *
   * @return the inbound route
   */
  public Route getInBoundRoute() {
    return inBoundRoute;
  }
}
