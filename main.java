package Queue;
public class main {
    static void main() {
//        linkedQueue<Integer> linkedQueue = new linkedQueue<>();
//        linkedQueue.enqueue(10);
//        linkedQueue.enqueue(20);
//        linkedQueue.enqueue(30);
//        linkedQueue.enqueue(40);
//        System.out.println("original queue element");
//        linkedQueue.printqueue();
//        linkedQueue.dequeue();
//        System.out.println("elements after dequeue ");
//        linkedQueue.printqueue();
//        linkedQueue.enqueue(99);
//        System.out.println("elements after enqueue ");
//        linkedQueue.printqueue();
//        System.out.println("elements at the head " + linkedQueue.first());
        NetworkPacketQueue q=new NetworkPacketQueue();
        //step1
        System.out.println("step1");
        System.out.println("size: " + q.size());
        System.out.println("empty: " + q.isempty());
        q.dequeue();
        //step2:enqueu
        System.out.println("/nstep 2");
        q.enqueue(new packet("101","192.168.1.10","192.168.1.20","tcp"));
        q.enqueue(new packet("102","192.168.1.11","192.168.1.31","udp"));
        q.enqueue(new packet("103","192.168.10.1","192.168.10.20","tcp"));
        q.enqueue(new packet("104","192.168.10.2","192.168.10.10","tcp"));
        System.out.println("size "+ q.size());
        System.out.println("full " + q.isFull());
        //step3 deque twice
        System.out.println("/nstep 3");
        q.dequeue();
        q.dequeue();
        System.out.println("size " + q.size());
        //step4:enque 105 and 106
        System.out.println("/nstep 4");
        q.enqueue(new packet("105","192.168.1.16","192.168.1.26","icmp"));
        q.enqueue(new packet("106","192.168.1.1","192.168.1.6","icmp"));
        System.out.println("front: " + q.getfront());
        System.out.println("rear: " + q.getrear());
        System.out.println("size: " + q.size());
        //step 5 enqueu 107
        System.out.println("/nstep 5 ");
        q.enqueue(new packet("107","192.168.1.60","192.168.1.70","tcp"));
        //step6 display
        System.out.println("/n step 6");
        q.displyall();
        while(!q.isempty()){q.dequeue();}
        System.out.println(q.size());
        System.out.println(q.isempty());
        q.expandcapacity();
        q.enqueue(new packet("","192.168.1.28","192.168.1.39","http"));
        System.out.println("final capacity");


    }
}