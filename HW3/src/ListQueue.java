/*
Justin Synnott
CS 284 RD
I pledge my honor that I have abided by the Stevens Honor System
 */
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListQueue<E> {

    public class Node<E>{

        private E data;
        private Node<E> next;
        private int priority;

        public Node(E dataItem){
            data = dataItem;
            next = null;
            priority = Integer.MAX_VALUE;
        }

        public Node(E dataItem, int priority){
            data = dataItem;
            next = null;
            this.priority = priority;
        }

        public Node(E dataItem, Node<E> ref, int priority){
            data = dataItem;
            next = ref;
            this.priority = priority;
        }

        //Getter for Node's data
        public E getData(){
            return data;
        }

        //Getter for Node's next
        public Node<E> getNext(){
            return next;
        }

    }

    private class Iter implements Iterator<E>{

        private Node<E> next = front;

        //Returns true when a Node has a next that is not null, returns false otherwise
        public boolean hasNext(){
            return next != null;
        }

        /* Returns the data currently stored in the next Node, and then increments it to reference
        next's next */
        public E next(){
            if(!this.hasNext()){
                throw new NoSuchElementException();
            }
            else{
                E rData = next.data;
                next = next.next;
                return rData;
            }
        }

        //Unsupported operation for this implementation of the Iterator class
        public void remove(){
            throw new UnsupportedOperationException();
        }
    }

    private Node<E> front;
    private int size;

    public ListQueue(){
        front = null;
        size = 0;
    }

    public ListQueue(Node<E> first){
        front = first;
        size = 1;
    }

    //Getter for ListQueue's front
    public Node<E> getFront(){
        return front;
    }

    //Setter for ListQueue's front
    public void setFront(Node<E> front){
        this.front = front;
    }

    //Getter for ListQueue's size
    public int getSize(){
        return size;
    }

    //Returns the data of the node at the front of the queue
    public E peek(){
        return front.data;
    }

    /* Adds item to a position according to its priority. If there exists same-priority tasks
    in the list, item will be added after the existing same-priority level tasks. Throws
    NullPointerException if the item sent to the method is null. */
    public boolean offer(E item, int priority){
        if(item == null){
            throw new NullPointerException();
        }
        //If Queue is empty add new node to front
        else if(front == null){
            front = new Node(item, priority);
            size++;
            return true;
        }
        //If new node has greater priority than front add it as the new front
        else if(priority < front.priority){
            Node<E> offered = new Node(item, priority);
            offered.next = front;
            front = offered;
            size++;
            return true;
        }
        //Otherwise loop through Queue until the new node has greater priority
        else{
            Node<E> current = front;
            while(current.next != null){
                /* If the node has greater priority than the next node insert into
                queue before the next */
                if(priority < current.next.priority){
                    Node<E> offered = new Node(item, priority);
                    offered.next = current.next;
                    current.next = offered;
                    size++;
                    return true;
                }
                //If it doesn't move on to the next node
                current = current.next;
            }
            /* If loop finishes without finding a node with less priority
            than it, insert it at the end
             */
            current.next = new Node(item, priority);
            size++;
            return true;
        }

    }

    /* Adds item to the end of queue. It always returns true except it throws a NullPointerException
    if the item sent to the method is null. */
    public boolean addRear(E item){
        //If item is null throw exception
        if(item == null){
            throw new NullPointerException();
        }
        //If queue is null add item as the front node of the queue
        else if(front == null){
            front = new Node(item);
            return true;
        }
        //Otherwise increment until the end of the list and add the item there
        else{
            Node<E> current = front;
            while(current.next != null){
                current = current.next;
            }
            current.next = new Node(item);
            size++;
            return true;
        }
    }

    /* Returns the data at the front of the queue and removes it from the queue.
    Throws NullPointerException if the item at the front of the queue is null. */
    public E poll(){
        if(front == null){
            throw new NullPointerException();
        }
        else{
            E oldData = front.getData();
            front = front.next;
            size--;
            return oldData;
        }
    }

    /* Removes a given node from the queue returning true if it successfully removed and
    false if the node is not found in the queue */
    public boolean remove(Node<E> toBeRemoved){
        //If toBeRemoved is at the front set the front to reference the next Node
        if(front == toBeRemoved){
            front = front.next;
            size--;
            return true;
        }
        /* Otherwise loop through the queue until either toBeRemoved is found or until
        the end of the queue is reached which in that case return false */
        Node<E> current = front;
        Node<E> previous = null;
        while(current != null){
            /* If current is the node toBeRemoved then set current equal to the next Node
            and have the previous node point to it */
            if(current == toBeRemoved){
                current = current.next;
                previous.next = current;
                size--;
                return true;
            }
            //If not found in current iteration, increment previous and current
            else{
                previous = current;
                current = current.next;
            }
        }
        //If not found in queue
        return false;
    }

    //Returns an instance of the inter class defined above
    public Iterator<E> iterator(){
        return new Iter();
    }

}
