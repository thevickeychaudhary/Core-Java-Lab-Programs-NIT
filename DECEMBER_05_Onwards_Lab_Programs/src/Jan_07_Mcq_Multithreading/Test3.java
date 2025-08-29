package Jan_07_Mcq_Multithreading;

class Test3
{
public static void main(String args[])
{
new Thread()
{
public void run()
{
  System.out.println("task one");
}
}.start();

new Thread()
{
public void run()
{
  System.out.println("task two");
}
}.start();

}
}