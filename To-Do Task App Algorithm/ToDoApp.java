import java.util.ArrayList;
import java.util.Scanner;

public class ToDoApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<Task>();

        int option = 0;

        while(option != 4) {

            System.out.println();
            System.out.println("Main Menu");
            System.out.println("1) Add task");
            System.out.println("2) View tasks");
            System.out.println("3) Complete task");
            System.out.println("4) Exit");
            System.out.print("Option: ");

            try {
                if (sc.hasNextInt()) {
                    option = sc.nextInt();
                } else {
                    sc.nextLine();
                    option = 0;
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }
                sc.nextLine();

                if(option == 1) {
                    System.out.print("Description: ");
                    String d = sc.nextLine();

                    System.out.print("Due date: ");
                    String dt = sc.nextLine();

                    tasks.add(new Task(d, dt));
                }

                else if(option == 2){
                    if(tasks.isEmpty()) {
                        System.out.println("No tasks yet.");
                    } else {
                        System.out.println("\n--- Task List ---");
                        for(int i=0; i < tasks.size(); i++){
                            System.out.println((i+1) + ") " + tasks.get(i).toString());
                        }
                        System.out.println("-----------------");
                    }
                }

                else if(option == 3) {
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks to complete.");
                        continue;
                    }

                    System.out.println("\n--- Select Task to Complete ---");
                    for(int i=0; i < tasks.size(); i++){
                        System.out.println((i+1) + ") " + tasks.get(i).toString());
                    }
                    System.out.println("-------------------------------");
                    
                    System.out.print("Enter task number to complete: ");

                    if (sc.hasNextInt()) {
                        int n = sc.nextInt();
                        sc.nextLine();

                        if(n > 0 && n <= tasks.size()) {
                            if(tasks.get(n-1).isCompleted()) {
                                System.out.println("Task " + n + " is already completed.");
                            } else {
                                tasks.get(n-1).markCompleted();
                                System.out.println("Task " + n + " completed.");
                            }
                        } else {
                            System.out.println("Invalid task number.");
                        }
                    } else {
                        sc.nextLine();
                        System.out.println("Invalid input. Please enter a number.");
                    }
                }

                else if(option == 4) {
                    int completedCount = 0;
                    for (Task t : tasks) {
                        if (t.isCompleted()) {
                            completedCount++;
                        }
                    }
                    System.out.println("\n--- Summary ---");
                    System.out.println("Total Tasks: " + tasks.size());
                    System.out.println("Completed: " + completedCount);
                    System.out.println("Pending: " + (tasks.size() - completedCount));
                    System.out.println("---------------");
                }
                
                else {
                    System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                sc.nextLine();
                option = 0;
            }
        }

        System.out.println("Exiting application. Goodbye!");
        sc.close();
    }
}