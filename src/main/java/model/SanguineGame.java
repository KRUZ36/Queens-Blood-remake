package model;

import java.util.List;

/**
 * Interface for Sanguine game logic.
 */
public interface SanguineGame {

  /**
   * Start the current players turn
   */
  void startTurn();

  /**
   * Place a card from current players hand on the board.
   *
   * @param row row to place card
   * @param col col to place card
   * @param cardIndex index of card in hand
   */
  void placeCard(int row, int col, int cardIndex);

  /**
   * Pass the current players turn.
   */
  void pass();

  /**
   * Check if the game is over.
   *
   * @return true if game ended
   */
  boolean isGameOver();

  /**
   * Get the winner of the game.
   *
   * @return color of winning player or null if tie
   */
  PlayerColor getWinner();

  /**
   * Get current players color.
   *
   * @return current player
   */
  PlayerColor getCurrentPlayer();

  /**
   * Get the game board.
   *
   * @return board object
   */
  Board getBoard();
}