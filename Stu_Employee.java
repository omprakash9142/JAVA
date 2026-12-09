import java.util.Scanner;
class UMS
{
    String First_name;
	String Last_name;
	byte Age;
	void getDetail(){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter First name:-");
	First_name=sc.nextLine();
	System.out.println("Enter Last name:-");
	Last_name=sc.nextLine();
	System.out.println("Enter your Age:-");
	Age=sc.nextByte();
	}
}
class Student extends UMS
{
  Scanner s = new Scanner(System.in);
   String Course_enroll;
   int Student_id;
  void getDetail()
  {
   super.getDetail();
   System.out.println("Enter your Course_Enrollment:-");
   Course_enroll=s.nextLine();
   System.out.println("Enter your Student_ID:-");
   Student_id=s.nextInt();
   }
   void display(){
   System.out.println("First_Name:-"+super.First_name);
   System.out.println("Last_Name:-"+super.Last_name);
   System.out.println("Age:-"+super.Age);
   System.out.println("Course Enroll:-"+Course_enroll);
   System.out.println("Student ID:-"+Student_id);
   }
}
class Employee extends Student
{
  Scanner m = new Scanner(System.in);
    int Salary;
	String Department_name;
	int Employee_id;
  void getDetail()
  {
    super.getDetail();
	
	System.out.println("Enter your Salary:-");
	Salary=m.nextInt();
	System.out.println("Enter your Department_name:-");
	Department_name=m.nextLine();
	System.out.println("Enter your Employee id:-");
	Employee_id=m.nextInt();
	}
	void display()
	{
	System.out.println("First_Name:-"+super.First_name);
	System.out.println("Last_Name:-"+super.Last_name);
	System.out.println("Age:-"+super.Age);
	System.out.println("Salary:-"+Salary);
	System.out.println("Department Name:-"+Department_name);
	System.out.println("Employee ID:-"+Employee_id);
	}
}
class Stu_Employee
{
  public static void main(String[] args)
  {
	  Scanner d = new Scanner(System.in);
	  System.out.println("=====MENU=====");
	  System.out.println("1. \nStudent Detail:-");
	  System.out.println("2. \nEmployee Detail:-");
	  System.out.println("3. Exit :-");
	  int choice=d.nextInt();
	  switch(choice)
	  {
		  case 1:
		  {
			  Student s=new Student();
			  s.getDetail();
			  s.display();
			  break;
		  }
		  case 2:
		  {
			  
            Employee e = new Employee();
	        e.getDetail();
	        e.display();
			break;
	       }
		   case 3:
		   {
			   System.out.println("====Ending the program====");
		   }
		   default:
		   System.out.println("Invalid choice");
		   
			   
       }
    }  
}