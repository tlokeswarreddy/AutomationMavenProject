package string.operations;



public class StringOperations {

	public static void main(String[] args) {

		String value = " Username : Admin | Password : admin1234 ";
		
for(int i=value.length()-1; i>=0; i--) {
			
			System.out.print(value.charAt(i));
			
			
			
		}

		System.out.println(value.length());
		System.out.println(value.charAt(6));
		System.out.println(value.trim());
		System.out.println(value.replace(" ", ""));
		System.out.println(value.replace("Admin", "Adminnew").trim());
		System.out.println(value.replaceAll("[^0-9 |:a-zA-Z]", ""));
		System.out.println(value.toLowerCase());
		System.out.println(value.toUpperCase());
		System.out.println(value.trim().startsWith("Us"));
		System.out.println(value.trim().endsWith("134"));
		System.out.println(value.substring(20, 40));
		String[] values = value.split(" ");
		System.out.println(values[3]);
		System.out.println(values[7]);
		String name="Lokeswara Reddy";
		
		System.out.println(name.equals("lokeswara Reddy"));
		System.out.println(name.equalsIgnoreCase("lokeswara Reddy"));
		System.out.println(name.contains("Lokeswara"));
		
		
		int ids=1234;
		
		System.out.println(String.valueOf(ids));
		System.out.println(String.valueOf(ids));
		
		
		//SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy:hhmmss");
//		String formattedDate = sdf.format(new Date());
//		System.out.println("Formatted Date: " + formattedDate);	
		
		//type casting
		
		int amount=1000;
		
		double Amount =amount;//auto type casting
		
		System.out.println(Amount);
		
		int amount2=(int)Amount;
		
		System.out.println(amount2);
		
		
		String num="10";
		
		int s=Integer.parseInt(num);
		
		String s1=Integer.toString(s);
		
		
		
		
		System.out.println(s1);
;		
		//Reference type casting
		
		//typecastclass1 obj=new typecastclass2();
		//typecastclass2 obj2=(typecastclass2)obj;
		
		
		
		
		
		

	}

}
