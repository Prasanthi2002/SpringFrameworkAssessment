package firstspring;

public class Student {
	    public static void main(String[] args) {
	        Student_Course sc = new Student_Course();
	        sc.setSid(101);
	        sc.setSname("Batta");
	        sc.setCourseid(202);
	        sc.setCoursename("Spring Framework");

	        System.out.println("👨‍🎓 Student ID: " + sc.getSid());
	        System.out.println("👨‍🎓 Student Name: " + sc.getSname());
	        System.out.println("📘 Course ID: " + sc.getCourseid());
	        System.out.println("📘 Course Name: " + sc.getCoursename());
	    }
	}

