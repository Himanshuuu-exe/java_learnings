import java.io.*;

class eg128psp
{
public static void main(String gg[])
{
InputStreamReader isr;
isr=new InputStreamReader(System.in);

BufferedReader br;
br=new BufferedReader(isr);

char g;
System.out.print("Enter A Character");
try
{
g=(char)br.read();
System.out.println(g);
System.out.println((int)g);
}catch(IOException io)
{
System.out.println("Unable to read the character");
}
}
}