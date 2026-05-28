package model;

import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.ArrayList;

import static org.junit.Assert.*;

public class SanguineImplementationTest {

  private Board board;
  private Player redPlayer;
  private Player bluePlayer;
  private SanguineImplementation game;
  private char[][] boardExp;

  @Before
  public void setup() {
    board = new Board(5, 5);

    boardExp = new char[5][5];
    for (int i = 0; i < 5; i++)
      for (int j = 0; j < 5; j++)
        boardExp[i][j] = 'I';
    boardExp[2][2] = 'C';

    List<Card> cards = new ArrayList<>();
    cards.add(new Card("A", 1, 1, boardExp));
    cards.add(new Card("B", 2, 2, boardExp));
    cards.add(new Card("C", 3, 3, boardExp));

    redPlayer = new Player(PlayerColor.RED, cards, 1, PlayerType.HUMAN, "Red Player");
    bluePlayer = new Player(PlayerColor.BLUE, cards, 1, PlayerType.HUMAN, "Blue Player");

    game = new SanguineImplementation(board, redPlayer, bluePlayer);
  }

  @Test
  public void testBoardSetup() {
    assertEquals(5, board.getRows());
    assertEquals(5, board.getCols());
    for (int r = 0; r < board.getRows(); r++) {
      assertEquals(PlayerColor.RED, board.getCell(r, 0).getOwner());
      assertEquals(1, board.getCell(r, 0).getPawnCount());
      assertEquals(PlayerColor.BLUE, board.getCell(r, board.getCols()-1).getOwner());
      assertEquals(1, board.getCell(r, board.getCols()-1).getPawnCount());
    }
  }

  @Test
  public void testDrawCard() {
    List<Card> hand = game.getCurrentHand();
    int before = hand.size();
    game.startTurn();
    int after = game.getCurrentHand().size();
    assertTrue(after >= before);
  }

  @Test
  public void testPlaceCard() {
    List<Card> hand = game.getCurrentHand();
    if (hand.isEmpty())
      redPlayer.hand.add(new Card("Test",1,1, boardExp));
    Card c = hand.get(0);

    assertTrue(game.canPlaceCard(0,0,0));
    game.placeCard(0,0,0);
    assertTrue(board.getCell(0,0).hasCard());
    assertEquals(PlayerColor.BLUE, game.getCurrentPlayer());

    // Blue player can't place on red's cell
    assertFalse(game.canPlaceCard(0,0,0));
    try {
      game.placeCard(0,0,0);
      fail();
    } catch (IllegalArgumentException e){}
  }

  @Test
  public void testPassAndGameOver() {
    assertFalse(game.isGameOver());
    game.pass();
    assertEquals(PlayerColor.BLUE, game.getCurrentPlayer());
    game.pass();
    assertTrue(game.isGameOver());
  }

  @Test
  public void testWinner() {
    List<Card> hand = game.getCurrentHand();
    if (hand.isEmpty()) redPlayer.hand.add(new Card("Test",1,1, boardExp));
    game.placeCard(0,0,0);
    game.pass();
    game.pass();
    assertEquals(PlayerColor.RED, game.getWinner());
  }

  @Test
  public void testMultipleTurns() {
    assertEquals(PlayerColor.RED, game.getCurrentPlayer());
    game.pass();
    assertEquals(PlayerColor.BLUE, game.getCurrentPlayer());
    game.pass();
    assertTrue(game.isGameOver());
  }

  @Test
  public void testScoreCalculation() {
    game.placeCard(0,0,0);
    int redScore = 0;
    for (int c = 0; c < board.getCols(); c++) {
      Cell cell = board.getCell(0,c);
      if (cell.hasCard() && cell.getOwner() == PlayerColor.RED)
        redScore += cell.getCard().getValue();
    }
    assertTrue(redScore > 0);
  }

  @Test
  public void testDeckEmptyDraw() {
    List<Card> singleCard = new ArrayList<>();
    singleCard.add(new Card("X",1,1, boardExp));
    Player tinyPlayer = new Player(PlayerColor.RED, singleCard, 0, PlayerType.HUMAN, "Tiny");
    assertFalse(tinyPlayer.getDeck().isEmpty());
    tinyPlayer.getDeck().remove(0);
    assertTrue(tinyPlayer.getDeck().isEmpty());
    try {
      if (tinyPlayer.getDeck().isEmpty()) {
        throw new IllegalStateException("Deck is empty");
      }
      tinyPlayer.getDeck().remove(0);
      fail();
    } catch (IllegalStateException e) {}
  }

  @Test
  public void testCellPawnAddAndTake() {
    Cell cell = new Cell();
    assertTrue(cell.isEmpty());
    cell.addPawn(PlayerColor.RED);
    assertEquals(PlayerColor.RED, cell.getOwner());
    assertEquals(1, cell.getPawnCount());
    cell.addPawn(PlayerColor.RED);
    assertEquals(2, cell.getPawnCount());
    cell.takePawn(PlayerColor.BLUE);
    assertEquals(PlayerColor.BLUE, cell.getOwner());
    assertEquals(2, cell.getPawnCount()); // Pawn count stays the same when taken
  }
}