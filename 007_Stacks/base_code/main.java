import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static int priority(char c) {
		if (c == '*' || c == '/' || c == '%') return 2;
		if (c == '+' || c == '-') return 1;
		return 0;
	}

	public static String toPostfix(String infix) {
		myStack stack = new myStack();
		String postfix = "";

		for (int i = 0; i < infix.length(); i++) {
			char c = infix.charAt(i);

			if (c == '(') {
				stack.push(c);
			}
			else if (c == ')') {
				while (!stack.isEmpty() && stack.peek() != '(') {
					postfix += (char) stack.pop();
				}
				if (!stack.isEmpty()) stack.pop();
			}
			else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '%') {
				while (!stack.isEmpty() && priority((char) stack.peek()) >= priority(c)) {
					postfix += (char) stack.pop();
				}
				stack.push(c);
			}
			else if (Character.isLetterOrDigit(c)) {
				postfix += c;
			}
		}

		while (!stack.isEmpty()) {
			postfix += (char) stack.pop();
		}
		return postfix;
	}

	public static void main(String args[]) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter an infix equation");
		String infix = scan.nextLine();

		String postfix = toPostfix(infix);

		for (int i = 0; i < postfix.length(); i++) {
			if (Character.isLetter(postfix.charAt(i))) {
				System.out.println("The answer is: " + postfix);
				return;
			}
		}

		myStack stack = new myStack();
		for (int i = 0; i < postfix.length(); i++) {
			char c = postfix.charAt(i);
			if (Character.isDigit(c)) {
				stack.push(c - '0');
			}
			else {
				int b = stack.pop();
				int a = stack.pop();
				if (c == '*') {
					System.out.println(a + " * " + b);
					stack.push(a * b);
				}
				else if (c == '+') {
					System.out.println(a + " + " + b);
					stack.push(a + b);
				}
				else if (c == '/') {
					System.out.println(a + " / " + b);
					stack.push(a / b);
				}
				else if (c == '-') {
					System.out.println(a + " - " + b);
					stack.push(a - b);
				}
				else if (c == '%') {
					System.out.println(a + " % " + b);
					stack.push(a % b);
				}
			}
		}
		System.out.println("The answer is: " + stack.pop());
	}
}
