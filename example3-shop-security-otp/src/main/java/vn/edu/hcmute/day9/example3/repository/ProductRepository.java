package vn.edu.hcmute.day9.example3.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.edu.hcmute.day9.example3.domain.Product;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select p from Product p join fetch p.user u where (:q = '' or lower(p.name) like lower(concat('%',:q,'%')) or lower(coalesce(p.description,'')) like lower(concat('%',:q,'%'))) and (:admin = true or u.id = :userId)")
    Page<Product> search(@Param("q") String keyword, @Param("admin") boolean admin, @Param("userId") Long userId, Pageable pageable);
    @Query("select p from Product p join fetch p.user where p.id = :id") Optional<Product> findDetailedById(@Param("id") Long id);
    long countByUserId(Long userId);
}
