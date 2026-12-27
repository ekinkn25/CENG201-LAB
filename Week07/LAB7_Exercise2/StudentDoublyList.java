public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // TODO 1: Insert a student at the end.
    public void insertEnd(Student student) {
        // Step 1: Create a new node.
        Node newNode = new Node(student);

        // Step 2: If the list is empty, update head and tail.
        if (head == null){
            head = tail = newNode;
        }

        // Step 3: Otherwise, connect the new node to the current tail.
        else {
            tail.next = newNode;
            newNode.prev = tail;

            // Step 4: Update tail.
            tail = newNode;
        }
    }

    // TODO 2: Search for a student using studentId.
    
    
    
    // Step 4: Return the student if found; otherwise return null.
    public Student search(int studentId) {

        // Step 1: Start from head.
        Node current = head;

        // Step 2: Traverse the list.
        while (current != null){
            // Step 3: Compare each student's ID with the given ID.
            // Step 4: Return the student if found; otherwise return null.
            if (current.data.studentId == studentId){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // TODO 3: Update a student's grade.
    
    public boolean updateGrade(int studentId, int newGrade) {
        // Step 1: Search for the student while calling the search method.
        Student student = search(studentId);

        // Step 2: If found, update the grade and return true.
        if (student != null){
            student.grade = newGrade;
            return true;
        }

        // Step 3: Otherwise, return false.
        return false;
    }

    // TODO 4: Delete a student using studentId.
    public boolean delete(int studentId) {
    // Step 1: Search for the node.
        Node current = head;
        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }
        if (current == null) {
            return false;                       
        }

        // Step 2: If the node is the head, update head.
        if (current == head) {
            head = current.next;
        }
        // Step 3: Otherwise, connect its previous node to its next node.
        else {
            current.prev.next = current.next;
        }

        // Step 4: If the node is the tail, update tail.
        if (current == tail) {
            tail = current.prev;
        }
        // Step 5: Otherwise, update the next node's prev reference.
        else {
            current.next.prev = current.prev;
        }

        // Step 6: Return true if deleted.
        return true;
    }

    // TODO 5: Display records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // TODO 7: Implement Selection Sort (iterative).

    public void selectionSort() {
        // Step 1: Start from the head.
        Node current = head;

        while (current != null) {
            // Step 2: Assume the current node contains the minimum grade.
            Node minNode = current;

            // Step 3: Traverse the remaining nodes to find the minimum grade.
            Node runner = current.next;
            while (runner != null) {
                if (runner.data.grade < minNode.data.grade) {
                    minNode = runner;
                }
                runner = runner.next;
            }

            // Step 4: Swap the Student references in the two nodes.
            Student temp = current.data;
            current.data = minNode.data;
            minNode.data = temp;

            // Step 5: Move to the next node and repeat.
            current = current.next;
        }
    }

    // TODO 8: Implement Insertion Sort (iterative).
    public void insertionSort() {
        // Step 1: Start from the second node.
        if (head == null) {
            return;
        }
        Node current = head.next;

        while (current != null) {
            // Step 2: Store the current student's information.
            Node position = current;

            // Step 3: Compare the current grade with previous grades.
            while (position.prev != null && position.prev.data.grade > position.data.grade) {
                // Step 4: Swap the datas of each students
                Student temp = position.data;
                position.data = position.prev.data;
                position.prev.data = temp;

                position = position.prev;
            }

            // Step 5: Continue until the end of the list.
            current = current.next;
        }
    }
}