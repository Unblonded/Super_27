package pkg;
import java.util.Scanner;

public class myStack {
	/*  LAST IN FIRST OUT  */
	Node top;

	/* 
		Postcondition: The top will be null.
	*/
	public myStack() {
		top = null;
	}

	/*
		Insert a new Node on top of the stack
	*/
	public void push(int data){
		Node newNode = new Node(data);
		newNode.setNext(top);
		top = newNode;
	}

	/*
		Removes the top node of the stack
	*/
	public int pop(){
		Node temp = top;
		top = top.getNext();
		return temp.getData();
	}

	/*
		Returns the top value of the stack. Doesn't pop. 
	*/
	public int peek(){
		return top.getData();
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		return top == null;
	}
}
