package streams.api;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamApi3 {

	public static void main(String[] args) {

		List<Integer> input = List.of(1, 11, 13, 1, 2, 3, 4, 3, 5, 17, 6, 7, 7, 8, 9, 0);

		List<Integer> removeDuplicates = input.stream().distinct().toList();
		System.out.println(removeDuplicates);

		List<Integer> sorting = input.stream().sorted().toList();

		List<Integer> sortings = new ArrayList<Integer>();

		int count1 = 0;

		for (int s : sorting) {

			sortings.add(s);

			count1++;

		}
		System.out.println(count1);
		System.out.println("max - " + sortings.get(count1 - 3));

		System.out.println(sorting);

		List<Integer> reverseorder = input.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println(reverseorder);

		int count = (int) input.stream().count();

		System.out.println(count);

		List<Integer> limit = input.stream().limit(4).toList();

		System.out.println(limit);

		Optional<Integer> min = input.stream().max(Integer::compareTo);

		System.out.println(min);

		Optional<Integer> secondLargest = input.stream().distinct().sorted((a, b) -> b - a).findFirst();
		System.out.println(secondLargest);
		
		List<Integer> sum=List.of(10,20);
		
		
		int sumoftwo=sum.stream().reduce(0, Integer::sum);
		
		System.out.println(sumoftwo);
		

	}

}
