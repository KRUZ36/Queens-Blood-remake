package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a deck of cards for one player in Sanguine.
 */
public class Deck {
  private final List<Card> cards;
  private int currentIndex;


  /**
   * Creates a new deck with the given cards.
   *
   * @param cards the list of cards in this deck
   * @throws IllegalArgumentException if cards is null or empty
   */
  public Deck(List<Card> cards) {
    if (cards == null || cards.isEmpty()) {
      throw new IllegalArgumentException("Deck cannot be empty");
    }
    this.cards = new ArrayList<>(cards); // to not change original for both teams
    this.currentIndex = 0;

  }

  /**
   * Draws the next card from the deck.
   *
   * @return the next card
   * @throws IllegalStateException if the deck is empty
   */
  public Card drawCard() {
    if (isEmpty()) {
      throw new IllegalStateException("All cards are used");
    }
    return cards.get(currentIndex++);
  }

  /**
   * Checks if there are any cards left to draw.
   *
   * @return true if the deck is empty or false if !empty
   */
  public boolean isEmpty() {
    return currentIndex >= cards.size();
  }

  public List<Card> getCards() {
    return cards;
  }

  public Deck copyMirrored() {
    List<Card> mirroredCards = new ArrayList<>();

    for (Card original : this.cards) {
      char[][] grid = original.getInfluence();
      char[][] mirroredGrid = new char[5][5];

      for (int i = 0; i < 5; i++) {
        for (int j = 0; j < 5; j++) {
          mirroredGrid[i][j] = grid[i][4 - j];
        }
      }

      mirroredCards.add(new Card(
          original.getName(),
          original.getCost(),
          original.getValue(),
          mirroredGrid
      ));
    }
    return new Deck(mirroredCards);
  }

}