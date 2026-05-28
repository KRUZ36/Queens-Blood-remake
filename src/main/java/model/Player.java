package model;

import java.util.ArrayList;
import java.util.List;

/**
 * represents a human player in a game of Sanguine.
 */
public class Player implements UserPlayer {
  PlayerColor color;
  List<Card> deck;
  List<Card> hand;
  PlayerType type;
  String name;

  /**
   * constructs a player with a deck and starting hand.
   *
   * @param color            is the color of the player it is representing
   * @param deck             is the deck of the player
   * @param startingHandSize is the cards the player has in its hands
   */
  public Player(PlayerColor color, List<Card> deck, int startingHandSize, PlayerType type,
                String name) {
    this.color = color;
    this.deck = new ArrayList<>(deck);
    this.hand = new ArrayList<>();
    this.type = PlayerType.HUMAN;
    this.name = name;

    for (int i = 0; i < startingHandSize && !this.deck.isEmpty(); i++) {
      this.hand.add(this.deck.remove(0));
    }
  }


  @Override
  public String getName() {
    return this.name;
  }

  @Override
  public PlayerColor getColor() {
    return this.color;
  }

  public List<Card> getDeck() {
    return this.deck;
  }
}
