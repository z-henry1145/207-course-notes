/**
 * Run with the compiled ex17 classes on the classpath.
 */
class TemperatureRangeChecks {
  public static void main(String[] args) {
    for (int sign : new int[]{1, -1}) {
      near(sign * 9e307, Temperature.fromCelsius(sign * 5e307).getFahrenheit());
      near(sign * 5e307, Temperature.fromFahrenheit(sign * 9e307).getCelsius());
      near(sign * 9.98718408256842e307,
          Temperature.fromFahrenheit(sign * Double.MAX_VALUE).getCelsius());
      near(sign * Double.MAX_VALUE,
          Temperature.fromCelsius(sign * 9.98718408256842e307).getFahrenheit());
      if (Temperature.fromCelsius(sign * Double.MAX_VALUE).getFahrenheit()
          != sign * Double.POSITIVE_INFINITY) {
        throw new AssertionError("Conversion beyond the double range must overflow");
      }
    }
    near(-40.0, Temperature.fromCelsius(-40.0).getFahrenheit());
    near(-40.0, Temperature.fromFahrenheit(-40.0).getCelsius());
  }

  private static void near(double expected, double actual) {
    if (!Double.isFinite(actual) || Math.abs(actual - expected) > Math.ulp(expected)) {
      throw new AssertionError("Expected " + expected + " within one ulp, got " + actual);
    }
  }
}
