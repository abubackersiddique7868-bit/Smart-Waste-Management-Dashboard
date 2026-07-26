import java.util.*;
import java.io.*;

class WasteBin{

int id;
String location;
int fillLevel;

WasteBin(int id,String location,int fillLevel)
  {
    this.id=id;
    this.location=location;
    this.fillLevel=fillLevel;
  }
  void checkStatus(){
    if(fillLevel>=80){
      System.out.println(location+" : Full Bin - Collection Required");
    }
    else if(fillLevel<30){
      System.out.println(location+" : Empty Bin");
    }
    else{
      System.out.println(location+" : Medium Level");
    }
  }
}

public class WasteManagement{
  public static void main(String args[]){
    
    WasteBin b1 = new WasteBin(1,"School",85);
    
    WasteBin b2 =new WasteBin(2,"Hospital",95);

    WasteBin b3 =new WasteBin(3,"Drugs",80);
    
    b1.checkStatus();
    
    b2.checkStatus();

    b3.checkStatus();
  }
}
