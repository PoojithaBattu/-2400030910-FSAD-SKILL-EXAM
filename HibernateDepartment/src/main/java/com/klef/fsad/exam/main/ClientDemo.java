package com.klef.fsad.exam.main;

import com.klef.fsad.exam.hibernateOperation.Operations;

public class ClientDemo 
{

public static void main(String[] args) 
{

Operations op = new Operations();

op.insertDepartment();

op.deleteDepartment(1);

}

}