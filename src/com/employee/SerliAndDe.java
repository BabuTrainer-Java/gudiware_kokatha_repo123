package com.employee;
import java.io.*;
public class SerliAndDe {

public static void main(String[] args)throws IOException, ClassNotFoundException {
// Serilization
FileOutputStream  fos=
new FileOutputStream("C:\\Users\\2404859\\eclipse-workspace\\guideware\\proj1\\src\\com\\employee\\emp.ser");	
ObjectOutputStream obs=new ObjectOutputStream(fos);
obs.writeObject(new Emp(101,"kamal",18000));

//DeSerilization
FileInputStream  fis=
new FileInputStream("C:\\Users\\2404859\\eclipse-workspace\\guideware\\proj1\\src\\com\\employee\\emp.ser");
ObjectInputStream ois=new ObjectInputStream(fis);
Emp e=(Emp)ois.readObject();
System.out.println(e.eid+":::"+e.ename+":::"+e.esal);






		

	}

}
