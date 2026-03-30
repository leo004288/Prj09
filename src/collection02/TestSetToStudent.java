package collection02;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.TreeSet;

class student {
	private int    id;
	private String name;
	
	public student(int id, String name) {
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() {
		return "student [id=" + id + ", name=" + name + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		student other = (student) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
	
} //

public class TestSetToStudent {

	public static void main(String[] args) {
		
		ArrayList<student> studList = new ArrayList<>();
		
//		student s1 = new student(1, "가나");
		studList.add(new student(1, "가나"));
		studList.add(new student(2, "나나"));
		studList.add(new student(3, "다나"));
		studList.add(new student(4, "가나"));
		
		System.out.println(studList);
		System.out.println(studList.size());
		System.out.println("------------------------------------------------");
//		---------------------------------------
		HashSet<student> studSet = new HashSet<>();
		studSet.add(new student(1, "가나"));
		studSet.add(new student(2, "나나"));
		studSet.add(new student(3, "다나"));
		studSet.add(new student(4, "가나"));
		System.out.println(studSet);
		System.out.println(studSet.size());
		System.out.println("------------------------------------------------");
//		---------------------------------------
//		TreeSet<student> studSet2 = new TreeSet<>();
//		studSet2.add(new student(1, "가나"));
//		studSet2.add(new student(2, "나나"));
//		studSet2.add(new student(3, "다나"));
//		studSet2.add(new student(4, "가나"));
//		System.out.println(studSet2);
//		System.out.println(studSet2.size());
	} // 

} //
