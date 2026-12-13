package vn.edu.hcmute.day9.example3.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import vn.edu.hcmute.day9.example3.domain.User;
import vn.edu.hcmute.day9.example3.dto.UserDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target="roleName", source="role.name")
    @Mapping(target="productCount", ignore=true)
    UserDTO toDTO(User user);
    @Mapping(target="id", ignore=true) @Mapping(target="role", ignore=true)
    @Mapping(target="password", ignore=true) @Mapping(target="createdAt", ignore=true)
    @Mapping(target="products", ignore=true)
    void updateEntity(UserDTO dto, @MappingTarget User user);
}
