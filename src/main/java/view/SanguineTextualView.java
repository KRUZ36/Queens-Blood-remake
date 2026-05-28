package view;


import java.io.IOException;
import model.Board;
import model.Cell;
import model.SanguineImplementation;
import model.PlayerColor;

/**
 * represents a textual view of the Sanguine game.
 */
public class SanguineTextualView implements TextualView {
  private final SanguineImplementation model;
  private final Appendable ap;

  /**
   * constructs the initial conditions for the text view.
   *
   * @param model is the game model that is being played
   * @param ap is an appendable
   */
  public SanguineTextualView(SanguineImplementation model, Appendable ap) {
    if (model == null || ap == null) {
      throw new IllegalArgumentException("model or ap is null");
    }
    this.model = model;
    this.ap = ap;
  }

  /**
   * default constructor for the text view, just prints the text through the System.
   *
   * @param model is the model of the game that is being played.
   */
  public SanguineTextualView(SanguineImplementation model) {
    this(model, System.out);
  }


  @Override
  public void render() throws IOException {
    this.ap.append(this.toString()).append("\n");
  }

  // gets the cell representation in text based on what is in the cell
  private String getCellRep(Cell cell) {
    if (cell.hasCard()) {
      return switch (cell.getOwner()) {
        case RED -> "R";
        case BLUE -> "B";
      };
    } else if (cell.isEmpty()) {
      return "_";
    } else {
      return Integer.toString(cell.getPawnCount());
    }
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    Board board = this.model.getBoard();
    int rows = board.getRows();
    int cols = board.getCols();

    for (int row = 0; row < rows; row++) {
      int red = model.getBoard().getRowScore(row, PlayerColor.RED);
      sb.append(red).append(" ");

      for (int col = 0; col < cols; col++) {
        Cell cell = board.getCell(row, col);
        sb.append(getCellRep(cell));
      }

      int blue = model.getBoard().getRowScore(row, PlayerColor.BLUE);
      sb.append(" ").append(blue).append("\n");
    }
    return sb.toString();
  }
}
