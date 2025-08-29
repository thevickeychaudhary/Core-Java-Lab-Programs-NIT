class Base
{
int x = 19;
}

class Child extends Base
{
int x = 20;
void shows()
{
System.out.println(super.x);
System.out.println(x);

}
}
 class Inheritance2
{
public static void main (String args[])
 
{
    Child obj = new Child();
    obj.shows();       
}
}
