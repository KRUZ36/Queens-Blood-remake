package model;

/**
 * Represents the game board consisting of a grid of cells.
 */
public interface BoardInterface {

  /**
   * Returns the cell at the specified row and column.
   *
   * @param row the row index
   * @param col the column index
   * @return the cell at the specified position
   */
  Cell getCell(int row, int col);

  /**
   * Returns the number of rows on the board.
   *
   * @return the number of rows
   */
  int getRows();

  /**
   * Returns the number of columns on the board.
   *
   * @return the number of columns
   */
  int getCols();

  /**
   * Checks whether the given row and column represent a valid position on the board.
   *
   * @param row the row index
   * @param col the column index
   * @return true if the position is valid, false otherwise
   */
  boolean isValidPosition(int row, int col);

  /**
   * Calculates the total score for the specified player color in a given row.
   *
   * @param row the row index
   * @param color the player color
   * @return the total score for the row
   */
  int getRowScore(int row, PlayerColor color);
}
