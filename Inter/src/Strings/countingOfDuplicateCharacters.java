package Strings;

import java.util.HashMap;
import java.util.Map;

public class countingOfDuplicateCharacters {
	public static void main(String[] args) {
		String Name = "cinema";
		Map<Character, Integer> Counting = new HashMap<>();
		for (char ch : Name.toCharArray()) {
			Counting.compute(ch, (k, v) -> (v == null) ? 1 : v + 1);
		}

//		char[] ch = Name.toCharArray();
//		for (int i = 0; i <= Name.length() - 1; i++) {
//			if (Counting.containsKey(ch[i])) {
//				Counting.put(ch[i], Counting.get(ch[i]) + 1);
//			} else {
//				Counting.put(ch[i], 1);
//			}
//		}
		System.out.println(Counting);
	}
}
