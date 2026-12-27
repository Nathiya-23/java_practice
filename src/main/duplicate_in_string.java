package regular_expression;

public class duplicate_in_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="nathiya";
		String result="";
		for (int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(result.indexOf(ch)==-1) {
				result=result+ch;
			}
			
		}
		System.out.println(result);
		

	}

}
