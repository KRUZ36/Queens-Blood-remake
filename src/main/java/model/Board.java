package model;

/**
 * Represents the game board consisting of a grid of cells.
 */
public class Board implements BoardInterface{
  private final Cell[][] board;
  private final int rows;
  private final int cols;

  /**
   * Construct board with
   *
   * @param rows the number of rows in the board
   * @param cols the number of columns in the board
   * @throws IllegalArgumentException if rows or columns are invalid
   */
  public Board(int rows, int cols) {
    if (rows <= 0 || cols <= 1 || cols % 2 == 0) {
      throw new IllegalArgumentException("Board must have an even amount of columns > 1.");
    }

    this.rows = rows;
    this.cols = cols;
    this.board = new Cell[rows][cols];
    startBoard();
  }

  /**
   * Initializes the board by creating cells and placing initial pawns for each player.
   */
  private void startBoard() {
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        board[r][c] = new Cell();
      }
      board[r][0].addPawn(PlayerColor.RED);
      board[r][cols - 1].addPawn(PlayerColor.BLUE);
    }
  }

  /**
   * Returns the cell at the specified row and column.
   *
   * @param row the row index
   * @param col the column index
   * @return the cell at the specified position
   */
  public Cell getCell(int row, int col) {
    return board[row][col];
  }

  /**
   * Returns the number of rows on the board.
   *
   * @return the number of rows
   */
  public int getRows() {
    return rows;
  }

  /**
   * Returns the number of columns on the board.
   *
   * @return the number of columns
   */
  public int getCols() {
    return cols;
  }

  /**
   * Checks whether the given row and column represent a valid position on the board.
   *
   * @param row the row index
   * @param col the column index
   * @return true if the position is valid, false otherwise
   */
  public boolean isValidPosition(int row, int col) {
    return row >= 0 && row < rows && col >= 0 && col < cols;
  }

  /**
   * Calculates the total score for the specified player color in a given row.
   *
   * @param row the row index
   * @param color the player color
   * @return the total score for the row
   */
  public int getRowScore(int row, PlayerColor color) {
    int score = 0;
    for (int c = 0; c < cols; c++) {
      Cell cell = board[row][c];
      if (cell.hasCard() && cell.getOwner() == color) {
        score += cell.getCard().getValue();
      }
    }
    return score;
  }
}
