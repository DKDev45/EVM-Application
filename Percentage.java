import java.util.Scanner;
class Percentage{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Marks");
		double marks = sc.nextInt();
		
		final double TOTAL_MARKS = 500;
		double result = (marks/TOTAL_MARKS)*100;
		
		String grade = "";
		String remark = "";
		
		if(marks<0 && marks>500){
			return;
		}
		
		if(result>=90){
			grade = "O";
			remark = "Outstanding";
		}else if(result>=75){
			grade = "A+";
			remark = "First class with distinction";
		}else if(result>=60){
			grade = "A";
			remark = "first Class";
		}else if(result>=50){
			grade = "B";
			remark = "Second Class";
		}else if(result>=35){
			grade = "c";
			remark = "Pass";
		}else{
			System.out.println("Fail");
		}
		
		System.out.println("Grade :"+grade);
		System.out.printf("Marks :"+marks);
		System.out.println("result :"+result);
	}
}
 