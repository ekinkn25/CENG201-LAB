/**
 * Represents the doubly linked list for the music playlist.
 *
 * Your Name:        Ekin Karıncalı
 * Your Student ID:  230446019
 * Your Date:        19.10.2026
 */

public class MusicPlaylist {

    //create private instants of the doubly linked list: 
    // -  head, tail and current
    private SongNode head;
    private SongNode tail;
    private SongNode current;

    

    // constructor: The head,tail and current should be initialized to null in the beginning
    public MusicPlaylist(){
        head = null;
        tail = null;
        current = null;
    }

    // Add a song to the end of the playlist
    public void addSong(String title) {

        // TODO
        // 1. Create a new SongNode
        SongNode newNode = new SongNode(title);

        // 2. If the playlist is empty, make the new node
        //    head, tail and current
        if(head == null){
            head = newNode;
            tail = newNode;
            current = newNode;
        }

        // 3. Otherwise, add the new node after tail
        else{
            tail.next = newNode;

            // 4. Update both next and prev pointer
            newNode.next = null;
            newNode.prev = tail;

            // 5. Update tail
            tail = tail.next;
        }
    }


    // Remove a song from the playlist
    public void removeSong(String title) {
        SongNode temp = head;

        while (temp != null && !temp.title.equals(title)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        if (temp == head) {
            head = temp.next;
        } else {
            temp.prev.next = temp.next;
        }

        if (temp == tail) {
            tail = temp.prev;
        } else {
            temp.next.prev = temp.prev;
        }

        if (temp == current) {
            if (temp.next != null) {
                current = temp.next;
            } else {
                current = temp.prev;
            }
        }

        System.out.println("Removed: " + title);
    }


    // Move to the next song
    public void nextSong() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the last song of the playlist.");
        }
    }


    // Move to the previous song
    public void previousSong() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the first song of the playlist.");
        }
    }


    // Display the current song
    public void displayCurrentSong() {
        if (current == null) {
            System.out.println("The playlist is empty.");
        } else {
            System.out.println("Current Song: " + current.title);
        }
    }


    // Display all songs
    public void displayPlaylist() {
        SongNode temp = head;
        while (temp != null) {
            System.out.print(temp.title + " <-> ");
            temp = temp.next;
        }
        System.out.println("END");
    }
}
