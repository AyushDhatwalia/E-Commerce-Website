//package org.example.ecommerce1.Repository;
//
//import org.example.ecommerce1.model.Product;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.jpa.repository.cdi.JpaRepositoryExtension;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.hibernate.boot.model.NamedEntityGraphDefinition.Source.JPA;
//
//@Repository
//public interface HomeRepo extends JpaRepository<Product, Integer> {
//
//    @Query("SELECT p from Product p WHERE " +
//            "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
//            "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
//            "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
//            "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
//    List<Product> searchProducts(String keyword);
//}
