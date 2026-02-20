

package lydia.leapmonth1;

import java.util.Scanner;

public class Leapmonth1 {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a year: ");

        int year = scanner.nextInt();

        System.out.print("Enter a month (1-12): ");

        int month = scanner.nextInt();

        boolean isLeap = false;

        if (year % 4 == 0) {

            isLeap = true;

            if (year % 100 == 0) {

                if (year % 400 == 0) {

                    isLeap = true;

                } else {

                    isLeap = false;

                }

            }

        }

        if (isLeap) {

            System.out.println(year + " is a leap year.");

        } else {

            System.out.println(year + " is not a leap year.");

        }

        if (month == 2) {

            if (isLeap) {

                System.out.println("February has 29 days.");

            } else {

                System.out.println("February has 28 days.");

            }

        } else {

            System.out.println("Not February");

        }

        scanner.close();

    }

}