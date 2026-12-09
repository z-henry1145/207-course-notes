import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Run after compiling ex11: java -cp exercises/ex11-number-triangle/target/classes
 * verification/TriangleInputChecks.java (as a single command).
 */
class TriangleInputChecks {
  public static void main(String[] args) throws IOException {
    Path input = Files.createTempFile("number-triangle-", ".txt");
    try {
      // Overlong rows used to be accepted and the extra values silently discarded.
      expectInvalid(input, "1\n2 3 4\n", "row 2", "expected 2", "found 3");
      expectInvalid(input, "1\n2\n", "row 2", "expected 2", "found 1");
      expectInvalid(input, "", "row 1");
      expectInvalid(input, "1\n \t\n", "row 2");
      expectInvalid(input, "1\n2 abc\n", "row 2", "column 2");
      expectInvalid(input, "1\n2 2147483648\n", "row 2", "column 2");
      expectInvalid(input, "1 2\n", "row 1", "expected 1", "found 2");

      expectInvalid(input, "\0" + "1\n2 3", "row 1", "column 1");
      expectInvalid(input, "1\n2 3\0", "row 2", "column 2");
      // U+2003 EM SPACE is whitespace in Java, at row edges and between numbers.
      Files.writeString(input, "\u20031\u2003\n\u20032\u20033\u2003");
      NumberTriangle spaced = NumberTriangle.loadTriangle(input.toString());
      if (spaced.retrieve("l") != 2 || spaced.retrieve("r") != 3) {
        throw new AssertionError("Unicode whitespace altered the row structure");
      }

      Files.writeString(input, "-2147483648");
      NumberTriangle single = NumberTriangle.loadTriangle(input.toString());
      if (!single.isLeaf() || single.retrieve("") != Integer.MIN_VALUE) {
        throw new AssertionError("Single-node triangle changed");
      }
      Files.writeString(input, " 1 \r\n  2\t3 \r\n4  -5  2147483647");
      NumberTriangle root = NumberTriangle.loadTriangle(input.toString());
      if (root.retrieve("ll") != 4 || root.retrieve("lr") != -5
          || root.retrieve("rl") != -5 || root.retrieve("rr") != Integer.MAX_VALUE) {
        throw new AssertionError("Valid triangle paths changed");
      }
    } finally {
      Files.deleteIfExists(input);
    }
  }

  private static void expectInvalid(Path input, String content, String... details)
      throws IOException {
    Files.writeString(input, content);
    try {
      NumberTriangle.loadTriangle(input.toString());
      throw new AssertionError("Malformed triangle was accepted: " + content);
    } catch (IOException expected) {
      for (String detail : details) {
        if (!expected.getMessage().contains(detail)) {
          throw new AssertionError("Missing diagnostic '" + detail + "'", expected);
        }
      }
    }
  }
}
