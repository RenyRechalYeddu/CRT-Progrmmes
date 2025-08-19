package array;
class student 
{
	int roll_no;
	public String name;
	student(int roll_no,String name)
{
		this.roll_no=roll_no;
		this.name=name;
}
	 void print()
{
		 System.out.println("name:"+name);
		 System.out.println("roll_no:"+roll_no);
		 System.out.println("--------------------------");
 }
}
	class array_object{
		public static void main(String[]args) {
			student [] o;
			o= new student[5];
			o[0]=new student(3208,"sameer");
			o[1]=new student(3207,"ashraf");
			o[2]=new student(3206,"mahesh");
			o[3]=new student(3205,"lokesh");
			o[4]=new student(3204,"ganesh");
			o[5]=new student(3203,"dinesh");
			for(int i=0;i<o.length;i++) {
				o[i].print();
			}

		}
	}