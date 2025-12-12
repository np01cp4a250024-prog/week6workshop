import java.util.Scanner;

/**
 * Write a description of class q5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q5
{public static void main(String[] args)
    {
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};

        System.out.println("List of Districts:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter the number of districts: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] newDistricts = new String[n];

        System.out.println("Enter the district names:");
        for (int i = 0; i < n; i++) {
            System.out.print("District " + (i + 1) + ": ");
            newDistricts[i] = sc.nextLine();
        }

        
    }
}