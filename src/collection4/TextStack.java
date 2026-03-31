package collection4;

import java.util.Stack;

public class TextStack {

	public static void main(String[] args) {
//		자바는 Stack을 class로 구현해놓음
		Stack<String> stack = new Stack<>();
		stack.push("apple");
		stack.push("Banana");
		stack.push("cherry");
		
		String st1 = stack.pop();
		String st2 = stack.pop();
		String st3 = stack.pop();
		
		System.out.println(st1);
		System.out.println(st2);
		System.out.println(st3);
		

	} //

} //
