
class grandparent 
{
    void showgrandparent() 
    {
        System.out.println("This is GrandParent class");
    }
}
class Parent extends grandparent 
{
    void showParent() 
    {
        System.out.println("This is the Parent Class");
    }
}
class Child extends Parent
{
    void showChild() {
        System.out.println("This Child class");
    }
}
public class inheritance
{
    public static void main(String[] args) {
        Child obj = new Child();
        obj.showgrandparent();
        obj.showParent();
        obj.showChild();
    }
}