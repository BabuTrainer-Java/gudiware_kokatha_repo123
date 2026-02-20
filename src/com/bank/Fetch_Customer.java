package com.bank;
import  java.io.*;
class Fetch_Customer {
	
public static void main(String[] args)throws IOException 
{
FileInputStream  fis=
new FileInputStream("C:\\Users\\2404859\\eclipse-workspace\\guideware\\proj1\\src\\com\\bank\\cust.properties");
int ch;
while((ch=fis.read())!=-1)
{
System.out.print((char)ch);	
}
fis.close();
	
	}

}
