interface abcd
{
default public void tiger()
{
System.out.println("tiger Great");
}
public void lion();
}

class aaa implements abcd
{
public void lion()
{
System.out.println("lion great");
}
public void tiger()
{
System.out.println("tiger two Great");
}
}

class eg105psp
{
public static void main(String gg[])
{
aaa a;
a=new aaa();
a.lion();
a.tiger();
}
}