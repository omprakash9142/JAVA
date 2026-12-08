import java.util.Scanner;
class Person
{
   String name;
   int id;
   Byte roll_no;
  public void credit()
   {
	   Scanner sc=new Scanner(System.in);
     System.out.println("Enter name :-");
	 name=sc.nextLine();
	 System.out.println("Enter id :-");
	 id=sc.nextInt();
	 System.out.println("Enter roll_no :-");
	 roll_no=sc.nextByte();
	  }
	  	 void disp(){
	   System.out.println("Enter name :-"+name);
	   System.out.println("Enter id :-"+id);
	   System.out.println("Enter roll_no :-"+roll_no);
		 }
}
	  
class Student_poly extends Person
{
     int marks;
   public void credit()
   {
     super.credit();
	 Scanner sw=new Scanner(System.in);
	  System.out.println("Enter marks :-");
	 marks=sw.nextInt();
	 }
	 
	 void disp(){
	   System.out.println("Enter name :-"+super.name);
	   System.out.println("Enter id :-"+super.id);
	   System.out.println("Enter roll_no :-"+super.roll_no);
	   System.out.println("Enter marks :-"+marks);
	   }
	public static void main(String[] args)
	{
	   Person s=new Student_poly();
	   s.credit();
	   s.disp();
	   }
}
	 
	 