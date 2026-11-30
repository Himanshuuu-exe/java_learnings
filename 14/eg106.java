interface abcd
{
default public void tiger()
{
System.out.println("tiger Great");
}
}

interface abcdefgh
{
default public void tiger()
{
System.out.println("tiger Great");
}
}

class aaa implements abcd,abcdefgh
{

}

class eg106psp
{
public static void main(String gg[])
{
aaa a;
a=new aaa();
a.lion();
a.tiger();
}
}