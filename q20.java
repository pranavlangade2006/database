class demo{
	public static void main(String[]args){
		System.out.println("find student who enroll in more than one courses");
		System.out.println("ANS");
		System.out.println("select s_name,count_course from student s");
		System.out.println("JOIN course c");
		System.out.println("ON s.s_id=c.s_id");
		System.out.println("having count(course.course_id)>1");
	}
}
