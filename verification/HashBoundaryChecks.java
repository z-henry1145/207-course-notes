/**
 * Run after compiling ex06: java -cp exercises/ex06-overloading/target/classes
 * verification/HashBoundaryChecks.java (as a single command).
 */
class HashBoundaryChecks {
  public static void main(String[] args) {
    check(Integer.MAX_VALUE, 'A', 24);
    check(Integer.MAX_VALUE, Character.MAX_VALUE, 16);
    check(Integer.MIN_VALUE, (char) 0, -2);
    check(-70, 'A', -5);
    check(41, (char) 1, 0);
  }

  private static void check(int seed, char next, int expected) {
    MyHashing hash = new MyHashing(seed);
    int actual = hash.hash(next);
    if (actual != expected) {
      throw new AssertionError("seed " + seed + " with char " + (int) next
          + " gave " + actual + ", expected " + expected);
    }
    if (hash.hash(0) != next) {
      throw new AssertionError("The char overload did not store the new seed");
    }
  }
}
