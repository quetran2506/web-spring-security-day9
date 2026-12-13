package vn.edu.hcmute.day9.example3.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=150) private String name;
    @Column(length=2000) private String description;
    @Column(nullable=false,precision=18,scale=2) private BigDecimal price;
    @Column(length=700) private String imageUrl;
    @Column(length=300) private String imagePublicId;
    @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) private User user;
    public Product() { }
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public String getImagePublicId(){return imagePublicId;} public void setImagePublicId(String v){imagePublicId=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public User getUser(){return user;} public void setUser(User v){user=v;}
}
