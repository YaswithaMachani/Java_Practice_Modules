import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
class TicketQueue {
    int srno;
    float price;
    String section;
    public TicketQueue(int srno, float price, String section) {
        this.srno = srno;
        this.price = price;
        this.section = section;
    }
}
class Customer {
    String name;
    int age;
    TicketQueue q;

    public Customer(String name, int age, TicketQueue q) {
        this.name = name;
        this.age = age;
        this.q = q;
    }
}
public class Theater {
    public static void main(String[] args) {
        List<TicketQueue> queues = new ArrayList<TicketQueue>();
        queues.add(new TicketQueue(1, 150.0f, "VIP"));
        queues.add(new TicketQueue(2, 100.0f, "Regular"));
        TicketQueue q1 = new TicketQueue(1, 150.0f, "VIP");
        TicketQueue q2 = new TicketQueue(2, 100.0f, "Regular");
        Queue<Customer> customers = new ConcurrentLinkedQueue<Customer>();
        customers.add(new Customer("Alice", 30, q1));
        customers.add(new Customer("Andrea", 25, q2));
        customers.add(new Customer("Aishwarya", 35, q1));
        customers.add(new Customer("Afshan", 18, q2));
        customers.add(new Customer("Eda", 22, q1));
        customers.add(new Customer("Abc", 40, q2));
        int ticketsAvailable = 3;
        for(Customer customer : customers) {
            if (ticketsAvailable == 0){
                System.out.println("No tickets available.");
                break;
            }
            if ((customer.name.startsWith("A") || customer.name.startsWith("a")) && customer.age >= 18) {
                System.out.println("Ticket sold to " + customer.name + " for section " + customer.q.section);
                ticketsAvailable--;
                customers.remove(customer);
            }
        }
        System.out.println("The remaining customers in the queue are:"+ " " + customers.size());
    }
}
