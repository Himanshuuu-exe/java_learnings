// Following is checked exception as it is not
// below RuntimeException
class SomeException extends Exception
{
public SomeException(String message)
{
super(message);
}
}
class aaa // code written by Amit
{
public int doWhatever(int e,int f) throws SomeException
{
if(f==0) throw new SomeException("Cannot process with zero");
return e/f;
}
}
class bbb // code written by Bobby
{
public int doSomething(int p,int q) throws SomeException
{
aaa a=new aaa();
int u=a.doWhatever(p,q)+10;
return u;
}
}
class eg127psp //chetan
{
public static void main(String gg[]) throws SomeException
{
int x,y,z;
try
{
x=Integer.parseInt(gg[0]);
y=Integer.parseInt(gg[1]);
bbb b=new bbb();
z=b.doSomething(x,y);
System.out.println(z);
}catch(ArrayIndexOutOfBoundsException aioobe)
{
System.out.println(aioobe);
}
}
}