package vn.edu.hcmute.day9.example3.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import vn.edu.hcmute.day9.example3.domain.Product;
import vn.edu.hcmute.day9.example3.dto.ProductDTO;

@Mapper(componentModel="spring")
public interface ProductMapper {
    @Mapping(target="ownerName", source="user.fullName")
    ProductDTO toDTO(Product product);
    @Mapping(target="id", ignore=true) @Mapping(target="user", ignore=true)
    @Mapping(target="createdAt", ignore=true) @Mapping(target="imagePublicId", ignore=true)
    void updateEntity(ProductDTO dto, @MappingTarget Product product);
}
