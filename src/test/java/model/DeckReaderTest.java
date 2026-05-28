package model;

import org.junit.Test;
import java.util.List;
import java.util.Scanner;

import static org.junit.Assert.*;

public class DeckReaderTest {

  @Test
  public void testReadDeckFromString() {
    String deckString =
        "Card1 1 1\n" +
        "IIIII\n" +
        "IIIII\n" +
        "IICII\n" +
        "IIIII\n" +
        "IIIII\n" +

        "Card2 2 2\n" +
        "XXXXX\n" +
        "XXXXX\n" +
        "XXCXX\n" +
        "XXXXX\n" +
        "XXXXX\n";

    Scanner scanner = new Scanner(deckString);
    DeckReader read = new DeckReader();

    List<Card> cards = read.readDeckFromFile("docs/test.deck");

    assertEquals(2, cards.size());
    assertEquals("Card1", cards.get(0).getName());
    assertEquals("Card2", cards.get(1).getName());
  }
}
