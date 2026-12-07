/** Rectangle class. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with width {@code w} and height {@code h}.
   *
   * @param w width of rectangle
   * @param h height of rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of a rectangle with width
   * {@code width} and height {@code height}.
   *
   * @return area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor factor rectangle is scaled by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether the area of {@code other} is larger than the area.
   *
   * @param other the rectangle
   * @return whether area is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
