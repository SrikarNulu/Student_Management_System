class Student 
{
	private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course){
		this.id = id;
        this.name = name;
        this.age = age;
        this.course =course;
    }
 
    public void setName(String name){this.name = name;}
    public String getName(){return name;}

    public void setAge(int age){this.age = age;}
    public int getAge(){return age;}

    public void setCourse(String course){this.course = course;}
    public String getCourse(){return course;}

    public int getId(){return id;}

    @Override
    public String toString(){
		 return "Student Id\t: "+ id + "\n" + 
                "Student Name\t: " + name + "\n" + 
                "Student Age\t: "+ age+"\n" +
                "Student course\t: " + course+"\n" ;  
    }
 
   /* public static void main (String [] args){
		 Student s1 = new Student(1,"Srikar Nulu", 23, "Java");
         System.out.print(s1);
    }*/
}
