package oops;
class Employe {
	String empId;
	String empName;
	String gender;
	Employe(){
		System.out.println("constructor called");
	}
	Employe(String empId,String empName,String gender){
		this.empId=empId;
		this.empName=empName;
		this.gender=gender;
	
	}
	void empde() {
		System.out.println(this.empId+this.empName+this.gender);
	}
	
}

public class Constructor {
	public static void main(String[] args) {
		Employe e = new Employe();
		Employe E = new Employe("41","jozz","male");
		E.empde();
		e.empde();
	}
}
