import java.util.*;
class A
{
int a;
A()
{
a=7;
}
A(int a)
{
this.a=a;
}
A(A ab)
{
a=ab.a;
}
}
public class main170
{
public static void main(String args[])
{
A a=new A();
A a1=new A(3);
A a2=new A(a1);
System.out.println(a.a);
System.out.println(a1.a);
System.out.println(a2.a);
}
}