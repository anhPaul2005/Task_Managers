import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add  2. Show  3. Update  4. Delete  0. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    manager.addTask(id, title);
                    break;

                case 2:
                    manager.showTasks();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New title: ");
                    String newTitle = sc.nextLine();
                    manager.updateTask(uid, newTitle);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int did = sc.nextInt();
                    manager.deleteTask(did);
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}
