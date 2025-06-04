package com.example.techshop.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Product.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Book_ {

	
	/**
	 * @see Product#image
	 **/
	public static volatile SingularAttribute<Product, String> image;
	
	/**
	 * @see Product#sold
	 **/
	public static volatile SingularAttribute<Product, Long> sold;
	
	/**
	 * @see Product#quantity
	 **/
	public static volatile SingularAttribute<Product, Long> quantity;
	
	/**
	 * @see Product#author
	 **/
	public static volatile SingularAttribute<Product, String> author;
	
	/**
	 * @see Product#detailDesc
	 **/
	public static volatile SingularAttribute<Product, String> detailDesc;
	
	/**
	 * @see Product#orderDetails
	 **/
	public static volatile ListAttribute<Product, OrderDetail> orderDetails;
	
	/**
	 * @see Product#reviews
	 **/
	public static volatile ListAttribute<Product, Review> reviews;
	
	/**
	 * @see Product#price
	 **/
	public static volatile SingularAttribute<Product, Double> price;
	
	/**
	 * @see Product#name
	 **/
	public static volatile SingularAttribute<Product, String> name;
	
	/**
	 * @see Product#publisher
	 **/
	public static volatile SingularAttribute<Product, String> publisher;
	
	/**
	 * @see Product#shortDesc
	 **/
	public static volatile SingularAttribute<Product, String> shortDesc;
	
	/**
	 * @see Product#cartDetails
	 **/
	public static volatile ListAttribute<Product, CartDetail> cartDetails;
	
	/**
	 * @see Product#id
	 **/
	public static volatile SingularAttribute<Product, Long> id;
	
	/**
	 * @see Product#categories
	 **/
	public static volatile SetAttribute<Product, Category> categories;
	
	/**
	 * @see Product
	 **/
	public static volatile EntityType<Product> class_;

	public static final String IMAGE = "image";
	public static final String SOLD = "sold";
	public static final String QUANTITY = "quantity";
	public static final String AUTHOR = "author";
	public static final String DETAIL_DESC = "detailDesc";
	public static final String ORDER_DETAILS = "orderDetails";
	public static final String REVIEWS = "reviews";
	public static final String PRICE = "price";
	public static final String NAME = "name";
	public static final String PUBLISHER = "publisher";
	public static final String SHORT_DESC = "shortDesc";
	public static final String CART_DETAILS = "cartDetails";
	public static final String ID = "id";
	public static final String CATEGORIES = "categories";

}

