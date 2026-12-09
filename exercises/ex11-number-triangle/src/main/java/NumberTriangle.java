import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Exercise (Chapter: APIs, JSON, and Files) — reading data from a file into objects.
 *
 * This exercise practises reading data from a file and building a structure of
 * objects to represent it. You will complete two methods:
 * {@link #loadTriangle(String)} and {@link #retrieve(String)}.
 * Edit only this file.
 *
 * A {@code NumberTriangle} is like a tree, but some nodes in the structure have
 * two parents. The structure is shown below. Observe that the parents of e are b
 * and c, whereas d and f each only have one parent. Each row is complete and will
 * never be missing a node, so each row has one more {@code NumberTriangle} object
 * than the row above it.
 *
 * <pre>
 *                  a
 *                b   c
 *              d   e   f
 *            h   i   j   k
 * </pre>
 *
 * The sharing of nodes between rows is the interesting part: if {@code base} refers
 * to the topmost object, then {@code base.left.right == base.right.left} — they are
 * the very same object (aliasing), not two equal copies.
 *
 * This class is minimally defined and is only intended to be constructed using the
 * {@link #loadTriangle(String)} method. The loader checks the width of each row.
 * The setters do not enforce this structure on subsequent edits.
 *
 * Relevant reading: the file-reading section of the "APIs, JSON, and Files" chapter.
 */
public class NumberTriangle {

  private final int root;

  private NumberTriangle left;
  private NumberTriangle right;

  /**
   * Constructs a NumberTriangle with the given value at its root and no children.
   *
   * @param root the value at the root of this NumberTriangle
   */
  public NumberTriangle(int root) {
    this.root = root;
  }

  /**
   * Sets the left child of this NumberTriangle.
   *
   * @param left the NumberTriangle to use as the left child
   */
  public void setLeft(NumberTriangle left) {
    this.left = left;
  }

  /**
   * Sets the right child of this NumberTriangle.
   *
   * @param right the NumberTriangle to use as the right child
   */
  public void setRight(NumberTriangle right) {
    this.right = right;
  }

  /**
   * Returns the value stored at the root of this NumberTriangle.
   *
   * @return the root value
   */
  public int getRoot() {
    return root;
  }

  /**
   * Reports whether this NumberTriangle has no children.
   *
   * @return true if and only if both children are null
   */
  public boolean isLeaf() {
    return right == null && left == null;
  }

  /**
   * Follows path through this NumberTriangle structure ('l' = left; 'r' = right) and
   * returns the root value at the end of the path. An empty string returns the root
   * of this NumberTriangle.
   *
   * You can decide if you want to use a recursive or an iterative approach.
   *
   * You can assume that:
   * <ul>
   *   <li>the length of path is less than the height of this NumberTriangle structure;</li>
   *   <li>each character in the string is either 'l' or 'r'.</li>
   * </ul>
   *
   * @param path the path to follow through this NumberTriangle
   * @return the root value at the location indicated by path
   */
  public int retrieve(String path) {
    NumberTriangle node = this;
    for (int i = 0; i < path.length(); i++) {
      node = path.charAt(i) == 'l' ? node.left : node.right;
    }
    return node.root;
  }

  /**
   * Reads in the NumberTriangle structure from a file.
   *
   * The file must contain at least one row. Row n contains n whitespace-separated
   * decimal integers. Whitespace follows {@link Character#isWhitespace(int)}.
   * See {@code input_tree.txt} for an example.
   *
   * The first row is the root of the NumberTriangle (call it 0).
   * The second line contains the two children of the root (call them 1L and 1R).
   * The third line contains the three numbers corresponding to:
   * <ul>
   *   <li>the left child of 1L, call it 2LL;</li>
   *   <li>the right child of 1L, call it 2LR;</li>
   *   <li>the left child of 1R, call it 2RL;</li>
   *   <li>the right child of 1R, call it 2RR.</li>
   * </ul>
   * NOTE: 2RL and 2LR must refer to the SAME underlying NumberTriangle object.
   * That is, if variable {@code base} refers to the object at the top of the
   * triangle, then {@code base.left.right == base.right.left}.
   *
   * <pre>
   *              0
   *            /   \
   *          1L    1R
   *         /  \  /  \
   *       2LL  2LR*  2RR    *2LR == 2RL
   * </pre>
   *
   * Hint 0: Start by making a plan and scaffolding what you plan to do. If you are
   *         still finding it hard to "think in Java", write some comments describing
   *         what you want to do first.
   *
   * Hint 1: Think about what you need to keep track of on each iteration of the loop
   *         and make appropriate variables to store those things. Working through
   *         {@code little_tree.txt} by hand should help you develop the general logic.
   *
   * Hint 2: Related to Hint 1, think about how to connect NumberTriangle objects
   *         between adjacent rows in the structure. Remember that the row you just
   *         built becomes the children of the row before it.
   *
   * Hint 3: If you are still stuck, look for a subproblem that you can solve, then
   *         design the logic of your solution around a helper method that you
   *         implement separately. Decomposing a problem this way makes it much more
   *         manageable.
   *
   * @param fname the file to load the NumberTriangle structure from
   * @return the topmost NumberTriangle object in the structure read from the file
   * @throws IOException if the file cannot be read or a row is malformed
   */
  public static NumberTriangle loadTriangle(String fname) throws IOException {
    try (BufferedReader reader = Files.newBufferedReader(Path.of(fname))) {
      NumberTriangle[] previous = parseRow(reader.readLine(), 1);
      NumberTriangle top = previous[0];
      String line;
      while ((line = reader.readLine()) != null) {
        // Adjacent parents refer to the same child object in this row.
        NumberTriangle[] next = parseRow(line, previous.length + 1);
        for (int i = 0; i < previous.length; i++) {
          previous[i].setLeft(next[i]);
          previous[i].setRight(next[i + 1]);
        }
        previous = next;
      }
      return top;
    }
  }

  private static NumberTriangle[] parseRow(String line, int rowNumber) throws IOException {
    if (line == null) {
      throw new IOException("Missing triangle row " + rowNumber);
    }
    String trimmed = line.strip();
    if (trimmed.isEmpty()) {
      throw new IOException("Empty triangle row " + rowNumber);
    }
    String[] values = trimmed.split("\\p{javaWhitespace}+");
    if (values.length != rowNumber) {
      throw new IOException("Wrong width in row " + rowNumber + ": expected " + rowNumber
          + ", found " + values.length);
    }
    NumberTriangle[] row = new NumberTriangle[rowNumber];
    for (int i = 0; i < row.length; i++) {
      try {
        row[i] = new NumberTriangle(Integer.parseInt(values[i]));
      } catch (NumberFormatException ex) {
        throw new IOException("Invalid integer in row " + rowNumber + ", column " + (i + 1), ex);
      }
    }
    return row;
  }

  /**
   * Loads the example triangle and prints its root value.
   *
   * @param args unused
   * @throws IOException if the file cannot be read
   */
  public static void main(String[] args) throws IOException {
    NumberTriangle mt = NumberTriangle.loadTriangle("input_tree.txt");
    System.out.println("Root of the triangle: " + mt.getRoot());
  }
}
