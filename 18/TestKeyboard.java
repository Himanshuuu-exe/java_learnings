import com.io.stdin.*;
import java.io.*;

class TestKeyboard
{
public static void main(String gg[])
{
try
{
String name;
String panNumber;

System.out.println("Enter Your Name");
name=Keyboard.readString();

panNumber=Keyboard.readString("Enter Pan Number :");

System.out.println("name: "+ name);
System.out.println("pan number: "+ panNumber);

int salary;
salary=Keyboard.readInt("Enter slary: ");
System.out.println(salary);

boolean isIndian;
isIndian=Keyboard.readBoolean("Is Indian (true/false)");
System.out.println("Is Indian: "+ isIndian);

}catch(IOException ioException)
{
System.out.println(ioException);
}
}

}