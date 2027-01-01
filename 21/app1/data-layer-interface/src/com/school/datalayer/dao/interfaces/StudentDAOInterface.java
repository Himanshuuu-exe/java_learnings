package com.school.datalayer.dao.interfaces;
import java.util.*;
import com.school.datalayer.exceptions.*;
import com.school.datalayer.dto.interfaces.*;

public interface StudentDAOInterface
{
public void add(StudentDTOInterface student) throws DLException; 
public void update(StudentDTOInterface student) throws DLException; 
public void removeByRollNumber(int rollNumber) throws DLException; 
public StudentDTOInterface getByRollNumber(int rollNumber) throws DLException; 
public List<StudentDTOInterface> getAll() throws DLException; 
public boolean exists(int rollNumber) throws DLException;
}