import java.util.Scanner;

class Head {
}

class Friend extends Head {
    String friendName;
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Friend[] members = new Friend[3];

        System.out.print("Enter Head Name: ");
        String head = sc.nextLine();

        for (int i = 0; i < members.length; i++) {
            members[i] = new Friend();


            System.out.print("Enter Friend " + (i + 1) + " Name: ");
            members[i].friendName = sc.nextLine();
        }

        System.out.println("\n----- DETAILS -----");
        System.out.println("Head : " + head);

        for (int i = 0; i < members.length; i++) {
            System.out.println("Friend " + (i + 1) + " : "
                    + members[i].friendName);
        }

        sc.close();
    }
}