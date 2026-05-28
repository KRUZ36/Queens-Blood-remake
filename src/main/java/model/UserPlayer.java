package model;

/**
 * represents an interface for a Player that could be AI or Human.
 */
public interface UserPlayer {

  /**
   * gets the name of the player.
   * @return either the actual name in a string.
   */
  String getName();

  /**
   * gets the color of the player.
   * @return a PlayerColor, either BLUE or RED
   */
  PlayerColor getColor();

}
