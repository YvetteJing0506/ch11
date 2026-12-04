public class RobotDrive {
	
	public static void main(String[] args) {
		//B2b.
		System.out.println("B2b.");
		Robot a = new Robot("bot1", 0, 0);
		while (a.getDistanceTravelled()<20) {
			a.forward(5);
			a.turnRight();
		} System.out.println(a);
		System.out.println("Distance travelled: " + a.getDistanceTravelled());
		System.out.println();
		
		//B2c.
		System.out.println("B2c.");
		Robot b = new Robot("bot2", 1, 1);
		Robot.moveTo(b, -4, 7);
		Robot.moveTo(b, 0, 0);
		Robot c = new Robot("bot3", 0, 0);
		System.out.println("Is the robot at target spot? " + b.sameSpot(c));
		System.out.println();
		
		//B2d.
		System.out.println("B2d.");
		Robot d = new Robot("bot4", 0, 0);
		Robot e = new Robot("bot5", 0, 0);
		int moves = 0;
		for (int i=1; ; i++) {
			if (d.distanceTo(e)>=20) { break; }
			d.forward(i);
			d.turnRight();
			moves+=2;
		} System.out.println(d);
		System.out.println("moves count: " + moves);
		System.out.println("Distance travelled: " + d.getDistanceTravelled());
	}
}
