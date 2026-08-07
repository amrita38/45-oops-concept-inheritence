class per{
    private String name;
    private int age;
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public int getAge(){
        return age;
    }
    public void setAge (int age)
    {
        if(age >=0)
        {
            this.age= age;
        }
        else 
            
        {
            System.out.println("Age can not be negative ");
        }

    }
}
public class Encapsulation{
    public static void main(String[]args)
    {
        per person =new per();
        person.setName("sejal");
        person.setAge(18);
        System.out.println("name:"+person.getName());
        System.out.println("age:"+person.getAge());
    }
}
