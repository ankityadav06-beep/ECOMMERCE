package org.example.ecommerce.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Setter
@Getter
public class Order_Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;


    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "products_id")
    private Products products;

    /*the quantity whihc we have defined in in is the no of products avail and yha jo
    hm quantity define kre h that is user ne kitni kahridi h

     */
    private  int qty;
    @Column(name = "prize_at_purchase ",nullable = false,precision = 10,scale = 2)
    private BigDecimal priceAtPurchase;

}
