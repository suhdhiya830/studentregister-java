package studentregist;

public class Student {
	private int id;
	private String name;
	private int age;
	private String course;
	private String phoneNumber;
	private String emailId;

	public Student() {
	}

	public Student(int id, String name, int age, String course, String phoneNumber, String emailId) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.course = course;
		this.phoneNumber = phoneNumber;
		this.emailId = emailId;

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getCourse() {
		return course;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;

	}

}
