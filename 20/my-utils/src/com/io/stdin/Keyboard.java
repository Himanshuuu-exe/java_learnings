package com.io.stdin;
import java.io.*;

public class Keyboard
{
private static InputStreamReader inputStreamReader;

private static BufferedReader bufferedReader;

private Keyboard()
{
}

static
{
inputStreamReader=new InputStreamReader(System.in);
bufferedReader=new BufferedReader(inputStreamReader);
}

public static String readString() throws IOException
{
String str;
str=bufferedReader.readLine();
return str;
}

public static String readString(String message) throws IOException
{
System.out.println(message);
return readString();
}

}