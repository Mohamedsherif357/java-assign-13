package Assign13;

public class insert_Dequeue {

    int[] dq = new int[5];
    int front = -1, rear = -1;
    int size = 5;

   
    void insertFront(int x) {
        if (front == 0) {
            System.out.println("Insertion  front not possible");
            return;
        }

        if (front == -1) {
            front = rear = 0;
        } else {
            front--;
        }
        dq[front] = x;
    }

    void insertRear(int x) {
        if (rear == size - 1) {
            System.out.println("Insertion  rear not possible");
            return;
        }

        if (rear == -1) {
            front = rear = 0;
        } else {
            rear++;
        }
        dq[rear] = x;
    }

 
    void display() {
        if (front == -1) {
            System.out.println("Deque is empty");
            return;
        }

        for (int i = front; i <= rear; i++) {
            System.out.print(dq[i] + " ");
        }
    }

    public static void main(String[] args) {

    	insert_Dequeue d = new insert_Dequeue();

        d.insertRear(10);
        d.insertRear(20);
        d.insertFront(5);
        d.insertFront(2);

        System.out.println("Deque elements:");
        d.display();
    }
}
