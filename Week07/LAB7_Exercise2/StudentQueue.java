public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    // TODO 1: Check whether the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }

    // TODO 2: Add a student to the rear of the queue.
    public void enqueue(Student s) {
        // Step 1: Create a new node.
        Node newNode = new Node(s);

        // Step 2: If the queue is empty, update front and rear.
        if (isEmpty()){
            front = rear = newNode;
        }

        // Step 3: Otherwise, connect the current rear to the new node.
        // Step 4: Update rear.
        else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // TODO 3: Remove and return the student at the front.
    public Student dequeue() {
        // Step 1: Check whether the queue is empty.
        if (isEmpty()){
            return null;
        }

        // Step 2: Store the data of the front node.
        Node front_node = front;

        // Step 3: Move front to the next node.
        front = front.next;

        // Step 4: If front becomes null, update rear to null.
        if(front == null){rear = null;}
        
        // Step 5: Return the removed student.
        return front_node.data;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}