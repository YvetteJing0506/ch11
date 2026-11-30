public class Hero {
	
	private String name;
	private int hp, maxHp, power;
	private static int heroCount;
	
	public Hero(String name, int maxHp, int power) {
		this.name = name;
		this.hp = maxHp;
		this.maxHp = maxHp;
		this.power = power;
		heroCount++;
	}
	public String getName() {
		return name;
	}
	public int getHp() {
		return hp;
	}
	public int getPower() {
		return power;
	}
	public static int getHeroCount() {
		return heroCount;
	}
	public boolean isDefeated() {
		return hp==0;
	}
	public void takeDamage(int amount) {
		hp = Math.max(0, hp-amount);
	}
	public void heal(int amount) {
		if (!isDefeated()) {
			hp = Math.min(maxHp, hp+amount);
		} 
	}
	public boolean attack(Hero target) {
		if (isDefeated() || target.hp==0 || target==this) {
			return false;
		} target.takeDamage(power);
		  return true;
	}
	public String toString() {
		if (isDefeated()) {
			return name + " [DEFEATED]";
		} return name + " [HP " + hp + "/" + maxHp + "]";
	}
}
