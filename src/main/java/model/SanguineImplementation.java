package model;

import java.util.ArrayList;
import java.util.List;

public class SanguineImplementation implements SanguineGame {
  private final Board board;
  private final Player redPlayer;
  private final Player bluePlayer;
  private PlayerColor currentPlayer;
  private int passCount;

  public SanguineImplementation(Board board, Player redPlayer, Player bluePlayer) {
    this.board = board;
    this.redPlayer = redPlayer;
    this.bluePlayer = bluePlayer;
    this.currentPlayer = PlayerColor.RED;
    this.passCount = 0;
  }

  /**
   * Start game at red players turn.
   */
  public void startTurn() {
    Player currentPlayerObj = getCurrentPlayerObject();

    if (!currentPlayerObj.getDeck().isEmpty()) {
      Card drawnCard = currentPlayerObj.getDeck().remove(0);
      currentPlayerObj.hand.add(drawnCard);
    }
  }

  /**
   * Places a card from the current players hand onto the board.
   *
   * @param row the row position to place the card
   * @param col the column position to place the card
   * @param cardIndex the index of the card in the players hand
   * @throws IllegalArgumentException if the move is illegal
   * @throws IndexOutOfBoundsException if cardIndex is invalid
   */
  public void placeCard(int row, int col, int cardIndex) {
    Player currentPlayerObj = getCurrentPlayerObject();

    if (cardIndex < 0 || cardIndex >= currentPlayerObj.hand.size()) {
      throw new IndexOutOfBoundsException("Invalid card index");
    }

    Card card = currentPlayerObj.hand.get(cardIndex);
    Cell cell = board.getCell(row, col);

    if (cell.hasCard()) {
      throw new IllegalArgumentException("Cell already contains a card");
    }
    if (cell.isEmpty()) {
      throw new IllegalArgumentException("Cell has no pawns");
    }
    if (cell.getOwner() != currentPlayer) {
      throw new IllegalArgumentException("Cell not owned by current player");
    }
    if (cell.getPawnCount() < card.getCost()) {
      throw new IllegalArgumentException("Not enough pawns to play card");
    }

    currentPlayerObj.hand.remove(cardIndex);
    cell.placeCard(card, currentPlayer);
    applyInfluence(row, col, card);
    passCount = 0;
    switchPlayer();
  }

  /**
   * Apply influence of cards on board cell.
   */
  private void applyInfluence(int row, int col, Card card) {
    char[][] grid = card.getInfluence();
    boolean mirror = false;

    if (currentPlayer == PlayerColor.BLUE) {
      mirror = true;
    }

    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        int gridCol;
        int boardColOffset;

        if (mirror) {
          gridCol = 4 - j;
          boardColOffset = -(j - 2);
        } else {
          gridCol = j;
          boardColOffset = j - 2;
        }

        if (grid[i][gridCol] == 'I') {
          int r = row + i - 2;
          int c = col + boardColOffset;

          if (board.isValidPosition(r, c)) {
            Cell cell = board.getCell(r, c);

            if (!cell.hasCard()) {
              if (cell.isEmpty()) {
                cell.addPawn(currentPlayer);
              } else if (cell.getOwner() == currentPlayer) {
                cell.addPawn(currentPlayer);
              } else {
                cell.takePawn(currentPlayer);
              }
            }
          }
        }
      }
    }
  }

  /**
   * Current player passes their turn.
   */
  public void pass() {
    passCount++;
    switchPlayer();
  }

  /**
   * Switches to the other player.
   */
  private void switchPlayer() {
    currentPlayer = (currentPlayer == PlayerColor.RED)
        ? PlayerColor.BLUE
        : PlayerColor.RED;
  }

  /**
   * Checks if the is game is over (both players passed consecutively).
   */
  public boolean isGameOver() {
    return passCount >= 2;
  }

  /**
   * Gets the current player's color.
   */
  public PlayerColor getCurrentPlayer() {
    return currentPlayer;
  }

  /**
   * Gets the game board.
   */
  public Board getBoard() {
    return board;
  }

  /**
   * Gets a copy of the current players hand.
   *
   * @return a new list containing the current players cards
   */
  public List<Card> getCurrentHand() {
    return new ArrayList<>(getCurrentPlayerObject().hand);
  }

  /**
   * Gets the current player object.
   */
  private Player getCurrentPlayerObject() {
    return (currentPlayer == PlayerColor.RED) ? redPlayer : bluePlayer;
  }

  /**
   * Gets the red player.
   */
  public Player getRedPlayer() {
    return redPlayer;
  }

  /**
   * Gets the blue player.
   */
  public Player getBluePlayer() {
    return bluePlayer;
  }

  /**
   * Checks if a card can be legally placed at the given position.
   *
   * @param row the row position
   * @param col the column position
   * @param cardIndex the index of the card in the players hand
   * @return true if the move is legal or false otherwise
   */
  public boolean canPlaceCard(int row, int col, int cardIndex) {
    Player currentPlayerObj = getCurrentPlayerObject();

    if (cardIndex < 0 || cardIndex >= currentPlayerObj.hand.size()) {
      return false;
    }

    if (!board.isValidPosition(row, col)) {
      return false;
    }

    Card card = currentPlayerObj.hand.get(cardIndex);
    Cell cell = board.getCell(row, col);
    return !cell.hasCard()
        && !cell.isEmpty()
        && cell.getOwner() == currentPlayer
        && cell.getPawnCount() >= card.getCost();
  }

  public int getRedScore() {
    int score = 0;
    for (int r = 0; r < board.getRows(); r++) {
      int red = board.getRowScore(r, PlayerColor.RED);
      int blue = board.getRowScore(r, PlayerColor.BLUE);
      if (red > blue) {
        score += red;
      }
    }
    return score;
  }

  public int getBlueScore() {
    int score = 0;
    for (int r = 0; r < board.getRows(); r++) {
      int red = board.getRowScore(r, PlayerColor.RED);
      int blue = board.getRowScore(r, PlayerColor.BLUE);
      if (blue > red) {
        score += blue;
      }
    }
    return score;
  }

  /**
   * Determines the winner of the game.
   *
   * @return the winning players color, or null if tied
   */
  public PlayerColor getWinner() {
    int redScore = getRedScore();
    int blueScore = getBlueScore();

    if (redScore > blueScore) return PlayerColor.RED;
    if (blueScore > redScore) return PlayerColor.BLUE;
    return null;
  }
}