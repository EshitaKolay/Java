package com.dec8;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Queue<Integer>q=new PriorityQueue<Integer>();
		q.offer(10);
		q.offer(5);
		q.offer(5);
		q.offer(2);
		q.offer(4);
		
		System.out.println(q);
		
		q.poll();
		System.out.println(q);
		System.out.println(q.peek());
		
		Queue<Integer>aq=new ArrayDeque<Integer>();
		aq.offer(10);
		aq.offer(5);
		aq.offer(5);
		aq.offer(2);
		aq.offer(4);
		System.out.println(aq);
		aq.remove();
		System.out.println(aq);
	}

}
