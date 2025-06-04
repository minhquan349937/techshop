package com.example.techshop.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Brand.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Brand_ {

	
	/**
	 * @see com.example.techshop.domain.Brand#product
	 **/
	public static volatile SingularAttribute<Brand, Product> product;
	
	/**
	 * @see com.example.techshop.domain.Brand#name
	 **/
	public static volatile SingularAttribute<Brand, String> name;
	
	/**
	 * @see com.example.techshop.domain.Brand#description
	 **/
	public static volatile SingularAttribute<Brand, String> description;
	
	/**
	 * @see com.example.techshop.domain.Brand#id
	 **/
	public static volatile SingularAttribute<Brand, Long> id;
	
	/**
	 * @see com.example.techshop.domain.Brand
	 **/
	public static volatile EntityType<Brand> class_;
	
	/**
	 * @see com.example.techshop.domain.Brand#products
	 **/
	public static volatile SetAttribute<Brand, Product> products;

	public static final String PRODUCT = "product";
	public static final String NAME = "name";
	public static final String DESCRIPTION = "description";
	public static final String ID = "id";
	public static final String PRODUCTS = "products";

}

