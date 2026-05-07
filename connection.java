public class Connection {
   private Station from;
   private Station to;
   private double time;



  public Connection(Station from, Station to, double time) {
   this.from = from ;
   this.to = to;
   this.time = time;

}

public Station getFrom() {
   return from;
}

public Station getTo() {
   return to;
}

public double getTime() {
   return time;
}
}