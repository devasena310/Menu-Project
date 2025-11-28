import java.util.*;
public class CoolDrinks
{
	Scanner sc=new Scanner(System.in);
	void sprite()
	{
		System.out.println("order Sprite");
	}
	void thumpsUp()
	{
		System.out.println("order thumpsUp");
	}
	void mazaa()
	{
		System.out.println("order mazaa");
	}
	void menu()
   {
	while(true)
	{
		System.out.println("1)sprite");
		System.out.println("2)thumpsUp");
		System.out.println("3)mazaa");
		
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			sprite();
			break;
		case 2:
			thumpsUp();
			break;
		case 3:
			mazaa();
			break;
		
		default:
			System.out.println("select item within the menu");
			System.exit(0);
		}
	}
  }
}


