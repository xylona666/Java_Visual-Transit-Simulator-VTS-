package edu.umn.cs.csci3081w.project.model;

import java.util.Random;

/**
 * The PassengerFactory class is responsible for generating passengers with
 * random or deterministic names and destinations.
 * It uses a combination of prefixes, stems, and suffixes to generate names.
 */
public class PassengerFactory {
  private static final String[] namePrefix;
  private static final String[] nameSuffix;
  private static final String[] nameStemsArray;
  private static Random rand;

  // Variable added to make testing deterministic
  public static boolean DETERMINISTIC = false;

  // Deterministic set of names for testing purposes
  public static final String[] DETERMINISTIC_NAMES = {"Goldy", "President", "Coach"};

  // Counter for deterministic names
  public static int DETERMINISTIC_NAMES_COUNT = 0;

  // Counter for deterministic destinations
  public static int DETERMINISTIC_DESTINATION_COUNT = 0;

  static {
    namePrefix = new String[]{
        "",  // Optional prefix
        "bel",  // Prefix meaning "the good"
        "nar",  // Prefix meaning "the not so good as Bel"
        "xan",  // Prefix meaning "the evil"
        "bell",  // Prefix meaning "the good"
        "natr",  // Prefix meaning "the neutral/natural"
        "ev"  // Another prefix
    };
    nameSuffix = new String[]{
        "", "us", "ix", "ox", "ith",
        "ath", "um", "ator", "or", "axia",
        "imus", "ais", "itur", "orex", "o",
        "y"
    };
    nameStemsArray = new String[]{
        "adur", "aes", "anim", "apoll", "imac",
        "educ", "equis", "extr", "guius", "hann",
        "equi", "amora", "hum", "iace", "ille",
        "inept", "iuv", "obe", "ocul", "orbis"
    };
    rand = new Random();
  }

  /**
   * Generates a passenger with a random or deterministic name and destination.
   *
   * @param currStop the current stop of the passenger
   * @param lastStop the last stop of the passenger
   * @return the generated passenger with a name and destination
   */
  public static Passenger generate(int currStop, int lastStop) {
    String newName = nameGeneration();
    int destination = 0;
    if (PassengerFactory.DETERMINISTIC) {
      destination =
          ((PassengerFactory.DETERMINISTIC_DESTINATION_COUNT + 1) % (lastStop - currStop))
              + currStop + 1;
      PassengerFactory.DETERMINISTIC_DESTINATION_COUNT++;
    } else {
      destination = ((rand.nextInt(1000) + 1) % (lastStop - currStop)) + currStop + 1;
    }
    return new Passenger(destination, newName);
  }

  /**
   * Generates a random or deterministic name for a passenger.
   * The name is constructed using a prefix, stem, and suffix.
   *
   * @return the generated passenger name
   */
  public static String nameGeneration() {
    String str = "";
    if (PassengerFactory.DETERMINISTIC) {
      int nameIndex =
          PassengerFactory.DETERMINISTIC_NAMES_COUNT % PassengerFactory.DETERMINISTIC_NAMES.length;
      str = PassengerFactory.DETERMINISTIC_NAMES[nameIndex];
      PassengerFactory.DETERMINISTIC_NAMES_COUNT++;
    } else {
      str = namePrefix[(rand.nextInt(1000) + 1) % 7]
          + nameStemsArray[(rand.nextInt(1000) + 1) % 20]
          + nameSuffix[(rand.nextInt(1000) + 1) % 16];
    }
    // Capitalizes the first letter of the generated name
    String cap = str.substring(0, 1).toUpperCase() + str.substring(1);
    return cap;
  }
}
