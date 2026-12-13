package vn.edu.hcmute.day9.example3.service;

import org.springframework.data.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.hcmute.day9.example3.domain.*;
import vn.edu.hcmute.day9.example3.dto.*;
import vn.edu.hcmute.day9.example3.mapper.UserMapper;
import vn.edu.hcmute.day9.example3.repository.*;
import java.util.Locale;

@Service
public class UserManagementService {
    private final UserRepository users; private final RoleRepository roles; private final UserMapper mapper; private final PasswordEncoder encoder;
    public UserManagementService(UserRepository users,RoleRepository roles,UserMapper mapper,PasswordEncoder encoder){this.users=users;this.roles=roles;this.mapper=mapper;this.encoder=encoder;}
    public Page<UserDTO> search(String q,int page,int size){
        return users.search(q==null?"":q.trim(),PageRequest.of(Math.max(page,0),Math.min(Math.max(size,1),50),Sort.by(Sort.Direction.DESC,"id")))
                .map(u->{UserDTO dto=mapper.toDTO(u);dto.setProductCount(users.countProductsByUserId(u.getId()));return dto;});
    }
    public UserFormDTO getForm(Long id){
        User u=users.findById(id).orElseThrow(()->new IllegalArgumentException("Không tìm thấy user."));
        UserFormDTO f=new UserFormDTO();f.setId(u.getId());f.setUsername(u.getUsername());f.setEmail(u.getEmail());f.setFullName(u.getFullName());f.setRoleName(u.getRole().getName());f.setEnabled(u.isEnabled());return f;
    }
    @Transactional public void save(UserFormDTO f){
        User u=f.getId()==null?new User():users.findById(f.getId()).orElseThrow(()->new IllegalArgumentException("Không tìm thấy user."));
        String username=f.getUsername().trim(), email=f.getEmail().trim().toLowerCase(Locale.ROOT);
        users.findByUsernameIgnoreCase(username).filter(other->!other.getId().equals(f.getId())).ifPresent(other->{throw new IllegalArgumentException("Tên đăng nhập đã được sử dụng.");});
        users.findByEmailIgnoreCase(email).filter(other->!other.getId().equals(f.getId())).ifPresent(other->{throw new IllegalArgumentException("Email đã được sử dụng.");});
        u.setUsername(username);u.setEmail(email);u.setFullName(f.getFullName().trim());u.setEnabled(f.isEnabled());
        u.setRole(roles.findByName(f.getRoleName()).orElseThrow(()->new IllegalArgumentException("Role không hợp lệ.")));
        if(f.getId()==null){if(f.getPassword()==null||f.getPassword().length()<8)throw new IllegalArgumentException("Mật khẩu user mới phải có ít nhất 8 ký tự.");u.setPassword(encoder.encode(f.getPassword()));}
        else if(f.getPassword()!=null&&!f.getPassword().isBlank()){if(f.getPassword().length()<8)throw new IllegalArgumentException("Mật khẩu mới phải có ít nhất 8 ký tự.");u.setPassword(encoder.encode(f.getPassword()));}
        users.save(u);
    }
    @Transactional public void delete(Long id){if(!users.existsById(id))throw new IllegalArgumentException("Không tìm thấy user.");users.deleteById(id);}
    public long countUsers(){return users.count();}
}
