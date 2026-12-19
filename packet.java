package Queue;

public class packet {
    String packetid;
    String sourceip;
    String destinaionip;
    String protocol;

    public packet(String packetid,String sourceip,String destinaionip,String protocol){
        this.packetid=packetid;
        this.sourceip=sourceip;
        this.destinaionip=destinaionip;
        this.protocol=protocol;
    }
    public void display(){
        System.out.println("packet id " + packetid);
        System.out.println("sourceip: " + sourceip);
        System.out.println("destinationip: " + destinaionip);
        System.out.println("protocol: " + protocol);
    }

}
