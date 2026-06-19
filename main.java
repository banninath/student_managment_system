import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.StringTokenizer;

class Student{
        private int id;
       private String name;
        private float marks;

    private static int totalStudents=0;

        Student(int id,String name , float marks){
            this.id=id;
            this.name=name; 
            this.marks=marks;
            totalStudents++;
        }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public float getMarks(){
        return marks;
    }
    public static int getTotalStudents(){
        return totalStudents;
    }
public void setName(String name){
    this.name=name;
}
public void setMarks(float marks){
    if(marks>=0 && marks <=600){
    this.marks=marks;
    }else{
        System.out.println("Invalid marks");
    }
}
 public static void decreaseTotalStudent(){
        totalStudents--;
    }

        public String toString(){
            
            return id +" "+name+" "+marks;
            
        }
    }
public class main{
     static void viewStudents(ArrayList<Student> students){

        if(students.size()==0){
            System.out.println("no students available");
            return;
        }
        
        for(int i=0;i<students.size();i++){
            System.out.println(students.get(i).toString());
            
            
        }

    }
     static void addStudent(Scanner s,ArrayList<Student> students){
        if(students.size()<10){
         System.out.println("enter your id");
         int id=0;
         try{
         id=s.nextInt();
        }catch(Exception e){
            System.out.println("INvalid input");
            s.nextLine();
            return ;
        }
        boolean exists=false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==id){
                exists=true;
                System.out.println("id already exists");
                break;
            }
        }
        if(exists==false){
       s.nextLine();
        System.out.println("enter your name:");
        String name=s.nextLine();
        System.out.println("enter your marks ");
        float mark=0;
        try{
         mark=s.nextFloat();
        }catch(Exception e){
            System.out.println("Invalid input");
            s.nextLine();
            return ;
        }

        students.add(new Student(id,name,mark));
        saveStudents(students);
        System.out.println("student added");
       
        
        }
       
        }else{
            System.out.println("array full");
        }
         return;
         
    }


    
     static void searchStudent(Scanner s,ArrayList<Student> students){
        System.out.println("enter student id to search:");
        int idh=s.nextInt();
        boolean found=false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==idh){
                System.out.println(students.get(i));
                found=true;
            }
        }
        if(found==false){
            System.out.println("student details not found");
        }
    }

     static void deleteStudent(Scanner s,ArrayList<Student> students){
         System.out.println("enter student id to delete:");
        int ide=s.nextInt();
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==ide){
              students.remove(i);
              Student.decreaseTotalStudent();
              saveStudents(students);
              System.out.println("student deleted");
              
              break;
            }
            
        }

        return ;

    }

    static  void updateStudent(Scanner s,ArrayList<Student> students){
        System.out.println("enter id to update:");
        int inp=s.nextInt();
        s.nextLine();
        boolean found=false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==inp){
                System.out.println("enter new name");
                String newName =s.nextLine();
                
                System.out.println("enter new marks");
                float  newMarks=0;
                try{
                    newMarks=s.nextFloat();
                }catch(Exception e){
                    System.out.println("invalid marks input");
                    s.nextLine();
                    return;
                }
                //students[i].name= newName;
                students.get(i).setMarks(newMarks);
               // students[i].marks=newMarks;
               students.get(i).setName
               (newName);
               saveStudents(students);
                    found=true;
                    System.out.println("student updated");

            }
        }
        if(found==false){
            System.out.println("id not found");
        }

    }

    static void saveStudents(ArrayList<Student> students){
        try{
            FileWriter writer = new FileWriter("students.txt");


            for(int i=0;i<students.size();i++){
                writer.write(students.get(i).toString());
                writer.write("\n");
               
            }
             writer.close();
            }
            catch(IOException e){
                System.out.println("file error");

            }
        
    }

static void loadStudents(ArrayList<Student> students){
    try{
            File file=new File("students.txt");
            Scanner fileScanner =new Scanner(file);
            while(fileScanner.hasNextLine()){
                String line = fileScanner.nextLine();
                String[] data=line.split("\\s+");
                int id=Integer.parseInt(data[0]);
                String name=data[1];
                float marks =Float.parseFloat(data[2]);
                students.add(new Student(id,name,marks));
            }
            fileScanner.close();
    }catch(FileNotFoundException e){
        System.out.println("file not found");
    }
}



 public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    System.out.println("welcome to student management system");
    System.out.println("enter your name:");
    String nam=s.nextLine();
    System.out.println("welcome  "+nam);
    
  ArrayList<Student> students=new ArrayList<Student>();
  loadStudents(students);
   int choice=0;
   
do{

    System.out.println("1.Add students");
    System.out.println("2.view students");
    System.out.println("3.search details");
    System.out.println("4.delete element");
    System.out.println("5. update element");
    
    System.out.println("6. total students");
    System.out.println("7.Exit");
 System.out.println("enter your choice");
 try{
      choice=s.nextInt();
   }catch(Exception e){
    System.out.println("Invalid");
    s.nextLine(); //clears input from scanner
        continue;
   }
   switch(choice){
    case 1:
         addStudent( s, students);
         break;
    case 2:
        viewStudents(students);
        break;
    case 3:
        searchStudent(s,students);
        break;
    case 4:
         deleteStudent(s,students);
        break;
    case 5:
        updateStudent(s,students);
        break;
    case 6:
        System.out.println(Student.getTotalStudents());
        break;
    case 7:
        System.out.println("exiting...");
        break;
    default:
        System.out.println("Invalid choice");
   }
}while(choice !=7);

    }
}