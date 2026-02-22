

public class JavaPractice2 {

	public static void main(String[] args) {
		JavaPractice obj = new JavaPractice();
		JavaPractice a = obj.get();
		System.out.println(a);
		
	}
	
	protected static void stMethod() {
		System.out.println("I am static method of class 2");
	}
	
	public void nonStMethod() {
		System.out.println("I am non static method of class 2");
		
	}

}
