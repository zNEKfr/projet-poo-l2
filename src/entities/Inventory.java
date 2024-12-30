package entities;
import java.util.ArrayList;
import main.Recuperable;
import resources.*;
import world.CellType;

public class Inventory{

    private  ArrayList<Recuperable> resource;
    
    
    
    

    public Inventory(){
        resource=new ArrayList<Recuperable>();
        
    }
    

    public  void addInventory(Resource resource){
        boolean find=false;
        for(Recuperable res : this.resource){
            if(res.getName().equals(resource.getName())){
                
                res.setQuantity(res.getQuantity()+resource.getQuantity());
                System.out.println(res.getQuantity());
                find=true;
                break; 
            }
        }
        if(!find){
            this.resource.add(resource.createCopy());
            
        }
       
    }

    public Recuperable[] getInventory(){
       
        Recuperable temp[]=new Recuperable[resource.size()];
        for (int i = 0; i < resource.size(); i++) {
            temp[i] = resource.get(i);
            
        }
        return temp;
    }

   

   class Craft{
    //A completer plus tard
    }
}

    
