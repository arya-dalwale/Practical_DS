import java.util.*;

class Call {
    int customerID;
    int callTime;

    Call(int customerID, int callTime) {
        this.customerID = customerID;
        this.callTime = callTime;
    }
}

class CallCenter {
    Queue callQueue = new LinkedList(); 

    void addCall(int customerID, int callTime) {
        Call newCall = new Call(customerID, callTime);
        callQueue.add(newCall);
        System.out.println("Call added - Customer ID: " + customerID + ", Call Time: " + callTime + " mins");
    }

    void answerCall() {
        if (callQueue.isEmpty()) {
            System.out.println("No calls to answer. Queue is empty.");
        } else {
            Call answeredCall = (Call) callQueue.poll(); 
            System.out.println("Answered Call - Customer ID: " + answeredCall.customerID +
                               ", Call Time: " + answeredCall.callTime + " mins");
        }
    }

    void viewQueue() {
        if (callQueue.isEmpty()) {
            System.out.println("No calls in the queue.");
        } else {
            System.out.println("Current Calls in Queue:");
            Iterator it = callQueue.iterator();
            while (it.hasNext()) {
                Call c = (Call) it.next();
                System.out.println("Customer ID: " + c.customerID + ", Call Time: " + c.callTime + " mins");
            }
        }
    }

    void isQueueEmpty() {
        if (callQueue.isEmpty())
            System.out.println("Queue is empty.");
        else
            System.out.println("Queue is not empty.");
    }
}

public class CallCenterQueue {
    public static void main(String args[]) {
        CallCenter center = new CallCenter();

        center.addCall(101, 5);
        center.addCall(102, 3);
        center.addCall(103, 4);

        center.viewQueue();

        center.answerCall();

        center.viewQueue();

        center.isQueueEmpty();

        center.answerCall();
        center.answerCall();

        center.isQueueEmpty();
    }
}
