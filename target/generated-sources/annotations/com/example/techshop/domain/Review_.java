package com.example.techshop.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDateTime;

@StaticMetamodel(Review.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Review_ {

	
	/**
	 * @see com.example.techshop.domain.Review#product
	 **/
	public static volatile SingularAttribute<Review, Product> product;
	
	/**
	 * @see com.example.techshop.domain.Review#rating
	 **/
	public static volatile SingularAttribute<Review, Long> rating;
	
	/**
	 * @see com.example.techshop.domain.Review#comment
	 **/
	public static volatile SingularAttribute<Review, String> comment;
	
	/**
	 * @see com.example.techshop.domain.Review#id
	 **/
	public static volatile SingularAttribute<Review, Long> id;
	
	/**
	 * @see com.example.techshop.domain.Review
	 **/
	public static volatile EntityType<Review> class_;
	
	/**
	 * @see com.example.techshop.domain.Review#user
	 **/
	public static volatile SingularAttribute<Review, User> user;
	
	/**
	 * @see com.example.techshop.domain.Review#createDate
	 **/
	public static volatile SingularAttribute<Review, LocalDateTime> createDate;

	public static final String PRODUCT = "product";
	public static final String RATING = "rating";
	public static final String COMMENT = "comment";
	public static final String ID = "id";
	public static final String USER = "user";
	public static final String CREATE_DATE = "createDate";

}

