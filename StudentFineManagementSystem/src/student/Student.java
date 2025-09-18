package student;

public class Student {
      private String Stud_name;
      private String Stud_rollno;
      private String Stud_Address;
      private long Stud_phoneNO;
      private String Dept;
      private Double Transaction;
	public Student(String stud_name, String stud_rollno, String stud_Address, long stud_phoneNO, String dept,
			Double transaction) {
		Stud_name = stud_name;
		Stud_rollno = stud_rollno;
		Stud_Address = stud_Address;
		Stud_phoneNO = stud_phoneNO;
		Dept = dept;
		Transaction = transaction;
	}
	public String getStud_name() {
		return Stud_name;
	}
	public void setStud_name(String stud_name) {
		Stud_name = stud_name;
	}
	public String getStud_rollno() {
		return Stud_rollno;
	}
	public void setStud_rollno(String stud_rollno) {
		Stud_rollno = stud_rollno;
	}
	public String getStud_Address() {
		return Stud_Address;
	}
	public void setStud_Address(String stud_Address) {
		Stud_Address = stud_Address;
	}
	public long getStud_phoneNO() {
		return Stud_phoneNO;
	}
	public void setStud_phoneNO(long stud_phoneNO) {
		Stud_phoneNO = stud_phoneNO;
	}
	public String getDept() {
		return Dept;
	}
	public void setDept(String dept) {
		Dept = dept;
	}
	public Double getTransaction() {
		return Transaction;
	}
	public void setTransaction(Double transaction) {
		Transaction = transaction;
	}
	@Override
	public String toString() {
		return "Student [Stud_name=" + Stud_name + ", Stud_rollno=" + Stud_rollno + ", Stud_Address=" + Stud_Address
				+ ", Stud_phoneNO=" + Stud_phoneNO + ", Dept=" + Dept + ", Transaction=" + Transaction + "]";
	}
}