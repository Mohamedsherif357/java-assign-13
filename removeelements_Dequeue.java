package Assign13;


public class removeelements_Dequeue
{
	    int[] a = {2, 5, 12, 18};
	    int front = 0, rear = 3;

	    void deleteFront() {
	        if (front > rear)
	            System.out.println("Deque is empty");
	        else
	            System.out.println("Deleted from front: " + a[front++]);
	    }

	    void deleteRear() {
	        if (front > rear)
	            System.out.println("Deque is empty");
	        else
	            System.out.println("Deleted from rear: " + a[rear--]);
	    }
public static void main(String[] args) {
	   removeelements_Dequeue de = new removeelements_Dequeue();

       de.deleteFront();
      de.deleteRear();
      de.deleteFront();

     System.out.print("Remaining elements: ");
     for (int i = de.front; i <= de.rear; i++)
        System.out.print(de.a[i] + " ");
}
}


	    	