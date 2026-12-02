package TD_ALL;
import java.time.LocalDate;
public class Timing {
    LocalDate dt ;
    InterVention Itv ; 
    int fromHour ;
    int toHour ;
    
    public Timing (LocalDate dt , InterVention Itv , int fromHour , int toHour)throws InvalidTimingException {
        this.dt=dt ;
        this.Itv=Itv ;
        if(toHour-fromHour<0 )
            throw new InvalidTimingException(toHour + ">" + fromHour + "!!") ;
        this.fromHour=fromHour ;
        this.toHour=toHour ;
    
    {
        this.toHour=toHour ;
        this.fromHour=fromHour ;

    }
}
    public int getFromHour() {
        return fromHour;
    }
    public double CalcAmount() {
        return getHours()*Itv.FeesperHour ;
    }
}
