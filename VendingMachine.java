public class VendingMachine {
	
	private int num, price, credit;
	private static int totalSold;
	private String name;
	
	public VendingMachine(String name, int num, int price) {
		this.name = name;
		this.num = num;
		this.price = price;
		credit = 0;
	}
	public String getName() {
		return name;
	}
	public int getNum() {
		return num;
	}
	public int getPrice() {
		return price;
	}
	public int getCredit() {
		return credit;
	}
	public String toString() {
		return name + ": " + num + " left @ " + price + "c, credit " + credit + "c";
	}
	public static int getTotalSold() {
		return totalSold;
	}
	public int purchase() {
		if (credit>=price && !isSoldOut()) {
			credit -= price;
			num--; 
			totalSold++;
			int change = credit;
			credit=0;
			return change;
		} else { return -1; }
	}
	public boolean insert(int amount) {
		if (!isSoldOut() ) {
			credit += amount;
			return true;
		} else { return false; }
	}
	public boolean isSoldOut() {
		return num==0;
	}
	public int cancel() {
		int change = credit;
		credit = 0;
		return change;
	}
	
}
