public class RGBColorDrive {
	
	public static void main(String[] args) {
		
		//B3a. 
		int r1, g1, b1;
		for (int i=0; i<6; i++) {
			r1 = 255 + i * (0 - 255) / 5;
			g1 = 0 + i * (0 - 0) / 5;
			b1 = 0 + i * (255 - 0) / 5;
			RGBColor c1 = new RGBColor(r1, g1, b1);
			System.out.println(c1 + " hex code: " + c1.toHex());
		} System.out.println();
		
		//B3b.
		RGBColor c1 = new RGBColor(200, 100, 300);
		RGBColor c2 = c1;
		RGBColor c3 = new RGBColor(200, 100, 255);
		System.out.println(c1);
		System.out.println(c1 == c3);
		System.out.println(c1.equals(c3));
		c2.brighten(50);
		System.out.println(c1);
		RGBColor c4 = c1.mix(c3);
		System.out.println(c4);
		c4.inverse();
		System.out.println(c4.toHex());
		System.out.println(c1 == c2);
		System.out.println();
		
		//B3c.
		RGBColor teal = new RGBColor(14, 91, 102);
		RGBColor amber = new RGBColor(155, 20, 88);
		RGBColor paper = new RGBColor(242, 243, 241);
		System.out.println(RGBColor.darkest(teal, amber, paper) == teal);
		System.out.println(RGBColor.darkest(paper, amber, teal) == teal);
	}
}
