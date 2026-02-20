package com.hospital;
import  java.io.*;
public class Hospital {

	public static void main(String[] args)throws  IOException {
		
		FileInputStream  fis1=
new FileInputStream("C:\\Users\\2404859\\eclipse-workspace\\guideware\\proj1\\src\\com\\hospital\\patient.properties");
		FileInputStream  fis2=
	new FileInputStream("C:\\Users\\2404859\\eclipse-workspace\\guideware\\proj1\\src\\com\\hospital\\doctors.properties");
		FileInputStream  fis3=
		new FileInputStream("C:\\Users\\2404859\\eclipse-workspace\\guideware\\proj1\\src\\com\\hospital\\appointment.properties");
SequenceInputStream  sq1=new SequenceInputStream(fis1,fis2);
SequenceInputStream  sq2=new SequenceInputStream(sq1,fis3);
int ch;
while((ch=sq2.read())!=-1)
{
System.out.print((char)ch);
}
sq2.close();
		
					
		
		

	}

}
