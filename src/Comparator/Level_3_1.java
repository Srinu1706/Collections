package Comparator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// 7️⃣ Sort a list of Orders using multiple attributes
//Order(id, customerName, amount, date)
//Sort by:
//date (newest first)
//amount (highest first)
//customerName (alphabetical)
class Order{
     int id;
     String customerName;
     double amount;
     LocalDate date;

    public Order(int id, String customerName, double amount, LocalDate date) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public String toString() {
        return "order{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                '}';
    }
}
public class Level_3_1 {
    public static void main(String[] args) {
        List<Order> list = new ArrayList<>();
        list.add(new Order(1, "Srinivas", 5000, LocalDate.of(2024, 10, 10)));
        list.add(new Order(2, "Abhi", 7000, LocalDate.of(2024, 12, 5)));
        list.add(new Order(3, "Kiran", 7000, LocalDate.of(2024, 12, 5)));
        list.add(new Order(4, "Manoj", 3000, LocalDate.of(2023, 5, 14)));
        System.out.println("sort By -> Amount Highest");
        list.sort((a1,a2)->Double.compare(a2.amount,a1.amount));
        for (Order orders:list){
            System.out.println(orders);
        }
        System.out.println(" sort By ->Names");
        list.sort((n1,n2)->n1.customerName.compareTo(n2.customerName));
        for (Order orders:list){
            System.out.println(orders);
        }
        System.out.println(" sort By ------------------------------------------->Date");
        list.sort((d1,d2)->d2.date.compareTo(d1.date));
        for (Order orders:list){
            System.out.println(orders);
        }
    }
}
