package model;

public class Cell {
  private Card card;
  private int pawnCount;
  private PlayerColor owner;

  /**
   * Represents a Cell to be placed inside a Board, can contain Pawns || cards.
   */
  public Cell() {
    this.card = null;
    this.pawnCount = 0;
    this.owner = null;
  }

  /**
   *
   * @return True if is empty and false when an owner exist for a cell TF, not empty
   */
  public boolean isEmpty() {
    return owner == null;
  }

  /**
   * Making sure a card doesn't exist it will return if the cell contains pawns.
   * alternative for getPawnCount.
   */
  public boolean hasPawns() {
    return pawnCount > 0 && card == null;
  }

  /**
   *
   * @return True if card is in cell and false if not.
   */
  public boolean hasCard() {
    return card != null;
  }

  /**
   *
   * @return count of Pawns in a cell
   */
  public int getPawnCount() {
    return pawnCount;
  }

  /**
   *
   * @return returns owner of the cell
   */
  public PlayerColor getOwner() {
    return owner;

  }

  /**
   *
   * @return returns the card object in the cell
   */
  public Card getCard() {
    return card;
  }

  /**
   * Adds a pawn to a call as long as it will not make the cell go over 3 pawns.
   * @param color , to set pawn color to.
   */
  public void addPawn(PlayerColor color) {
    if (hasCard()) {
      return; //cant add pawn where a card is,
              // makes pawns move to the right place when a card moves it
    }
    if (isEmpty()) {
      owner = color;
      pawnCount = 1;
    } else if (owner == color && pawnCount < 3) {
      pawnCount++;
    }
  }

  /**
   *
   * @param card card to place on cell
   * @param color color of player placing pawn.
   */
  public void placeCard(Card card, PlayerColor color) {
    this.card = card;
    this.owner = color;
    this.pawnCount = 0;
  }

  /**
   * converts pawn to new owners color when taken
   * @param newColor color of owner will be set to this
   */
  public void takePawn(PlayerColor newColor) {
    if (hasPawns()) {
      owner = newColor;
    }
  }
}