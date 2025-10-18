import java.util.*;
public class StudentManagementSystem 
{
	private List <Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent(){
		System.out.print("Enter Student ID\t: ");
        int id = sc.nextInt(); // new line charactors are still in scanner object --remove those by sc.nextLine().
        sc.nextLine();
        
        System.out.print("Enter Student Name\t: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Student Age\t: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Course\t: ");
        String course = sc.nextLine();
      
        Student s1 = new Student(id,name,age,course);
        students.add(s1);
        System.out.println("Student '"+name+"' was successfully added! \n");
    }

     public void viewStudents(){
		if(students.isEmpty()){
			System.out.println("No students found! \n");
		}
        else{
			for(Student s : students){
                 System.out.println();
				 System.out.println(s);
				 System.out.println();
			}
        }
     }


    public void menu(){
		while(true){
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
            System.out.println("3. Update Student");  
            System.out.println("4. Delete Student");  
            System.out.println("5. Search Student");  
            System.out.println("6. Exit");         
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();
            System.out.println();
            switch(choice){
				case 1:
                addStudent();
                break;
 
                case 2:
                viewStudents();
                break;

                case 3:
                updateStudent();
                break;

                case 4:
                deleteStudent();
                break;

                case 5:
                searchStudent();
                break;

                case 6:
                System.out.println("Exiting bye!");
                return;

                default:
                System.out.println("Invalid choice, Try again.\n");
            }             
		}
    } 

   
    
     public void updateStudent(){

        if(!students.isEmpty()){
		 System.out.print("Enter the ID of the student you wanted to update: ");
         int updateId = sc.nextInt();
         boolean found = false;
         for(Student s : students){
              
              int id = s.getId();
			  if(id == updateId) {
                 found = true;
				 System.out.println(s);
                 System.out.print("1. Name \n2. Age \n3. Course \nEnter your choice to update\t:");
          
                 int choice = sc.nextInt();
                 sc.nextLine();
                 
                 switch(choice){
					 case 1:{
                      System.out.print("Enter new name: ");
                      String name = sc.nextLine();
                      s.setName(name);
                      System.out.println();
                      break;
                    }

                    case 2:{
                      System.out.print("Enter new Age: ");
                      int age = sc.nextInt();
                      sc.nextLine();
                      s.setAge(age);
                      System.out.println();
                      break;
                    }

                    case 3:{
                      System.out.print("Enter new course: ");
                      String course = sc.nextLine();
                      s.setCourse(course);
                      System.out.println();
                      break;
                    }
                 
                    default:
                      System.out.println("Enter a valid choice! ");
                      return;
                 }
                 System.out.println("----SUCCESS----");
                 System.out.println("\n----Updated Student Details------");
                 System.out.println(s);  
                       
			 }
             
          }  
           if(!found){
			 System.out.println("Student not found! ");
           }
       } 
       else{
		 System.out.println("Students not yet added.");
       }       
    }  


   public void  deleteStudent(){
        if(students.isEmpty()){
			 System.out.println("No students available to remove!");
             return;
        }
 
	   System.out.print("Enter the ID of the student you want to delete: ");
       int id = sc.nextInt();
       sc.nextLine(); 
       boolean found = false;
       Iterator <Student> iterator = students.iterator();
       while(iterator.hasNext()){
		    Student s = iterator.next();
           if( s.getId() == id){
			   iterator.remove();
               System.out.println("Student "+ s.getName() + " removed successfully. ");
               found = true;
               break;
           }
       }
         if(!found)
            System.out.println("Student not found!");
   }

     public void searchStudent(){
		   if(students.isEmpty()){
			    System.out.println("Students not added yet.");
                return;
		   }

          System.out.print("Enter the ID of the student: ");
          int id = sc.nextInt();
          boolean found = false;
          for(Student s : students){
			  if (id== s.getId())
			  {
                  System.out.println("-----Student Deatils-----");
                  System.out.println(s);
                  found = true;
                  break;
			  }
          } if(!found){
			   System.out.println("Student not found!");
          }
     }
    
    public static void main (String[] args){
        StudentManagementSystem sms = new StudentManagementSystem();  
        sms.menu();
     
    }
}
