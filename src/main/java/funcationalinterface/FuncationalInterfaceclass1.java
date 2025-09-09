package funcationalinterface;

import java.util.function.Supplier;

public class FuncationalInterfaceclass1 {

	public static void main(String[] args) {
		
		
		Supplier<String> myName=() -> "My Name is lokeswar";
		
		System.out.println(myName.get());
		
	
		

	}

}
