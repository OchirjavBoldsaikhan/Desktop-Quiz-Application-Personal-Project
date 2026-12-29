
package qsa.model;

public class Test {
    private Integer id;
    private String name;
    private String passcode;
    private Integer teacherid;
    
    //teachername
    private String teachername;
    
    public Test(Integer id, String name, String passcode, Integer teacherid) {
        this.id = id;
        this.name = name;
        this.passcode = passcode;
        this.teacherid = teacherid;
    }
    
    //modifiers
    public void setTeacher(String teacher) {
        teachername = teacher;
    }
    public void setPasscode(String code) {
        passcode = code;
    }
    public void setName(String name) {
        this.name = name;
    }
    //getters
    public String getTeacher() {
        return teachername;
    }
    
    public Integer getid() {
        return id;
    }
    
    public String getName() {
        return name;
    }  
    
    public String getPasscode() {
        return passcode;
    }
    
    public Integer getTeacherid() {
        return teacherid;
    }
}
