package Assign13;

import java.util.Stack;

public class Stack_operations {

	public static void main(String[] args) {
		  Stack<Integer>sta =new Stack<>(); 
		  
		  
		  sta.push(10);
		  sta.push(20);
		  sta.push(30);
		  
		  System.out.println("top element:"+sta.peek()); 
		  
		  
		  System.out.println("popped element:"+sta.pop()); 
		  
		  
		  // display
		  System.out.println("stact after popped element:"+sta);
		  
		  
		  
		  
		  
		  

	}

}
