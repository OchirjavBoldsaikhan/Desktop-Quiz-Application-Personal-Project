
package qsa.model;

import java.util.ArrayList;


public class TestHolder {
    private ArrayList<StudentTest> infoFinished;
    private ArrayList<StudentTest> infoUnfinished;
    
    public TestHolder( 
            ArrayList<StudentTest> infoFinished,
            ArrayList<StudentTest> infoUnfinished) {
        this.infoFinished = infoFinished;
        this.infoUnfinished = infoUnfinished;
    }
    
    public ArrayList<StudentTest> getInfoFinished() {
        return infoFinished;
    }
    public ArrayList<StudentTest> getInfoUnfinished() {
        return infoUnfinished;
    }
}
