import java.util.Scanner;
class IfExample
{
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		/*System.out.println("Exe starts");
		
		if(!true){
			System.out.println("Hello");
		}else{
			System.out.println("Bye");
		}
		
		System.out.println("Exe Ends");
		
		//even odd
		int n = 7;
		
		if(n%2 == 0){
			System.out.println(n+" is even number);
		}else{
			System.out.println(n+" is odd number");
		}*/
		
		//vowels and consonants
		
		System.out.print("Enter a character :");
		char ch = sc.next().charAt(0);
		
		/*if(!(ch == 'A' || ch== 'a') || (ch == 'E' || ch== 'e') || (ch == 'I' || ch== 'i') || (ch == 'O' || ch== 'o') || (ch == 'U' || ch== 'u')){
			System.out.println(ch+" is a consonant");
		}else if((ch == 'A' || ch== 'a') || (ch == 'E' || ch== 'e') || (ch == 'I' || ch== 'i') || (ch == 'O' || ch== 'o') || (ch == 'U' || ch== 'u')){
		    System.out.println(ch+" is vowel");
		}else{
			System.out.println(ch+" is not vowel or consonant");
		}*/
		
		
		
		if((ch == 'A' || ch== 'a') || (ch == 'E' || ch== 'e') || (ch == 'I' || ch== 'i') || (ch == 'O' || ch== 'o') || (ch == 'U' || ch== 'u')){
			System.out.println(ch+" is a vowel");
		}else{
			System.out.println(ch+" is a consonant");
		}
	}
}