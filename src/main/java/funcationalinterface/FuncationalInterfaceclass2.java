package funcationalinterface;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FuncationalInterfaceclass2 {
	
	public static int cube(int x) {
		Function<Integer,Integer> cube=a -> a*a*a;
		
		return cube.apply(x);
		
		
	}
	
	public static String myname() {
		Supplier<String> cube2=() -> "my name is lokesh";
		
		return cube2.get();
		
		
	}
	
	public static boolean predict() {
		Predicate<Boolean> cube2=x -> false;
		
		return cube2.test(true);
		
		
	}
	
	

	public static void main(String[] args) {
		
		System.out.println(cube(3));
		System.out.println(myname());
		System.out.println(predict());
		
		
		

	}

}
