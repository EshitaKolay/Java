package com.dec8;

import java.util.Stack;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stack<String>stack=new Stack<String>();
		
		stack.push("chiki");
		stack.push("turturi");
		stack.push("tuktuki");
		stack.push("jiya");
		System.out.println(stack);
		System.out.println("Top element of stack:"+stack.peek());
		
		stack.pop();
		System.out.println(stack);
		for(String s:stack) {
			System.out.println(s);
		}
		if(stack.isEmpty()) {
			System.out.println("Stack is empty");
		}
		else{
			System.out.println(stack);
		}
	}

}
