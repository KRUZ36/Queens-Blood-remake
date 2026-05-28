import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Board;
import model.Card;
import model.Player;
import model.PlayerColor;
import model.PlayerType;
import model.SanguineImplementation;
import org.junit.Before;
import org.junit.Test;
import view.SanguineTextualView;

/**
 * tests for SanguineTextualView class.
 */
public class SanguineTextualViewTest {

  private SanguineImplementation game;
  private SanguineTextualView view;
  private StringBuilder ap;

  // helper to create a card with influence.
  private Card makeCard(String name, int value) {
    char[][] influence = new char[5][5];
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        influence[i][j] = 'X';
      }
    }
    return new Card(name, 1, value, influence);
  }

  /**
   * sets up a 2x3 board and game for testing.
   */
  @Before
  public void setUp() {
    Card c1 = makeCard("Test1", 3);
    Card c2 = makeCard("Test2", 2);

    List<Card> cards = new ArrayList<>();
    cards.add(c1);
    cards.add(c2);

    Player redPlayer = new Player(PlayerColor.RED, cards, 1, PlayerType.HUMAN, "Red Player");
    Player bluePlayer = new Player(PlayerColor.BLUE, cards, 1, PlayerType.HUMAN, "Blue Player");

    Board board = new Board(2, 3);
    game = new SanguineImplementation(board, redPlayer, bluePlayer);

    ap = new StringBuilder();
    view = new SanguineTextualView(game, ap);
  }

  @Test
  public void testConstructorNotNull() {
    assertNotNull(view);
  }

  @Test
  public void testThatRenderAppendsOutput() throws IOException {
    view.render();
    assertFalse(ap.isEmpty());
  }

  @Test
  public void testEmptyBoardShowsUnderscoresAndZeroScores() {
    String output = view.toString();
    assertTrue(output.contains("_"));
    assertTrue(output.startsWith("0 "));
  }

  @Test
  public void testRedCardAffectsScore() {
    Card redCard = makeCard("RedCard", 4);
    game.getBoard().getCell(0, 1).placeCard(redCard, PlayerColor.RED);

    String output = view.toString();
    assertTrue(output.startsWith("4 "));
  }

  @Test
  public void testBlueCardAffectsScore() {
    Card blueCard = makeCard("BlueCard", 2);
    game.getBoard().getCell(1, 1).placeCard(blueCard, PlayerColor.BLUE);

    String output = view.toString();
    assertTrue(output.contains(" 2"));
  }

  @Test
  public void testExpectedBoardOutputForGame() {
    Card redCard = makeCard("RedCard", 3);
    Card blueCard = makeCard("BlueCard", 2);

    game.getBoard().getCell(0, 0).placeCard(redCard, PlayerColor.RED);
    game.getBoard().getCell(1, 2).placeCard(blueCard, PlayerColor.BLUE);

    String expected =
        "3 R_1 0\n" +
            "0 1_B 2\n";

    assertEquals(expected, view.toString());
  }
}