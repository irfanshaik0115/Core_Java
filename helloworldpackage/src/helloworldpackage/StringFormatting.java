package helloworldpackage;

public class StringFormatting {

	public static void main(String[] args) {
		String info = "";
		info+= "I am Bob the Builder,";
		info+= " ";
		info+= "Here to Help.";
		
		System.out.println(info);
		
		StringBuilder sb = new StringBuilder("");
		
		sb.append("my name is irfan");
		sb.append(" ");
		sb.append("I study in BMSIT");
		
		System.out.println(sb.toString());
		
		System.out.println("My name is irfan.\t i like badminton.\n hopefully i play it in college");

	}

}
