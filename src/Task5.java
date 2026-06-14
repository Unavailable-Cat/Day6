
class Student{
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class StudentWithEqualsMethod extends Student{
    public StudentWithEqualsMethod(int id, String name) {
        super(id, name);
    }


    public boolean equals(Object obj){
        if(this.getClass()==obj.getClass()){
            StudentWithEqualsMethod student=(StudentWithEqualsMethod) obj;
            if((this.getId()==student.getId()) && (this.getName().equals(student.getName())))
                return true;
        }
        return false;
    }
}

public class Task5 {
    public static void main(String[] args) {
        Student student1=new Student(1,"Sanket");
        Student student2=new Student(1,"Sanket");

        StudentWithEqualsMethod student3=new StudentWithEqualsMethod(1,"Sanket");
        StudentWithEqualsMethod student4=new StudentWithEqualsMethod(1,"Sanket");

        System.out.print("student1==student2 returns: ");
        System.out.println(student1==student2);

        System.out.print("student1.equals(student2) returns: ");
        System.out.println(student1.equals(student2));

        System.out.print("student3.equals(student4) returns: ");
        System.out.println(student3.equals(student4));
    }
}
