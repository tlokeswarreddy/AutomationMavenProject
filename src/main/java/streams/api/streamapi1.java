package streams.api;

import java.util.List;
import java.util.stream.Collectors;

public class streamapi1 {

	public static void main(String[] args) {

		List<Integer> input = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);

		System.out.println(input);

	//	List<Integer> output = new ArrayList<Integer>();

//		for (int i : input) {
//
//			if ((i % 2 == 0)) {
//
//				output.add(i);
//
//			}
//
//		}
//		System.out.println(output);
		
		List<Integer> evennumber=input.stream().filter(x ->(x % 2 == 0)).collect(Collectors.toList());
		System.out.println(evennumber);

	}

}
