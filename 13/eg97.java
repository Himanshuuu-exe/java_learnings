interface abcd
{
public void sam();
}

class aaa implements abcd
{
public void sam()
{
System.out.println("this is sam");
}

void tom()
{
System.out.println("this is tom");
}

}

class pqr
{
void sam()
{
System.out.println("T");
}
}

class jadoo extends aaa
{

}

class eg97psp
{
public static void main(String gg[])
{
abcd a;
a=new aaa();
a.sam();
//a.tom();
}
}