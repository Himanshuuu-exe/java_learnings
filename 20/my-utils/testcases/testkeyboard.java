import com.io.stdin.*;
import java.io.*;

class TestKeyboard
{
public static void main(String gg[])
{
try
{
String name;
String panNo;
System.out.println("Enter name");
name=Keybaord.readString();
panNo=keyboard.printString("Enter Pan Number");
System.out.println("Name is: "+ panNo);
System.out.println("Pan Number is: "+ panNo);
}catch(IOException ioException)
{
System.out.println(ioException);
}
}
}