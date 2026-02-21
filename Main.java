import java.util.Scanner;
class Student{
        private String name;
        private int id;
        private int age;
        public String getName(){
            return name;
        }
        public void setName(String name){
            this.name=name;
        }
        public int getId(){
            return id;
        }
        public void setId(int id){
            this.id=id;
        }
        public int getAge(){
            return age;
        }
        public void setAge(int age){
            this.age=age;
        }
        public void displayDetails(){
            System.out.println("\n--- Student Details ---");
            System.out.println("Name:" + name);
            System.out.println("ID:" + id);
            System.out.println("Age:" + age);
        }
    }
class Main{
    public static void main(String[] args) {     
        Scanner input = new Scanner(System.in); 
        Student st= new Student();
        System.out.println("Enter Student name:");
        String name=input.nextLine();
        st.setName(name);
        System.out.println("Enter Student id:");
        int id=input.nextInt();
        st.setId(id);
        System.out.println("Enter Student age:");
        int age=input.nextInt();
        st.setAge(age);
        st.displayDetails();
        input.close();
    }
}
