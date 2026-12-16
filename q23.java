class demo{
	public static void main(String[]args){
		System.out.println("find the student who entrolled in the most exprensive course ");
		System.out.println("ANS");
		System.out.println("select s.name,course_name,course_fees");
		System.out.println("JOIN course c");
		System.out.println("ON s.s_id = c.s_id");
		System.out.println("WHERE course_fees>(select MAX(fees) feom course)");
		}
}
