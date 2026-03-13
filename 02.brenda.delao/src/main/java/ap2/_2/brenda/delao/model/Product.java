package ap2._2.brenda.delao.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table(name = "product")
public class Product {

    @Id
    @Column(value = "id")
    private Long id;

    @Column(value = "name")
    private String name;

    @Column(value = "brand")
    private String brand;

    @Column(value = "amount")
    private Integer amount;

    @Column(value = "color")
    private String color;

    @Column(value = "category")
    private String category;

    @Column(value = "price")
    private Integer price;

    @Column(value = "state")
    private String state;

}
