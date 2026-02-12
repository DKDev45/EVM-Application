import java.util.Scanner;
class EVM
{
	static int bjp, cong, mns, shivsena, nota ;
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Population :");
		int population = sc.nextInt();
		
		
		for(int i=1; i<=population; i++){
			System.out.println("*** Apka Ek Vote Desh Nai Badal Sakta ***");
			System.out.println("1.BJP \n2.CONG \n3.MNS \n4.SHIVSENA \n5.NOTA");
			System.out.print("Enter Your Response :");
			String party = sc.next().toUpperCase();
			
			if(party.equals("BJP")){
				bjp++;
				System.out.println("You have voted for BJP");
			}
			else if(party.equals("CONG")){
				cong++;
				System.out.println("You have voted for CONGRESS");
			}else if(party.equals("MNS")){
				mns++;
				System.out.println("You have voted for MNS");
			}else if(party.equals("SHIVSENA")){
				shivsena++;
				System.out.println("Your have voted for SHIVSENA");
			}else if(party.equals("NOTA")){
				nota++;
				System.out.println("You have voted for NOTA");
			}else{
				System.out.println("Invalid Input");
				i--;
			}
			
			
		}
		System.out.println(" ");
		System.out.println("final Voting Calaulation\n");
		System.out.println("bjp :"+bjp);
		System.out.println("congress :"+cong);
		System.out.println("mns :"+mns);
		System.out.println("shivsena :"+shivsena);
		System.out.println("nota :"+nota);
		
		if(bjp>=cong && bjp>=mns && bjp>=shivsena && bjp>=nota){
			System.out.println(" bjp is won the election by "+ bjp+" votes);
		}else if(cong>=mns && cong>=shivsena && cong>=nota){
			System.out.println("congress won the election by "+cong+" votes);
		}else if(mns>=shivsena && mns>=nota){
			System.out.println("mns won the election by "+mns+" votes);
		}else if(shivsena>=nota){
			System.out.println("shivsena won the election "+shivsena+" votes);
		}else{
			System.out.println("not any party won");
		}
		
		
		

			
	}
}