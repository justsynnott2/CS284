/*
Justin Synnott
CS 284 RD
I pledge my honor that I have abided by the Stevens Honor System
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class TestTaskList<E> {

    private TaskList<E> toDoList;
    private Scanner scan;

    public static void main(String args[]){
        TestTaskList test = new TestTaskList();
        test.printMenu();
    }

    /* Takes input for the 8 menu items and sends it to processMenuItem.
    Input must be an integer between 1 and 8 inclusive, otherwise an error message
    will be printed and the user will be prompted to enter input once more. This method
    loops until the user input is 8 */
    public void printMenu(){
        //Initializes toDOList and scan
        toDoList = new TaskList();
        scan = new Scanner(System.in);
        int input = 0;
        System.out.println("~~~ TO-DO List Program, created by truly yours ~~~");
        while(input != 8){
            //If the to-do list is empty indicate it, otherwise print it
            if(toDoList.getActive().getFront() == null){
                System.out.println("==> Currently there are NO items in the To-Do List");
            }
            else{
                System.out.println("Current TO-DO List:\n" +
                        "-------------------");
                toDoList.showActiveTasks();
            }
            //Print out the list of operations
            System.out.println("To add a new task without priority information, press 1.\n" +
                    "To add a new task with a priority information, press 2.\n" +
                    "To cross off the task at the top of the list, press 3.\n" +
                    "To cross off a certain task in the list, press 4.\n" +
                    "To see the top 3 highest priority tasks, press 5.\n" +
                    "To see the completed tasks, press 6.\n" +
                    "To see the all tasks that has been completed or still active, press 7.\n" +
                    "To quit the program, press 8.");
            //Take user input only if a integer from 1-8 is entered. Prints error when input is incorrect
            try{
                input = scan.nextInt();
                if(1<= input && input <= 8){
                    processMenuItem(input);
                }
                else{
                    System.out.println("ERROR! Please enter a number between 1 and 8 (included).");
                }
            }
            catch(InputMismatchException e){
                System.out.println("ERROR! Please enter a number between 1 and 8 (included).");
                scan = new Scanner(System.in);
            }
        }
        scan.close();
    }

    /* Receives input from printMenu and executes the respective operation. Returns
    true or false depending on the success of the called operation */
    private boolean processMenuItem(int menuItem){
        //Adds a task without priority to to-do list
        if(menuItem == 1){
            System.out.println("Please enter the task description: ");
            scan = new Scanner(System.in);
            String input = scan.nextLine();
            boolean passed = toDoList.createTask((E)input);
            if(passed){
                System.out.println("Successfully entered the task to the to-do list!");
                return true;
            }
            else{
                System.out.println("Failed to enter the task to the to-do list!");
                return false;
            }
        }
        //Adds task with priority to to-do list
        else if(menuItem == 2){
            System.out.println("Please enter the task description: ");
            Scanner scan = new Scanner(System.in);
            String input = scan.nextLine();
            System.out.println("Please enter a priority number (1 indicates highest priority, increasing\n" +
                    "numbers show lower priority) :");
            //Handles if input for priority is not an integer
            try{
                int priority = scan.nextInt();
                //Handles priority being less than 1
                if(priority < 1){
                    System.out.println("Priority should entered as an Integer greater than 0");
                    return false;
                }
                boolean passed = toDoList.createTask((E)input, priority);
                if(passed){
                    System.out.println("Successfully entered the task to the to-do list!");
                    return true;
                }
                else{
                    System.out.println("Failed to enter the task to the to-do list!");
                    return false;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Priority should entered as an Integer greater than 0");
                return false;
            }
        }
        //Crosses out task at the top of the list
        else if(menuItem == 3){
            return toDoList.crossOffMostUrgent();
        }
        else if(menuItem == 4){
            System.out.println("Please enter the task number you would like to cross off the list :");
            Scanner scan = new Scanner(System.in);
            try{
                int input = scan.nextInt();
                return toDoList.crossOffTask(input);
            }
            catch(InputMismatchException e){
                System.out.println("Unsuccessful operation! Please try again!");
                return false;
            }
        }
        else if(menuItem == 5){
            toDoList.printTopThreeTasks();
            return true;
        }
        else if(menuItem == 6){
            System.out.println("Completed Tasks:\n" +
                    "----------------");
            toDoList.showCompletedTasks();
            return true;
        }
        else if(menuItem == 7){
            System.out.println("All of the Tasks - Both completed and active:\n" +
                    "---------------------------------------------");
            toDoList.showAllTasks();
            return true;
        }
        else{
            return true;
        }
    }

}
