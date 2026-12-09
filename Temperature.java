public class Temperature {
	
	double celsius;
	
	public Temperature(double c) {
		celsius = c;
	}
	public static Temperature fromFahrenheit(double f) {
		return new Temperature((f-32)*5/9);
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
	public boolean warmerThan(Temperature other) {
		return celsius>other.celsius;
	}
	public boolean equals(Temperature other) {
		return celsius==other.celsius;
	}
	public String toString() {
		return celsius + " C";
	}
	
}
