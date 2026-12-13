package vn.edu.hcmute.day9.example3.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class ProductDTO {
    private Long id;
    @NotBlank @Size(max=150) private String name;
    @Size(max=2000) private String description;
    @NotNull @DecimalMin("0.01") private BigDecimal price;
    private String imageUrl;
    private String ownerName;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public String getOwnerName(){return ownerName;} public void setOwnerName(String v){ownerName=v;}
}
