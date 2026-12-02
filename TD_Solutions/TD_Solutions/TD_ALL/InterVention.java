package TD_ALL;

public class InterVention {
    public String intervName ;
    public double FeesperHour ;
    public InterVention (String IntevName , double FeesperHour)throws IllegalFeesException {
        this.intervName=intervName;
        if(FeesperHour<0 || FeesperHour>50) 
            throw new IllegalFeesException("Illegal wage per hour: " + FeesperHour + " (must be in [0, 50])");
     else
        this.FeesperHour=FeesperHour ;     
    }
}