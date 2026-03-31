//  public class oops{
//  String name;
//  int age;

//     public oops(String n,int a)
// {
//     name = n;
//     age = a;

// }
// public void show()                          construct
// {
//     System.out.println(name);
//     System.out.println(age);
// }

//     public static void main(String[] args) {
        
//     oops o = new oops("Ram", 18);
//     o.show();
    
//     }
// }



public class oops{
 private String name;
 private int age;
    public oops(String n,int a)
{
    name = n;
    age = a;

}



public void getName(){
    return name;
}
public void setName(String name){
this.name = name;
}
public void getaAge(){
return age;
}
public void setAge(int age){
this.age=age;                          
}
   public void show()
{
    System.out.println(name);
    System.out.println(age);
}
 


    public static void main(String[] args) {
        
    oops o = new oops();
    o.setAge(20);
    o.setName("pankaj")
    o.show();

    
    }
}