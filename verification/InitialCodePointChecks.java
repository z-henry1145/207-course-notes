/**
 * Run with the compiled ex02 classes on the classpath.
 */
class InitialCodePointChecks {
  public static void main(String[] args) {
    String deseret = new String(Character.toChars(0x10400));
    String cjk = new String(Character.toChars(0x20000));
    check(deseret, deseret);
    check("Alpha " + deseret + "word " + cjk, "A" + deseret + cjk);
    check("A" + deseret + " Beta", "AB");
  }

  private static void check(String words, String expected) {
    String actual = FirstLetters.firstLetters(words);
    if (!expected.equals(actual)) {
      throw new AssertionError("Incorrect initials: expected code points "
          + java.util.Arrays.toString(expected.codePoints().toArray()) + ", got "
          + java.util.Arrays.toString(actual.codePoints().toArray()));
    }
  }
}
