public class DiceLab {
	
	public static void main(String[] args) {
		
		//B1a.
		Die d1 = new Die(6);
		Die d2 = new Die(6);
		int count = 0;
		for(int i=1; i<=1000; i++) {
			if (d1.roll() + d2.roll() == 7) {
				count++;
			}
		} double percentage = count*100.0/1000;
		System.out.println("count: " + count + "; percentage: " + percentage);
		System.out.println();
		
		//B1b.
		Die da = new Die(); 
		Die db = new Die(); 
		Die dc = new Die(); 
		Die dd = new Die(); 
		Die de = new Die();
		int value = 0;
		int rolls = 0;
		for (int i=0; ; i++) {
			if (da.roll()==db.roll() && da.roll()==dc.roll() && 
				da.roll()==dd.roll() && da.roll()==de.roll() ) {
				value = da.roll();
				rolls = i;
				System.out.println("value: " + value + "; numer of rolls: " + rolls);
				break;
			} 
		} System.out.println();
		
		//B1c.
		Die d20 = new Die(20);
		Die d61 = new Die(6);
		Die d62 = new Die(6);
		int count20 = 0;
		int count6 = 0;
		for (int i=1; i<=10000; i++) {
			if (d20.roll() >= 15) {
				count20++;
			} 
			if (d61.roll() + d62.roll() >= 9) {
				count6++;
			}
		} System.out.println("d20: " + count20 + "; 2d6: " + count6);
		System.out.println();
	}
}
