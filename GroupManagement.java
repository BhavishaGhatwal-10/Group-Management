import java.util.ArrayList;
import java.util.Scanner;

class Group {
    String groupName;
    ArrayList<String> members;

    Group(String name) {
        groupName = name;
        members = new ArrayList<>();
    }

    void addMember(String member) {
        members.add(member);
        System.out.println(member + " added to the group.");
    }

    void removeMember(String member) {
        if (members.remove(member)) {
            System.out.println(member + " removed from the group.");
        } else {
            System.out.println("Member not found.");
        }
    }

    void displayMembers() {
        System.out.println("\nMembers of group: " + groupName);
        if (members.isEmpty()) {
            System.out.println("No members in the group.");
        } else {
            for (String m : members) {
                System.out.println("- " + m);
            }
        }
    }
}

public class GroupManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Group Name: ");
        String name = sc.nextLine();

        Group group = new Group(name);

        int choice;

        do {
            System.out.println("\n--- Group Management Menu ---");
            System.out.println("1. Add Member");
            System.out.println("2. Remove Member");
            System.out.println("3. Display Members");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter member name: ");
                    String member = sc.nextLine();
                    group.addMember(member);
                    break;

                case 2:
                    System.out.print("Enter member name to remove: ");
                    String remove = sc.nextLine();
                    group.removeMember(remove);
                    break;

                case 3:
                    group.displayMembers();
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}