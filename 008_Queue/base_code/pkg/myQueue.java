package pkg;
import java.util.Scanner;

public class myQueue {	
	/*  FIRST IN FIRST OUT  */
	Node head;
	Node tail;

	/* 
		Postcondition: The top will be null.
	*/
	public myQueue() {
		head = null;
		tail = null;
	}

	/*
		Adds a node to the end of the queue
	*/
	public void enqueue(int data){
		Node newNode = new Node(data);
		if (head == null) {
			head = newNode;
			tail = newNode;
		}
		else {
			tail.setNext(newNode);
			tail = newNode;
		}
	}

	/*
		Removes a node from the front of the queue
	*/
	public int dequeue(){
		Node temp = head;
		head = head.getNext();
		if (head == null) {
			tail = null;
		}
		return temp.getData();
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		return head == null;
	}

	/* 
		Returns the value of the frontmost element
	*/
	public int front(){
		return head.getData();
	}

	/*
		Returns the value at the end of the queue
	*/
	public int back(){
		return tail.getData();
	}

}
