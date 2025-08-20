package Strings;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class counting_Non_Reeated_characters {
	public static void main(String[] args) {
		String Names = "Janendriya";
		Map<Character, Integer> non_Repeated = new TreeMap<>();
		for (char ch : Names.toCharArray()) {
			non_Repeated.compute(ch, (k, v) -> (v == null) ? 1 : v + 1);
		}

		for (Entry<Character, Integer> map : non_Repeated.entrySet()) {
			if (map.getValue() == 1) {
				System.out.println(map.getKey());
			}
		}
	}
}
