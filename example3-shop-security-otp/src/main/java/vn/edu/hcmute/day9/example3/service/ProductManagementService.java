package vn.edu.hcmute.day9.example3.service;

import org.springframework.data.domain.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.hcmute.day9.example3.domain.Product;
import vn.edu.hcmute.day9.example3.domain.User;
import vn.edu.hcmute.day9.example3.dto.ProductDTO;
import vn.edu.hcmute.day9.example3.mapper.ProductMapper;
import vn.edu.hcmute.day9.example3.repository.ProductRepository;
import vn.edu.hcmute.day9.example3.repository.UserRepository;
import java.util.List;

@Service
public class ProductManagementService {
    private final ProductRepository products; private final UserRepository users; private final ProductMapper mapper; private final ImageStorageService images;
    public ProductManagementService(ProductRepository products,UserRepository users,ProductMapper mapper,ImageStorageService images){this.products=products;this.users=users;this.mapper=mapper;this.images=images;}
    public Page<ProductDTO> search(String q,int page,int size,User current,boolean admin){
        return products.search(q==null?"":q.trim(),admin,current.getId(),PageRequest.of(Math.max(page,0),Math.min(Math.max(size,1),50),Sort.by(Sort.Direction.DESC,"id"))).map(mapper::toDTO);
    }
    @Transactional(readOnly=true) public Page<ProductDTO> searchPublic(String q,int page,int size){
        return products.search(q==null?"":q.trim(),true,null,PageRequest.of(Math.max(page,0),Math.min(Math.max(size,1),50),Sort.by(Sort.Direction.DESC,"id"))).map(mapper::toDTO);
    }
    @Transactional(readOnly=true) public List<ProductDTO> newest(int size){
        return products.findAll(PageRequest.of(0,Math.min(Math.max(size,1),20),Sort.by(Sort.Direction.DESC,"id"))).map(mapper::toDTO).getContent();
    }
    @Transactional(readOnly=true) public ProductDTO publicDetails(Long id){
        return mapper.toDTO(products.findDetailedById(id).orElseThrow(()->new IllegalArgumentException("Không tìm thấy sản phẩm.")));
    }
    public ProductDTO get(Long id,User current,boolean admin){Product p=owned(id,current,admin);return mapper.toDTO(p);}
    @Transactional public void save(ProductDTO dto,MultipartFile file,User current,boolean admin){
        Product p;
        if(dto.getId()==null){p=new Product();p.setUser(current);}
        else p=owned(dto.getId(),current,admin);
        mapper.updateEntity(dto,p);
        if(file!=null&&!file.isEmpty()){
            ImageStorageService.StoredImage fresh=images.store(file);
            if(p.getImagePublicId()!=null) images.delete(new ImageStorageService.StoredImage(p.getImageUrl(),p.getImagePublicId()));
            p.setImageUrl(fresh.url());p.setImagePublicId(fresh.publicId());
        }
        products.save(p);
    }
    @Transactional public void delete(Long id,User current,boolean admin){Product p=owned(id,current,admin);products.delete(p);images.delete(new ImageStorageService.StoredImage(p.getImageUrl(),p.getImagePublicId()));}
    public long countAll(){return products.count();}
    public long countFor(User user){return products.countByUserId(user.getId());}
    private Product owned(Long id,User current,boolean admin){
        Product p=products.findDetailedById(id).orElseThrow(()->new IllegalArgumentException("Không tìm thấy sản phẩm."));
        if(!admin&&!p.getUser().getId().equals(current.getId()))throw new AccessDeniedException("Bạn chỉ được thao tác trên sản phẩm của mình.");
        return p;
    }
}
