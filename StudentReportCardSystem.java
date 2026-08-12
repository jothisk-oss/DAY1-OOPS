package oops;
class StudentReportCard{
	int roolNo;
	String name;
	int m1;
	int m2;
	int m3;
	int m4;
	int m5;
	int total;
	double avg;
	String grade;
	StudentReportCard(int roolNo,String name,int m1,int m2,int m3,int m4,int m5){
		 this.roolNo = roolNo;
		 this.name= name;
		 this.m1 = m1;
		 this.m2 = m2;
		 this.m3 = m3;
		 this.m4 = m4;
	     this.m5 = m5;
	     this.calculator();
	}
	void calculator() {
		total = this.m1+this.m2+this.m3+this.m4+this.m5;
		avg = total/5.0;
		if(avg > 95.00) grade = "O";
		else if(avg > 85.00) grade = "A+";
		else if(avg > 75.00) grade = "A";
		else if(avg > 70.00) grade = "B+";
		else if(avg > 65.00) grade = "B";
		else if(avg > 50.00) grade = "C";
		else grade = "U";
	}
	
	void get() {
		
		System.out.println(this.roolNo+"\n"+this.name+"\n"+this.m1+"\n"+this.m2+"\n"+this.m3+"\n"+this.m4+"\n"+this.m5+"\n"+this.total+"\n"+this.avg+"\n"+this.grade);
	}
}
public class StudentReportCardSystem {

	public static void main(String[] args) {
		StudentReportCard std = new StudentReportCard(41,"jothis",85,80,90,99,100);
		std.grade = "O";
		std.get();
		

	}

}
