import java.util.*;

public class Biryani {

    Scanner sc = new Scanner(System.in);
    int vegBiryani_bill = 0;
    int pannerBiryani_bill = 0;

    void vegBiryani() {
        System.out.println("veg super");
        System.out.println("enter how many plates you want");
        int plates=sc.nextInt();
        vegBiryani_bill = plates*100;
        System.out.println(vegBiryani_bill+" Rupees");
    }

    void pannerBiryani() {
        System.out.println("panner super");
        System.out.println("enter how many plates you want");
        int plates=sc.nextInt();
        pannerBiryani_bill = plates*150;
        System.out.println(pannerBiryani_bill+" Rupees");
       
    }

    void menu() {
        while (true) {
            System.out.println("1) Veg Biryani");
            System.out.println("2) Panner Biryani");
            System.out.println("Enter the choice:");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    vegBiryani();
                    break;
                case 2:
                    pannerBiryani();
                    break;
                default:
                    System.out.println("Select available item");
                    System.exit(0);
            }
        }
    }


}
