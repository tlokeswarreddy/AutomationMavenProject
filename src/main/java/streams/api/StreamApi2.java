package streams.api;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApi2 {

	public static void main(String[] args) {

		List<String> input = List.of("Loki", "Roja", "Aadvika");

		List<String> output = new ArrayList<String>();

		for (String i : input) {

			String s = i.toUpperCase();
			String s1 = i.toLowerCase();

			output.add(s1);

		}

		System.out.println(output);
		
		List<String> upppercase=input.stream().map(n -> n.toUpperCase()).collect(Collectors.toList());
		
		System.out.println(upppercase);

	}

}
