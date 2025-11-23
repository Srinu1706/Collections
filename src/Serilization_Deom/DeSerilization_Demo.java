package Serilization_Deom;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class emp1 implements Serializable{
    String enmae;
    String company;
    int eid;
    emp1(String enmae,String company,int eid){
        this.enmae=enmae;
        this.company=company;
        this.eid=eid;
    }
}
public class DeSerilization_Demo {
}
