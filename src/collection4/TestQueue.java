package collection4;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueue {

	public static void main(String[] args) {
//		Queue는 java에 class가 없음 -> LinkedList를 사용해 Queue를 흉내냄
//		java Queue는 interface이다
		Queue<String> queue = new LinkedList<>();
		queue.add("일");
		queue.add("월");
		queue.add("화");
		queue.add("수");
		queue.add("목");
		queue.add("금");
		queue.add("토");
		
		System.out.println(queue.size() + queue.poll());
		System.out.println(queue.size() + queue.poll());
		System.out.println(queue.size() + queue.poll());
		System.out.println(queue.size() + queue.poll());
		System.out.println(queue.size() + queue.poll());
		System.out.println(queue.size() + queue.poll());
		System.out.println(queue.size() + queue.poll());
	}

}
