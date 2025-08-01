package helloworldpackage;

public class MaxOf3 {

	public static void main(String[] args) {
		int a = 10;
		int b = 5;
		int c = 15;
		
		int max = a;
		 if (b > max) {
	            max = b;
	        }

	        if (c > max) {
	            max = c;
	        }

	        System.out.println(String.format("Max of %d, %d and %d is %d", a, b, c, max));
		
        }
	}


