package model;

import org.junit.Test;
import static org.junit.Assert.*;

public class CellTest {

  @Test
  public void testAllCellMethods() {
    Cell cell = new Cell();
    Card card = new Card("Test", 1, 1, new char[5][5]);

    assertTrue(cell.isEmpty());
    assertFalse(cell.hasCard());
    assertFalse(cell.hasPawns());
    assertEquals(0, cell.getPawnCount());
    assertNull(cell.getOwner());

    cell.addPawn(PlayerColor.RED);
    assertFalse(cell.isEmpty());
    assertTrue(cell.hasPawns());
    assertEquals(1, cell.getPawnCount());
    assertEquals(PlayerColor.RED, cell.getOwner());

    cell.takePawn(PlayerColor.BLUE);
    assertEquals(PlayerColor.BLUE, cell.getOwner());

    cell.placeCard(card, PlayerColor.RED);
    assertTrue(cell.hasCard());
    assertEquals(card, cell.getCard());
    assertEquals(PlayerColor.RED, cell.getOwner());
    assertEquals(0, cell.getPawnCount());

    cell.addPawn(PlayerColor.BLUE);
    assertEquals(0, cell.getPawnCount());
    assertEquals(PlayerColor.RED, cell.getOwner());
  }
}
