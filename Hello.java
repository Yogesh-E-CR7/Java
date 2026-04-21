import java.lang.Hello;
import java.util.Scanner;

class A
{
    void m1()
    {
        System.out.println("java");
    }
}
class B extend A
{
    void m2()
    {
        System.out.println("Program");
    }
}
class C extend A
{
    void m3()
    {
        System.out.println("c");
    }
}
class Hello
{
    public static void main(String[] args)
    {
        c z = new c();
        z.m1();
        z.m2();
        z.m3();

    }
}