public class WordleGame {
	private String secret;
	private String word;
	private int guess;
	private boolean solved;
	
	public WordleGame(String secret) {
		this.secret = secret;
		guess = 6;
	}
	public int getGuessesLeft() {
		return guess;
	}
	public boolean isSolved() {
		return solved;
	}
	public boolean isOver() {
		return (isSolved() || guess==0);
	}
	public String guess(String word) {
		this.word = word; String pattern = "";
		if (isOver()) {
			return "GAME OVER";
		} else {
			for (int i=0; i<5; i++) {
				if (secret.contains(word.substring(i,i+1))) {
					if (secret.indexOf(word.charAt(i))==i) {
						pattern+="G";
					} else { pattern+="Y"; }
				} else { pattern+="-"; }
			} guess--;
		} if (word.equals(secret)) {
			solved = true;
		} else { solved = false; }
		return pattern;
	}
	
}
