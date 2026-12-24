package org.example.ecommerce.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.ecommerce.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity@Getter@Setter
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    private LocalDateTime created_at;
    @Column(name = "total_amt")
    private BigDecimal total_amt ;
//// yha pr order list bannai horder items ki
    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Order_Item> order_itemList=new ArrayList<>();


    //helper methods
    public void addItem (Order_Item item){
        order_itemList.add(item);//list me add krna h
        item.setOrder(this );
    }

    public void deleteItem(Order_Item item){
        order_itemList.remove(item);
        item.setOrder(this );
    }
}
