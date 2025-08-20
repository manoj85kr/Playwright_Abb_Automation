package Strings;

public class reversingTheString {
	public static void main(String[] args) {
		String toBeReversed = "$@##%$^&*()&^%$#@!^%&^*()^*%$#@ &^*%$#^&*( ^%$^#%^&*(^%$^";
		StringBuilder st = new StringBuilder();
		char[] ch = toBeReversed.toCharArray();

		for (int i = toBeReversed.length() - 1; i >= 0; i--) {
			st.append(ch[i]);
		}
		System.out.println(st);
	}
}