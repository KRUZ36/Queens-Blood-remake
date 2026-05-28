package model;

import java.util.Arrays;

/**
 * represents a card object.
 */
public class Card {
  String name;
  int cost;
  int value;
  char[][] influence; // 5 by 5 influence grid

  /**
   * constructs a card.
   *
   * @param name is the name of the card
   * @param cost is how many pawns it requires to be put down
   * @param value how much value it gives to your row
   * @param influence is what the influence of the card is
   */
  public Card(String name, int cost, int value, char[][] influence) {
    this.name = name;
    this.cost = cost;
    this.value = value;
    this.influence = influence;
  }

  public String getName() {
    return this.name;
  }
  public int getCost() {
    return this.cost;
  }
  public int getValue() {
    return this.value;
  }
  public char[][] getInfluence() {
    return this.influence;
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof Card card)) {
      return false;
    }
    return name.equals(card.name)
        && cost == card.cost
        && value == card.value
        && Arrays.deepEquals(influence, card.influence);
  }

}
