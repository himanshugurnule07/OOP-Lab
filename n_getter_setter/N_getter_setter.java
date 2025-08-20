class employee{
    private int id;
    private String name;
    public void displayid(){
        System.out.println("the id is " +id);
    }
    public void displayname(){
        System.out.println("the name is " +name);
    }
    public void setId(int i){
        id=i;
    }
    public void setName(String n){
        name =n;
    }
    
}
public class N_getter_setter{
    public static void main(String[]args){
        employee n = new employee();
        n.setId(123);
        n.setName("NIKHIL");
        n.displayid();
        n.displayname();
    }
}