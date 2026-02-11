package studentregist;

import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class LoginDAO {
	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;

	}

	public int loginStudent(String user, String pass) {
		ArrayList al = (ArrayList) jdbcTemplate.queryForList("select*from admin  Where username='" + user + "' ");
		return al.size();
	}

	public int addStudent(Student s) {
		String query="insert into Studenttable values("+s.getId()+",'"+s.getName()+"',"+s.getAge()+",'"+s.getCourse()+"','"+s.getPhoneNumber()+"','"+s.getEmailId()+"')";  
		return jdbcTemplate.update(query);
	}   

	public List<Student> listStudent() {
		ArrayList<Student> al = (ArrayList) jdbcTemplate.queryForList("select*from Studenttable");
		return al;
	}

	public void editStudent(Student s) {
		String query=" update Studenttable SET Name='"+s.getName()+"',Age="+s.getAge()+",Course='"+s.getCourse()+"',Phone_number='"+s.getPhoneNumber()+"',email_Id='"+s.getEmailId()+"'where Id="+s.getId()+"";  	}

	public int deleteStudent(Student s) {
		String query = "delete from studenttable where id=" + s.getId() + "";
		return jdbcTemplate.update(query);
	}

}
