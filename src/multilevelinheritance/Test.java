package multilevelinheritance;

public class Test {
//multilevel inheritance
	public static void main(String[] args) {
		C c1 = new C();
GP g1 = new P();
GP p1 = new C();
P a1 = new C();


		c1.m1();
		c1.m2();
		c1.m3();
		
		g1.m1();
		p1.m1();
		a1.m1();
		a1.m2();

	}

}
