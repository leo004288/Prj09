package collection01;

import java.util.List;
import java.util.Arrays;
import java.util.Collections;

public class ListTest {

	public static void main(String[] args) {
		
//		배열 -> ArrayList
		String [] names = {"홍길동","이길동","박길동","최길동"};
		List<String> nameList = Arrays.asList(names);
		System.out.println(nameList);
		
//		nameList.add("나길동");  // Arrays.asList() -> add() 할수없음 / size 변경불가
		for (int i = 0; i < nameList.size(); i++) { 
			String name = nameList.get(i);
			System.out.println(name + "");
		}
		System.out.println();
		
//		sort
//		Collectoin.sort(nameList);  // ascending sort
		Collections.sort(nameList);
		System.out.println(nameList);
		
//		reverse - 뒤집기
		Collections.reverse(nameList);
		System.out.println(nameList);
		
//		람다식 : (a, b) -> a.compareTo(b)
//		bollean func(String a, String b) {
//			return a.compareTo(b);
//		}
		
//		오름차순 정렬
		Collections.sort(nameList, (a,b) -> a.compareTo(b));
		System.out.println(nameList);

//		내림차순
		Collections.sort(nameList, (a,b) -> b.compareTo(a));
		System.out.println(nameList);
		
		
	} //

} //
