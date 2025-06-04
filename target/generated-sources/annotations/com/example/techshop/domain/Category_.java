package com.example.techshop.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Category.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Category_ {

	
	/**
	 * @see com.example.techshop.domain.Category#product
	 **/
	public static volatile SingularAttribute<Category, Product> product;
	
	/**
	 * @see com.example.techshop.domain.Category#name
	 **/
	public static volatile SingularAttribute<Category, String> name;
	
	/**
	 * @see com.example.techshop.domain.Category#description
	 **/
	public static volatile SingularAttribute<Category, String> description;
	
	/**
	 * @see com.example.techshop.domain.Category#id
	 **/
	public static volatile SingularAttribute<Category, Long> id;
	
	/**
	 * @see com.example.techshop.domain.Category
	 **/
	public static volatile EntityType<Category> class_;
	
	/**
	 * @see com.example.techshop.domain.Category#products
	 **/
	public static volatile SetAttribute<Category, Product> products;

	public static final String PRODUCT = "product";
	public static final String NAME = "name";
	public static final String DESCRIPTION = "description";
	public static final String ID = "id";
	public static final String PRODUCTS = "products";

}

