package com.productapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.productapp.model.entities.Product;

public interface IProductRepository extends JpaRepository<Product, Integer>{

//	SELECT p.*
//	FROM productappapi.product p
//	INNER JOIN productappapi.product_category pc ON p.product_id = pc.product_id
//	INNER JOIN productappapi.category c ON pc.category_id = c.category_id
//	WHERE c.category_name = 'Electronic';
	@Query(value = "select p from Product p join p.categories c where c.categoryName=?1")
	List<Product> findByCategory(String category);

	@Query(value = "select prod from Product prod join prod.brand br join prod.paymentModes pay where br.brandName=?1 and pay=?2")
	List<Product> findByBrandAndPayType(String brand, String payment);

	@Query(value = "select prod from Product prod join prod.features fea where fea.color=?1")
	List<Product> findByColor(String color);

	@Query(value="select prod from Product prod join prod.categories cat join prod.deliveryTypes del where cat.categoryName=?1 and del=?2")
	List<Product> findByCategoryAndDelivery(String category, String delivery);

	@Query("select produ  from Product produ where produ.productName like %?1%")
	List<Product> findByProductNameContains(String name);

	@Query(value="select prod from Product prod join prod.offers off where prod.productName=?1 and off.offerName=?2")
	List<Product> findByProductOffers(String name, String offers);
}
