package entities;
import java.util.ArrayList;
import resources.*;
import world.CellType;

public class Inventory{

    private  ArrayList<Resource> resource;
    
    
    
    

    public Inventory(){
        resource=new ArrayList<Resource>();
        
    }
    

    public  void addInventory(Resource resource){
        boolean find=false;
        for(Resource res : this.resource){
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

    public Resource[] getInventory(){
       
        Resource temp[]=new Resource[resource.size()];
        for (int i = 0; i < resource.size(); i++) {
            temp[i] = resource.get(i);
            
        }
        return temp;
    }

   

   class Craft{
    //A completer plus tard
    }
}

    
