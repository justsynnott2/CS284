/*
Justin Synnott
CS 284 RD
I pledge my honor that I have abided by the Stevens Honor System
 */

import java.util.Iterator;

public class TaskList<E>{

    private ListQueue<E> all;
    private ListQueue<E> active;
    private ListQueue<E> completed;
    private int LOW_PRIORITY = Integer.MAX_VALUE;
    private int HIGH_PRIORITY = 1;

    //Initializes the three ListQueues
    public TaskList(){
        all = new ListQueue<>();
        active = new ListQueue<>();
        completed = new ListQueue<>();
    }

    /* Adds an item into the active and all queues with the default priority (LOW_PRIORITY)
    returning true in all cases except where the item is null */
    public boolean createTask(E item){
        if(item == null){
            return false;
        }
        all.offer(item, LOW_PRIORITY);
        active.offer(item, LOW_PRIORITY);
        return true;
    }

    /* Adds an item into the active and all queues with the given priority
    returning true in all cases except where the item is null */
    public boolean createTask(E item, int priority){
        if(item == null){
            return false;
        }
        all.offer(item, priority);
        active.offer(item, priority);
        return true;
    }

    //Prints the top three highest priority tasks of the active queue
    public void printTopThreeTasks(){
        ListQueue.Node taskOne = null;
        ListQueue.Node taskTwo = null;
        ListQueue.Node taskThree = null;
        System.out.println("Top 3 Highest Priority Tasks: \n" +
                "------------------------------\n" +
                "Printing Top Three Tasks...");
        //Three checks for active's size to determine how many tasks to print out
        if(active.getSize() >= 1){
            taskOne = active.getFront();
            System.out.println("1. " + taskOne.getData());
        }
        if(active.getSize() >= 2){
            taskTwo = taskOne.getNext();
            System.out.println("2. " + taskTwo.getData());
        }
        if(active.getSize() >= 3){
            taskThree = taskTwo.getNext();
            System.out.println("3. " + taskThree.getData());
        }
    }

    //Prints out the tasks in active by calling printTasks
    public void showActiveTasks(){
        printTasks(active);
    }

    //Prints out the tasks in completed by calling printTasks
    public void showCompletedTasks(){
        printTasks(completed);
    }

    //Prints out the tasks in all by calling printTasks
    public void showAllTasks(){
        printTasks(all);
    }

    /* Given a queue, an iterator is used to move through the queue in order
    to print out each node in order */
    private void printTasks(ListQueue<E> queue){
        Iterator<E> iter = queue.iterator();
        int taskNumber = 1;
        while(iter.hasNext()){
            System.out.println(taskNumber + ". " + iter.next());
            taskNumber++;
        }
    }

    /* Removes the highest priority task from the front of the queue and returns true if it
    is successfully removed. If the queue is empty, it prints an error message and returns false. */
    public boolean crossOffMostUrgent(){
        if(active.getFront() == null){
            System.out.println("Unsuccessful operation! Please try again!");
            return false;
        }
        E removed = active.poll();
        completed.addRear(removed);
        System.out.println("Task is completed and removed from the list: " + removed + "\n" +
                "Successfully removed the most urgent task/top of the list task!");
        return true;
    }

    public boolean crossOffTask(int taskNumber){
        //If given task number is not contained in queue print error message
        if(taskNumber > active.getSize() || taskNumber <= 0){
            System.out.println("Unsuccessful operation! Please try again!");
            return false;
        }
        //Start from the front and count until the taskNumber is reached
        ListQueue<E>.Node<E> current = active.getFront();
        int queuePosition = 1;
        while(queuePosition < taskNumber){
            current = current.getNext();
            queuePosition++;
        }
        //Adds the node to completed, prints out a message, and then removes it from active
        completed.addRear(current.getData());
        System.out.println("Task number " + taskNumber + " is removed: " + current.getData() + "\n" +
                "Successfully removed the task number: " + taskNumber);
        active.remove(current);
        return true;
    }

    //Getter for the all ListQueue
    public ListQueue<E> getAll(){
        return all;
    }

    //Getter for the completed ListQueue
    public ListQueue<E> getCompleted(){
        return completed;
    }

    //Getter for the active ListQueue
    public ListQueue<E> getActive(){
        return active;
    }

}
