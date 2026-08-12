package oops;
class Student{
	int rollNo;
	String name;
	int age;
	String gender;
	void setValues (int rollNo, String name, int age, String gender){
		this.rollNo = rollNo;
		this.name=name;
		this.age=age;
		this.gender=gender;
	}
}
public class SchoolSystem {

	public static void main(String[] args) {
		Student s1 = new Student();
//		s1.rollNo = 41;
//		s1.name="jothis";
//		s1.age=19;
//		s1.gender="male";
		s1.setValues(41,"jothis",19,"male");
		System.out.println(s1.rollNo +" "+s1.name+" "+s1.age+" "+s1.gender);
		
	}

}
