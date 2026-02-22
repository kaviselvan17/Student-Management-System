public class course {
    public int courseid;
    public String coursename;
    public String semester;

    course(int courseid,String coursename,String semester){
    this.courseid=courseid;
    this.coursename=coursename;
    this.semester=semester;
}
public int getcourseid(){return courseid;}
public String getcoursename(){return coursename;}
public String getsemester(){return semester;}

public String toString(){
    return courseid+"|"+coursename+"|"+semester;
}
}