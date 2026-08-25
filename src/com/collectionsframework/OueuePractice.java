package com.collectionsframework;

import java.util.PriorityQueue;

public class OueuePractice {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> p=new PriorityQueue<Integer>();
		//add...offer,add
		//retrival..peek
		//remove..poll,remove
		
		
		//head..deletion
		//tail...insetion
		
		
		p.offer(33);
		p.offer(56);
		p.offer(32);
		p.offer(67);
		p.offer(90);
		System.out.println(p);
		//lowest element unnadi first vastundhi..
			System.out.println(p.peek());
			System.out.println(p);
			System.out.println(p.poll());
			System.out.println(p);
			
		//	p.remove ..okavela queue empty ga unte exception throw chestudhhi 
			//but poll ..null ni print chestundhi
			
			
			//indulo foreach ni use cheyakemu
			
			while(!p.isEmpty())
				System.out.println(p.poll());
			
			
			//comparator.reverseorder()..use cheste highest pripority ki highest value vastundhi
			
			//ArrayDeque---two sided queue
			
			
			//head--insertion/deletion
			//tail--insertion/deletion
			
			
			//add...offer,offerFirst,offerLast,add,addFirst,addLast
			//retrival..peek,peekFirst,peekLast
			//remove..poll,remove,pollFirst,pollLast
			
			
			/*default capacity..11.when elements are not added to the list
			 * initial capacity..11
			 * duplicate elements ..yes
			 * allow null values..no
			 * insertion order..no
			 * sorted order..no
			 * random access of elements..no
			 * synchronized..no...but we can use collections.synchronisedList()
			 * good at fifo*/
			
			
			
	}

}
