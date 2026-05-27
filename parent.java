class parent{
    int i=10;
    {
        m1();
        System.out.println("Parent Constructor");
    }
    public static void main(String[] args)
     {
        parent p=new Parent();
        System.out.println("parent main");
    }
    public void m1()
    {
        System.out.println(j);
    }
    int j=20;
}

class child extends parent
 {
int x=100;
{
    m2();
    System.out.println("child first instance block");
}
child()
{
    System.out.println("child constructor");
}
public static void main(String[] args) {
    child c=new child();
    System.out.println("child main");
}
public void m2()
{
System.out.println(y);
}
  {
    System.out.println("child second instance block");
  }  
  int y=200;
}