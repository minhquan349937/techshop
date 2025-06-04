package com.example.techshop.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Product.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Product_ {

	
	/**
	 * @see com.example.techshop.domain.Product#image
	 **/
	public static volatile SingularAttribute<Product, String> image;
	
	/**
	 * @see com.example.techshop.domain.Product#sold
	 **/
	public static volatile SingularAttribute<Product, Long> sold;
	
	/**
	 * @see com.example.techshop.domain.Product#quantity
	 **/
	public static volatile SingularAttribute<Product, Long> quantity;
	
	/**
	 * @see com.example.techshop.domain.Product#brands
	 **/
	public static volatile SetAttribute<Product, Brand> brands;
	
	/**
	 * @see com.example.techshop.domain.Product#detailDesc
	 **/
	public static volatile SingularAttribute<Product, String> detailDesc;
	
	/**
	 * @see com.example.techshop.domain.Product#orderDetails
	 **/
	public static volatile ListAttribute<Product, OrderDetail> orderDetails;
	
	/**
	 * @see com.example.techshop.domain.Product#reviews
	 **/
	public static volatile ListAttribute<Product, Review> reviews;
	
	/**
	 * @see com.example.techshop.domain.Product#price
	 **/
	public static volatile SingularAttribute<Product, Double> price;
	
	/**
	 * @see com.example.techshop.domain.Product#name
	 **/
	public static volatile SingularAttribute<Product, String> name;
	
	/**
	 * @see com.example.techshop.domain.Product#shortDesc
	 **/
	public static volatile SingularAttribute<Product, String> shortDesc;
	
	/**
	 * @see com.example.techshop.domain.Product#cartDetails
	 **/
	public static volatile ListAttribute<Product, CartDetail> cartDetails;
	
	/**
	 * @see com.example.techshop.domain.Product#id
	 **/
	public static volatile SingularAttribute<Product, Long> id;
	
	/**
	 * @see com.example.techshop.domain.Product#categories
	 **/
	public static volatile SetAttribute<Product, Category> categories;
	
	/**
	 * @see com.example.techshop.domain.Product
	 **/
	public static volatile EntityType<Product> class_;

	public static final String IMAGE = "image";
	public static final String SOLD = "sold";
	public static final String QUANTITY = "quantity";
	public static final String BRANDS = "brands";
	public static final String DETAIL_DESC = "detailDesc";
	public static final String ORDER_DETAILS = "orderDetails";
	public static final String REVIEWS = "reviews";
	public static final String PRICE = "price";
	public static final String NAME = "name";
	public static final String SHORT_DESC = "shortDesc";
	public static final String CART_DETAILS = "cartDetails";
	public static final String ID = "id";
	public static final String CATEGORIES = "categories";

}

