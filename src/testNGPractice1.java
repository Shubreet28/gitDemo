

public class testNGPractice1 {
	
	
	public int a = 2;
	public void test1()	{
		a=5;
		
	}
	public void test2() {
		System.out.println(a);
	}
	
	public static void main (String[] args) {
		testNGPractice1 obj = new testNGPractice1();
		obj.test1();
		obj.test2();
	}

}
