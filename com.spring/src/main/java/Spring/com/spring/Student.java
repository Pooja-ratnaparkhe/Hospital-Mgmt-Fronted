package Spring.com.spring;

public class Student {           //Primitive Type injection
	
	//variable declaration
	private  int studentId;
	private String StudentName; 
	private String StudentAddress;
	
	//getter and setter method
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	
	public String getStudentName() {
		return StudentName;
	}
	public void setStudentName(String studentName) {
		StudentName = studentName;
	}
	
	public String getStudentAddress() {
		return StudentAddress;
	}
	public void setStudentAddress(String studentAddress) {
		StudentAddress = studentAddress;
	}
	
	//ToString method  -> display the value on the console
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", StudentName=" + StudentName + ", StudentAddress=" + StudentAddress
				+ "]";
	}
	
	//parameterized constructor
	public Student(int studentId, String studentName, String studentAddress) {
		super();
		this.studentId = studentId;
		StudentName = studentName;
		StudentAddress = studentAddress;
	}
	
	//default constructor
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	

}
