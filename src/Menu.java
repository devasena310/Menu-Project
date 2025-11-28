import java.util.*;
public class Menu {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Biryani b=new Biryani();
		IceCream i=new IceCream();
		CoolDrinks c=new CoolDrinks();
		while(true)
		{
			System.out.println("1)biryani :");
			System.out.println("2)ice cream :");
			System.out.println("3)cool drinks :");
			System.out.println("4)Bill :");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				b.menu();
				break;
			case 2:
				i.menu();
			case 3:
				c.menu();
			case 4:
				
			default:
				System.out.println("thanks for visting");
				System.exit(0);
				
				
			}
		}
	}

}
