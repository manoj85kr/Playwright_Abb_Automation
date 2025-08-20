package Strings;

public class checkWhetherNumberInStrings {

	public static void main(String[] args) {
		String Name = "Ma808080noj";
		String Name1 = "Manojs";
		System.out.println(Name.matches("[0-9]+"));
		System.out.println(Name.repeat(10));
		System.out.println(Name.charAt(0));
		System.out.println(Name.codePointBefore(1));
		System.out.println(Name.concat(Name));
		System.out.println("Updating Skill Settings → LLM: %s | Token: %d | TopP: %s".formatted("Manoj", 1, 1));
		System.out.println(Name.hashCode());
		System.out.println(Name1.hashCode());
		System.out.println(Name.indent(9));
		System.out.println(Name.isBlank());
		System.out.println(Name.isEmpty());
		System.out.println(Name.lastIndexOf("j"));
		System.out.println(Name.chars().sorted());

//		for (char ch : Name.toCharArray()) {
//			if (Character.isDigit(ch)) {
//				System.out.println("String contains digits :" + ch);
//			} else {
//				System.out.println("String not contains digits :" + Name);
//			}
//		}
	}
}
