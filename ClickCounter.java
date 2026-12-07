public class ClickCounter {

	private int count, maxCount;
	
	public ClickCounter(int maxCount) {
		count = 0; 
		this.maxCount = maxCount;
	}
	public void click() {
		count = Math.min(count+1, maxCount);
	}
	public void reset() {
		count=0;
	}
	public int getCount() {
		return count;
	}
	public boolean isFull() {
		return count==maxCount;
	}
	public String toString() {
		return "Count: " + count + "/" + maxCount;
	}
}
