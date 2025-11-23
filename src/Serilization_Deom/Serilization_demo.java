package Serilization_Deom;

import java.io.*;

class emp implements Serializable{
    String enmae;
    String company;
    int eid;
    emp(String enmae,String company,int eid){
    this.enmae=enmae;
    this.company=company;
    this.eid=eid;
    }
}
public class Serilization_demo {
    public static void main(String[] args) {
       emp e1= new emp("Srinivas","Ey",001);
//        try {
           //To handle any file we are using file output Stream
//          FileOutputStream fileOutputStream=new FileOutputStream("F:\\intelliji workspace\\Expetion Handling Files\\Srinu.txt");
//           ObjectOutputStream  outputStream= new ObjectOutputStream(fileOutputStream);
//           outputStream.writeObject(e1); // write obj will convert into byte stream
//           fileOutputStream.close();
//            outputStream.close();
//            System.out.println("olaaaa");

        try {
            FileInputStream FileInputStream= new FileInputStream("F:\\intelliji workspace\\Expetion Handling Files\\Srinu.txt");
            ObjectInputStream objectInputStream= new ObjectInputStream(FileInputStream);
            emp e2 =(emp) objectInputStream.readObject();
            FileInputStream.close();
            objectInputStream.close();
            System.out.println("Name: " + e2.enmae);
            System.out.println("Company: " + e2.company);
            System.out.println("ID: " + e2.eid);

//            System.out.println(e2.enmae+e2.eid+e2.eid);
        }
        catch (Exception e){
            e.printStackTrace();
        }

     }
}

