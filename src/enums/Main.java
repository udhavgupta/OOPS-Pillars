package enums;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter Day: ");
        Scanner sc=new Scanner(System.in);
        String userInput=sc.nextLine();

        Day today=null;

        try {
            today = Day.valueOf((String) userInput.toUpperCase());
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Invalid day entered. Please enter a valid day of the week.");
        }


        switch (today){
            case MONDAY :{
                    System.out.println("Start of week");
                    break;
            }
            case TUESDAY:
                System.out.println("Second day of week");

            case FRIDAY :{
                System.out.println("end of week");
                break;
            }
            default:
                System.out.println("enjoy normal day");

        }
//        OrderStatus status=OrderStatus.SHIPPED;
//        Order o1=new Order(101,status);
//
//        o1.printStatus();

        System.out.println("enter role: ");
        String userInput1=sc.nextLine();

        Role role=null;
        try {
            role = Role.valueOf((String) userInput1.toUpperCase());
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Invalid role entered. Please enter a valid role.");
        }

         switch (role){
             case USER -> System.out.println("User is using");
             case ADMIN -> System.out.println("Admin is using");
             case GUEST -> System.out.println("Guest is using");
             default -> System.out.println("Invalid entry");
         }

    }
}
