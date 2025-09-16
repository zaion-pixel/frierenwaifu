public class Student {
    private String name;
    private int age;

    public Student () {
       name = "No name yet ";
       age = 0;
    }
    public Student (String name, int age) {

        this.name = name;
        this.age = age;
    }
    public void display () {
        System.out.println(name + age);
    }
   public static void main(String[] args) {
       
       Student z = new Student();
       Student x = new Student("zaion ", 19);

       z.display();
       x.display();  
   }
}
