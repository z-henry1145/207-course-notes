/** A rectangle with mutable dimensions. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width initial width
   * @param height initial height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Computes the area.
   *
   * @return the product of width and height
   */
  public double area() {
    return width * height;
  }

  /**
   * Multiplies both dimensions by the same factor.
   *
   * @param factor multiplier for each dimension
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the rectangles by area.
   *
   * @param other rectangle to compare with this one
   * @return whether this rectangle has the greater area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
