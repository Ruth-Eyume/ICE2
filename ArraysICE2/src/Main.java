import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        new Scanner(System.in);
//Months name
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun"};
        //Makeover data:
        int[][] makeovers = {
                {8, 2, 5},
                {7, 4, 5},
                {5, 5, 2},
                {2, 2, 3},
                {7, 7, 9},
                {7, 8, 5}
        };
        //Prints the header
        System.out.println("Home Makeover Report");
        System.out.println("-------------------------------------------------");
        System.out.printf("%-10s%-12s%-12s%-10s\n", " ", " Bathrooms", "Kitchens", "Garden");

        for (int i = 0; i < months.length; i++) {
            System.out.printf("%-10s%-12d%-12d%-10d\n", months[i], makeovers[i][0], makeovers[i][1], makeovers[i][2]);
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Monthly Totals\n");

//Print total per month and stars if total > 15
        for (int i = 0; i < months.length; i++) {
            int total = makeovers[i][0] + makeovers[i][1] + makeovers[i][2];
            System.out.printf("%-10s%-5d", months[i], total);

            if (total >=15) {
                System.out.println("  ***");


            }


            System.out.println();
        }


    }
}











