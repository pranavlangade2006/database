class demo{
	public static void main(String[]args){
		System.out.println("find student who have not entroled by any course");
		System.out.println("ANS");
		System.out.println("select student.s_name");
		System.out.println("JOIN course c");
		System.out.println("ON s.s_id = c.c_id");
		System.out.println("groupby s_id");
		System.out.println("having s_id<1");
	}
}
