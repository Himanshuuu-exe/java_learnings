class TooManyFamilyMembersException extends RuntimeException
{
TooManyFamilyMembersException(String message)
{
super(message);
}
}
class eg115psp
{
public static void main(String gg[])
{
int familyMembers=Integer.parseInt(gg[0]);
try
{
if(familyMembers>400) throw new TooManyFamilyMembersException("A family cannot have : "+familyMembe
rs+" family members");
System.out.println("Good");
}catch(TooManyFamilyMembersException tmfme)
{
System.out.println(tmfme);
}
}
}