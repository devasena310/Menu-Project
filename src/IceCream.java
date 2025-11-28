import java.util.*;
public class IceCream {
	Scanner sc = new Scanner(System.in);
	void vennela()
	{
		System.out.println("vennela flavor");
	}
	void butterscratch()
	{
		System.out.println("butterscratch flavor");
	}
	void chocolate() {
		System.out.println("it's chocolate flavor");
	}
	void menu(){
		while(true)
		{
			System.out.println("1)vennela icecream");
			System.out.println("2)butterscratch icecream");
			System.out.println("3)chocolate icecream");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:
				vennela();
				break;
			case 2:
				butterscratch();
				break;
			case 3:
				chocolate();
				break;
			default:
				System.out.println("select given items");
				System.exit(0);
			}
		}
	}
}
