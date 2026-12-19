package Queue;

public class NetworkPacketQueue {
    private packet[] queue;
    private int front;
    private int count;
    private int capacity;
    private int packetnumber;
    public NetworkPacketQueue() {
        queue = new packet[4];
        front = 0;
        count = 0;
        capacity = 4;
        packetnumber=101;
    }
    public boolean isvalidip(String ip){
        String[] parts=ip.split("/.", -1);
        if(parts.length!=4){
            return false;
        }
        for(int i=0;i<4;i++){
            if(parts[i].isEmpty()){
                return false;
            }
            for(int j=0;j<parts[i].length();j++){
                if(!Character.isDigit(parts[i].charAt(j))){
                    return false;
                }
            }
            try{
                int number=Integer.parseInt(parts[i]);
                if(number<0 || number>255){
                    return false;
                }
            } catch (NumberFormatException e){
                return false;
            }
        }

        return true;
    }

    public void enqueue(packet packet) {
        if(isvalidip(packet.sourceip)|| !isvalidip(packet.destinaionip)){
            System.out.println("invalid ip address ");
            return;
        }
        if(!packet.protocol.equalsIgnoreCase("tcp")&&
                !packet.protocol.equalsIgnoreCase("udp")
                &&!packet.protocol.equalsIgnoreCase("icmp")){
            System.out.println("invalid protocol");
            return;
        }
        if (isFull()) {
            expandcapacity();
        }
        packet.packetid="P" +packetnumber++;
        int rear = (front + count) % capacity;
        queue[rear] = packet;
        count++;
        System.out.println(packet.packetid + "success");
    }

    public packet dequeue() {
        if (isempty()) {
            System.out.println("queue is empty");
            return null;
        }
        packet removed = queue[front];
        queue[front] = null;
        front = (front + 1) % capacity;
        count--;
        System.out.println(removed.packetid+ "removed");
        return removed;
    }


  public int size(){
       return count;
  }
  public boolean isempty(){
       return count==0;
  }
  public boolean isFull(){
       return count==capacity;
  }
  public int getfront(){
        return front;
  }
  public int getrear(){
        if(isempty()){
            return -1;
        }
        return (front+count-1)%capacity;
  }
  public void expandcapacity(){
       packet[]newQueue=new packet[capacity*2];
       for (int i=0;i<count;i++){
           newQueue[i]=queue[(front+i)%capacity];
       }
       queue=newQueue;
       capacity=capacity*2;
       front=0;
      System.out.println("capacity expanded to " + capacity);
  }
  public void displyall(){
       if(isempty()){
           System.out.println("queue is empty !");
           return;
       }
       for (int i=0;i<count;i++){
           int index=(front+i)%capacity;
           queue[index].display();
       }
      System.out.println("________");
  }


}
