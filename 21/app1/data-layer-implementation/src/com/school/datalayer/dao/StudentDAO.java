package com.school.datalayer.dao;

import com.school.datalayer.dto.interfaces.*;
import com.school.datalayer.dao.interfaces.*;
import com.school.datalayer.dto.*;
import com.school.datalayer.exceptions.*;

import java.util.*;
import java.io.*;

public class StudentDAO implements StudentDAOInterface
{
public final static String DATA_FILE="student.data";

public void add(StudentDTOInterface student) throws DLException
{
if(student==null) throw new DLException("Student is empty");

int rollNumber=student.getRollNumber();
String name=student.getName();
char gender=student.getGender();

if(rollNumber<=0) throw new DLException("roll number cant be 0 or negative");

if(name==null) throw new DLException("name cant be null");

name=name.trim();

if(name.length()==0) throw new DLException("name cant be empty");

if(name.length()>50) throw new DLException("name cant be larger than 50");

if("MmFf".indexOf(gender)==-1) throw new DLException("Expect M/F ONly");

try
{
File file=new File(DATA_FILE);
RandomAccessFile randomAccessFile;
randomAccessFile=new RandomAccessFile(file, "rw");

while(randomAccessFile.getFilePointer() < randomAccessFile.length())
{
int vRollNumber;
String vName;
char vGender;

vRollNumber=Integer.parseInt(randomAccessFile.readLine());
vName=randomAccessFile.readLine();
vGender = randomAccessFile.readLine().charAt(0);

if(vRollNumber==rollNumber)
{
randomAccessFile.close();
throw new DLException(rollNumber+"exists");
}
}

randomAccessFile.writeBytes(rollNumber+"\n");
randomAccessFile.writeBytes(name+"\n");
randomAccessFile.writeBytes(gender+"\n");
randomAccessFile.close();
System.out.println("Student Adddeddd");

}catch(IOException ioException)
{
throw new DLException(ioException.getMessage());
}



}

public void update(StudentDTOInterface student) throws DLException
{
throw new DLException("NOT YET IMPLEMENTED");
}

public void removeByRollNumber(int rollNumber) throws DLException
{
throw new DLException("NOT YET IMPLEMENTED");
}

public StudentDTOInterface getByRollNumber(int rollNumber) throws DLException
{
throw new DLException("NOT YET IMPLEMENTED");
}

public List<StudentDTOInterface> getAll() throws DLException
{
throw new DLException("NOT YET IMPLEMENTED");
}

public boolean exists(int rollNumber) throws DLException
{
throw new DLException("NOT YET IMPLEMENTED");
}

}
