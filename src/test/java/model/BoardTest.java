package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class BoardTest {

  @Test
  public void testBoardCreationAndCells() {
    Board b = new Board(5, 5);
    assertEquals(5, b.getRows());
    assertEquals(5, b.getCols());

    for (int r = 0; r < 5; r++) {
      assertEquals(PlayerColor.RED, b.getCell(r, 0).getOwner());
      assertEquals(PlayerColor.BLUE, b.getCell(r, 4).getOwner());
    }

    assertTrue(b.isValidPosition(0, 0));
    assertFalse(b.isValidPosition(5, 0)); //out of bounds of the board index
  }

  @Test
  public void testGetCell() {
    Board b = new Board(5, 5);
    for (int r = 0; r < b.getRows(); r++) {
      for (int c = 0; c < b.getCols(); c++) {
        assertTrue(null != b.getCell(r, c));
      }
    }
  }

  @Test
  public void testRowScore() {
    Board b = new Board(5, 5);
    Card testCard = new Card("FinalFantasyGoat", 1, 5, new char[5][5]);
    Cell cell = b.getCell(0, 1);
    cell.placeCard(testCard, PlayerColor.RED);

    assertEquals(5, b.getRowScore(0, PlayerColor.RED));
    assertEquals(0, b.getRowScore(0, PlayerColor.BLUE));
  }
}
