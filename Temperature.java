public class Temperature {
	
	static double celsius;
	
	public Temperature(double c) {
		celsius = c;
	}
	public static Temperature fromFahrenheit(double f) {
		celsius = (f-32)*5/9;
	}
	public void warm(double amount) {
		celsius+=amount;
	}
	public double getCelsius() {
		return celsius;
	}
	public double getFahrenheit() {
		return celsius*9/5+32;
	}
	public boolean isFreezing() {
		return celsius<=0;
	}
	public boolean warmerThan(double other) {
		return celsius>other.celsius;
	}
	
}
