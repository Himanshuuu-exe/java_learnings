class aaa //code by Amit
{
public int doWhatever(int e, int f)
{
return e/f;
}
}

class bbb //by bobby
{
public int doSomething(int p, int q)
{
aaa a=new aaa();
int u=a.doWhatever(p,q)+10;
return u;
}
}

class eg118psp //by chetan
{
public static void main(String gg[])
{
int x,y,z;
try
{
x=Integer.parseInt(gg[0]);
y=Integer.parseInt(gg[0]);
bbb b=new bbb();
z=b.doSomething(x,y);
System.out.println(z);
}catch(ArrayIndexOutOfBoundsException aioobe)
{
System.out.println(aioobe);
}catch(ArithmeticException ae)
{
System.out.println(ae);
}
}
}
