/* . Singly Linked List: Inventory Management System
Problem Statement: Design an inventory management system using a singly linked list where each node stores information about an item such as Item Name, Item ID, Quantity, and Price. Implement the following functionalities:
Add an item at the beginning, end, or at a specific position.
Remove an item based on Item ID.
Update the quantity of an item by Item ID.
Search for an item based on Item ID or Item Name.
Calculate and display the total value of inventory (Sum of Price * Quantity for each item).
Sort the inventory based on Item Name or Price in ascending or descending order.
*/
class Item {
    String name;
    int id;
    int qty;
    double price;
    Item next;

    Item(String name, int id, int qty, double price){
        this.name = name;
        this.id = id;
        this.qty = qty;
        this.price = price;
        this.next = null;
    }
}
class Inventory {
    Item head;
    void addEnd(String name, int id, int qty, double price){
        Item n = new Item(name,id,qty,price);
        if(head == null){
            head = n;
            return;
        }
        Item temp = head;
        while(temp.next != null) temp = temp.next;
        temp.next = n;
    }
    void remove(int id){
        if(head==null) return;

        if(head.id==id){
            head = head.next;
            return;
        }
        Item temp = head;
        Item prev = null;

        while(temp != null && temp.id!=id){
            prev = temp;
            temp = temp.next;
        }
        if(temp==null) return;
        prev.next = temp.next;
    }
    void updateQty(int id, int newQty){
        Item temp=head;
        while(temp!=null){
            if(temp.id==id){
                temp.qty = newQty;
                return;
            }
            temp=temp.next;
        }
    }
    void search(String name){
        Item temp=head;
        while(temp!=null){
            if(temp.name.equalsIgnoreCase(name)){
                System.out.println("Found: "+temp.name+" | Qty:"+temp.qty);
                return;
            }
            temp=temp.next;
        }
        System.out.println("Not found");
    }
    void search(int id){
        Item temp=head;
        while(temp!=null){
            if(temp.id==id){
                System.out.println("Found: "+temp.name+" | Qty:"+temp.qty);
                return;
            }
            temp=temp.next;
        }
        System.out.println("Not found");
    }
    void totalValue(){
        double sum=0;
        Item temp=head;
        while(temp!=null){
            sum += temp.price * temp.qty;
            temp=temp.next;
        }
        System.out.println("Total Inventory Value = "+sum);
    }
    void sortByName(){
        for(Item i=head; i!=null; i=i.next){
            for(Item j=i.next; j!=null; j=j.next){
                if(i.name.compareToIgnoreCase(j.name)>0){
                    String tname=i.name; i.name=j.name; j.name=tname;
                    int tid=i.id; i.id=j.id; j.id=tid;
                    int tq=i.qty; i.qty=j.qty; j.qty=tq;
                    double tp=i.price; i.price=j.price; j.price=tp;
                }
            }
        }
    }
    void display(){
        Item t=head;
        while(t!=null){
            System.out.println(t.id+" "+t.name+" "+t.qty+" "+t.price);
            t=t.next;
        }
    }
}
public class InventoryManagement{
    public static void main(String[] args){
        Inventory inv = new Inventory();

        inv.addEnd("Pen",101,50,10);
        inv.addEnd("Notebook",102,30,50);
        inv.addEnd("Sharpener",103,20,5);

        System.out.println("Before sort:");
        inv.display();

        inv.sortByName();
        System.out.println("After sort:");
        inv.display();

        inv.updateQty(101, 60);
        inv.search("Pen");

        inv.remove(102);
        System.out.println("After remove:");
        inv.display();

        inv.totalValue();
    }
}
