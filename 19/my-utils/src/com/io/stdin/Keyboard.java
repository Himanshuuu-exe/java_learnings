package com.io.stdin;

import java.io.*;

public class Keyboard
{

private Keyboard()
{
}

private static InputStreamReader inputStreamReader;
private static BufferedReader bufferedReader;

static
{
inputStreamReader=new InputStreamReader(System.in);

bufferedReader= new BufferedReader(inputStreamReader);
}

public static String readString() throws IOException
{
String str=bufferedReader.readLine();
return str;
}

public static String readString(String message) throws IOException
{
System.out.println(message);
return readString();
}

public static long readLong() throws IOException
{
try
{
return Long.parseLong(readString());
}catch(NumberFormatException numberFormatxception)
{
throw new IOException("Invalid Input, not a Long value");
}
}

public static Long readLong(String message) throws IOException
{
System.out.println(message);
return readLong();
}

public static int readInt() throws IOException
{
try
{
return Integer.parseInt(readString());
}catch(NumberFormatException numberFormatException)
{
throw new IOException("Invalid Input, not a int type value");
}
}

public static int readInt(String message) throws IOException
{
System.out.println(message);
return readInt();
}

public static short readShort() throws IOException
{
try
{
return Short.parseShort(readString());
}catch(NumberFormatException numberFormatException)
{
throw new IOException("Invalid Input, not a short type value");
}
}

public static short readShort(String message) throws IOException
{
System.out.println(message);
return readShort();
}

public static byte readByte() throws IOException
{
try
{
return Byte.parseByte(readString());
}catch(NumberFormatException numberFormatException)
{
throw new IOException("Invalid Input, not a byte type value");
}
}

public static byte readByte(String message) throws IOException
{
System.out.println(message);
return readByte();
}

public static double readDouble() throws IOException
{
try
{
return Double.parseDouble(readString());
}catch(NumberFormatException numberFormatException)
{
throw new IOException("Invalid Input, not a double type value");
}
}

public static double readDouble(String message) throws IOException
{
System.out.println(message);
return readDouble();
}

public static float readFloat() throws IOException
{
try
{
return Float.parseFloat(readString());
}catch(NumberFormatException numberFormatException)
{
throw new IOException("Invalid Input, not a float type value");
}
}

public static float readFloat(String message) throws IOException
{
System.out.println(message);
return readFloat();
}

public static char readChar() throws IOException
{

String str=readString();
if(str.length()==0) throw new IOException("NO character feeded");
return str.charAt(0);

}

public static char readChar(String message) throws IOException
{
System.out.println(message);
return readChar();
}

public static boolean readBoolean() throws IOException
{

String s=readString();
String k=s.toUpperCase();

if(k.equals("TRUE")) return true;
else if(k.equals("FALSE")) return false;

throw new IOException("Not a boolean");
}

public static boolean readBoolean(String message) throws IOException
{
System.out.println(message);
return readBoolean();
}

public static void wait(String message) throws IOException
{
System.out.println(message+", press enter to continue....");
String str=readString();

}

}