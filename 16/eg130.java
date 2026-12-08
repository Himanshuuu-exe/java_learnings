import java.io.*;

class eg130psp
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
while(br.ready()) br.read();
System.out.println(g);
System.out.println((int)g);
}catch(IOException io)
{
System.out.println("Unable to read the character");
}

char m;
System.out.print("Enter second character");
try
{
m=(char)br.read();
while(br.ready()) br.read();
System.out.println(m);
System.out.println((int)m);
}catch(IOException io)
{
System.out.println("Unable to read character");
}

String j;
System.out.print("Enter String");
try
{
j=br.readLine();
//while(br.ready()) br.readLine();
System.out.println(j);
//System.out.println((int)j);
}catch(IOException io)
{
System.out.println("Unable to read character");
}


}
}