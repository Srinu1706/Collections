package Comparator;

//6️⃣ Sort Products by price, if same price then by product name length Product(int id, String name, double price)
// Sort rule: price ascending
import java.util.ArrayList;
import java.util.List;

class Product{
    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
public class Level_2_3 {
    public static void main(String[] args) {
        List<Product> list= new ArrayList<>();
        list.add(new Product(1, "Laptop", 55000));
        list.add(new Product(2, "Mouse", 500));
        list.add(new Product(3, "Keyboard", 500));
        list.add(new Product(4, "Cable", 200));
        list.add(new Product(5, "Charger", 55000));
        list.add(new Product(6, "Pen", 200));

        list.sort((l1,l2)->{
            if(l1.price!=l2.price){
                return Double.compare(l1.price,l2.price);
            }
            else {
                return l1.name.length()-l2.name.length();
            }
        });
        for (Product p:list){
            System.out.println(p);
        }

    }
}
