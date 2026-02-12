/*Queue using Linked List
Difficulty: BasicAccuracy: 45.6%Submissions: 175K+Points: 1Average Time: 20m
Implement a Queue using a Linked List, this queue has no fixed capacity and can grow dynamically until memory is available.
The Queue must support the following operations:

(i) enqueue(x): Insert an element x at the rear of the queue.
(ii) dequeue(): Remove the element from the front of the queue.
(iii) getFront(): Return front element if not empty, else -1.
(iv) isEmpty(): Return true if the queue is empty else return false.
(v) size(): Return the number of elements currently in the queue.

There will be a sequence of queries queries[][]. The queries are represented in numeric form:

1 x : Call enqueue(x)
2: Call dequeue()
3: Call getFront()
4: Call isEmpty()
5: Call size()
You just have to implement the functions enqueue, dequeue, getFront,  isEmpty and size. The driver code will handle the input and output.
*/

// Node class
class Node {
    int data;
    Node next;

    Node(int new_data) {
        data = new_data;
        next = null;
    }
}

// Queue class
class myQueue {
    
        private Node start;
        private Node end;
        private int count;

    public myQueue() {
        start = null;
        end = null;
        count = 0;
        // Initialize your data members
        
        
    }

    public boolean isEmpty() {
        // check if the queue is empty
        if(start==null){
            return true;
        }
        else{
            return false;
        }
    }

    public void enqueue(int x) {
        // Adds an element x at the rear of the queue.
        
        Node newnode = new Node(x);
        if(isEmpty()){
            start = newnode;
            end = newnode;
        }
        
        else{
            end.next = newnode;
            end = newnode;
            
            
        }
        count++;
    }

    public void dequeue() {
        // Removes the front element of the queue
        start = start.next;
        count--;
    }

    public int getFront() {
        // Returns the front element of the queue.
        // If queue is empty, return -1.
        if(start==null)return -1;
        else return start.data;
    }

    public int size() {
        // Returns the current size of the queue.
        return count;
    }
}
