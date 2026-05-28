package model;

import org.junit.Before;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class DeckTest {

  private Card cardA;
  private Card cardB;
  private Deck deck;

  @Before
  public void setup() {
    char[][] Board = {
        {'I','I','I','I','I'},
        {'I','I','I','I','I'},
        {'I','I','C','I','I'},
        {'I','I','I','I','I'},
        {'I','I','I','I','I'}
    };

    cardA = new Card("A", 1, 1, Board);
    cardB = new Card("B", 2, 2, Board);

    deck = new Deck(List.of(cardA, cardB));
  }

  @Test
  public void testAllDeckMethods() {
    assertFalse(deck.isEmpty());
    assertEquals(cardA, deck.drawCard());
    assertFalse(deck.isEmpty());
    assertEquals(cardB, deck.drawCard());
    assertTrue(deck.isEmpty());

    assertEquals("A", cardA.getName());
    assertEquals(1, cardA.getCost());
    assertEquals(1, cardA.getValue());
    assertEquals('C', cardA.getInfluence()[2][2]);
  }

  @Test
  public void testDeckReaderValidation() {
    List<Card> cards = List.of(cardA, cardA);
    try { DeckReader.validateDeck(cards); } catch (Exception e) { fail(); }

    cards = List.of(cardA, cardA, cardA);
    try { DeckReader.validateDeck(cards); fail(); } catch (IllegalArgumentException e) {}
  }
}
