public class student {
    public int id;
    public String name;
    private int age;
    

    student(int id,String name,int age){
        this.id=id;
        this.name=name;
        this.age=age;
       
    }

    public int getid(){return id ;}
    public String getname(){return name;}
    public int getage(){return age;}
    


     public String toString(){
        return id+"|"+name+"|"+age;
    }
}
