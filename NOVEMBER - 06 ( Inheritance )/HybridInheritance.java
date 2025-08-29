class X
{
public void A()
{
System.out.println(123);
}
}
class Y extends X
{
public void B()
{
System.out.println(456);
}
}
class Z extends X
{
public void C()
{
System.out.println(789);
}
}
class V extends Y
{
public void D()
{
System.out.println(10);
}
}
public class HybridInheritance
{
public static void main(String[] args)
{
Y obj=new Y();
V obj2=new V();
obj.A();
obj2.B();
}
}
