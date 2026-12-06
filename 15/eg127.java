class SomeException extends Exception
{
public SomeException(String message)
{
super(message);
}
}

class aaa //Amit
{
public int doWhatever(int e,int f) throws SomeException
{
if(f==0) throw new SomeException("Can not divide by zero");
return e/f;
}
}

class bbb //Bobby
{
public int doSomething(int p, int q) throws SomeException
{
aaa a=new aaa();
int u=a.doWhatever(p,q);
return u;
}
}

class eg127psp //Chetan
{
public static void main(String gg[]) throws SomeException
{
int x,y,z;

x=Integer.parseInt(gg[0]);
y=Integer.parseInt(gg[1]);

try
{
bbb b=new bbb();
z=b.doSomething(x,y);
System.out.println(z);
}catch(ArrayIndexOutOfBoundsException aioobe)
{
System.out.println(aioobe);
}
}
}










