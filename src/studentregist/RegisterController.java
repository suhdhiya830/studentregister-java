package studentregist;

import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
@Controller
public class RegisterController {

	@RequestMapping("/")
	public ModelAndView showLogin() {
		return new ModelAndView("login");
	}

	@RequestMapping("/login")
	public ModelAndView Welcome(HttpServletRequest request) {
		ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("applicationcontext.xml");
		LoginDAO ld = (LoginDAO) ac.getBean("logindao");
		String user = request.getParameter("username");
		String pass = request.getParameter("password");

		int size = ld.loginStudent(user, pass);

		if (size == 1) {
			return new ModelAndView("welcome", "n", "WELCOME...");
		} else {
			return new ModelAndView("Login", "msg", "Invalid Username or password");
		}

	}

	@RequestMapping("/add")
	public ModelAndView addStudent() {
		return new ModelAndView("add");
	}

	@RequestMapping("/adddata")
	public ModelAndView Adddata(HttpServletRequest request, Student s) {
		ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("applicationcontext.xml");
		LoginDAO ld = (LoginDAO) ac.getBean("logindao");
		int id=Integer.parseInt(request.getParameter("studentid"));
		String name=request.getParameter("studentname");
		int age=Integer.parseInt(request.getParameter("age"));

		String course=request.getParameter("course");

		String phoneNumber=String.valueOf(request.getParameter("phonenumber"));
		String emailId=request.getParameter("emailid");

		ld.addStudent(s);
		return new ModelAndView("add", "m", "Data stored succcesfully");
	}

	@RequestMapping("/list")
	public ModelAndView listStudent() {
		return new ModelAndView("list");
	}

	@RequestMapping("/listdata")
	public ModelAndView Listdata() {
		ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("applicationcontext.xml");
		LoginDAO ld = (LoginDAO) ac.getBean("logindao");
		ld.listStudent();

		return new ModelAndView("List");

	}

	@RequestMapping("/edit")
	public ModelAndView edit() {
		return new ModelAndView("Edit");
	}

	@RequestMapping("/editdata")
	public ModelAndView Editdata(HttpServletRequest request, Student s) {
		ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("applicationcontext.xml");
		LoginDAO ld = (LoginDAO) ac.getBean("logindao");
		Integer.parseInt(request.getParameter("id"));
		
		request.getParameter("name");
		Integer.parseInt(request.getParameter("age"));
		
		request.getParameter("course");
		String.valueOf(request.getParameter("phonenumber"));
		request.getParameter("emailid");

		ld.editStudent(s);
		return new ModelAndView("Edit", "n", "Data updated succcesfully");
	}

	@RequestMapping("/delete")
	public ModelAndView delete() {
		return new ModelAndView("Delete");
	}

	@RequestMapping("/deletedata")
	public ModelAndView Deletedata(HttpServletRequest request, Student s) {
		ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("applicationcontext.xml");
		LoginDAO ld = (LoginDAO) ac.getBean("logindao");

		ld.deleteStudent(s);
		return new ModelAndView("Delete", "n", "Data deleted succcesfully");
	}

}
