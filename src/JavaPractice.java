import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.testng.Assert;

public class JavaPractice {
	
	public int a;
	
	JavaPractice(){
		
	}
	
	public void variableInitialiser() {
		a=5;		
	}
	
	JavaPractice get() {
		return this;
	}
	
	void display() {
		System.out.println("a is " + a);
		JavaPractice2.stMethod();
	}
	

	
	public static void main(String[] args) {
		JavaPractice obj = new JavaPractice();
		obj.variableInitialiser();
		obj.display();
		JavaPractice2 obj2 = new JavaPractice2();
		obj2.nonStMethod();
	}
//int[] arr1 = {1, 2,3,5,7};
//		
//		for (int each1 : arr1) {
//		System.out.print(each1 + " ");
//		}
//		
//		 int[] marks = {8, 7, 4, 9, 6};
//		    System.out.println(" the first value in array marks is " + marks[0]);
//		    System.out.println(" the first value in array marks is " + marks[marks.length - 1]);
//		    
//		    for (int reverse = marks.length -1 ; reverse>=0; reverse--){
//		        System.out.print(marks[reverse] + " ");
//		    }
//		    System.out.println();
//		    
//		   int x =4;
//		   int y = 1;
//		   
//		   for (int ol = x; ol>0; ol--) {
//			   for (int il =ol; il>0 ;il--) {
//				   System.out.print(y + "\t");
//				   y++;
//			   }
//			   System.out.println();
//		   }
//
//	}
	
//-----------------------------------------------------------------------
//	
//	int b = 20;
//	static String d;
//	
//	 JavaPractice (){
//		this(10, "farah");
//		System.out.println("default constructor");
//		b = 200;
//		this.d = "dangar";
//	}
//	 
//	  JavaPractice (int a, String s){
//			System.out.println("inside parameterised constructor, the valus of s is " + s);
//		}
//	  
//	  public JavaPractice get() {
//		  return this;
//		  
//	  }
//	  
//	  public void testMethod(int c) {
//		  System.out.println("inside int testMethod and value of d is " + d);
//	  }
//	  
//	  public void testMethod(String c) {
//		  System.out.println("inside string testMethod and value of b is " + b);
//	  }
//	
//	public static void main(String[] args) {
//		JavaPractice obj = new JavaPractice();
//		
//		obj.get().testMethod(2);;
//		obj.testMethod("h");
//		
//		
//	}
	
//-------------------------------------------------------------------------------
	
	//max and min number from an array
//	public static void main (String[] args0) {
//		
//		int[] mathMarks = {29,44,35,65,22,83, 45, 29, 35};
//		
//		
//		List<int[]>marks =  Arrays.asList(mathMarks);
//		marks.stream().distinct().forEach(s->System.out.println(s));
//		
//		Arrays.sort(mathMarks);
//		
//		System.out.println("smallest number is " + mathMarks[0]);
//		System.out.println("largest number is " + mathMarks[mathMarks.length-1]);
//		
//		boolean nameFound = Stream.of("Farah", "Gagan", "Harry", "Samuel").anyMatch(s->s.equalsIgnoreCase("harRty"));
//		Assert.assertTrue(nameFound);
		
		
		
	}


