package view;

import java.io.IOException;

/**
 * a marker interface for all text based views.
 */
public interface TextualView {

  /**
   * renders the model in any kind of format.
   */
  public void render() throws IOException;
}
