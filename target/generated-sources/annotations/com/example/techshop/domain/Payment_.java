package com.example.techshop.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Payment.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Payment_ {

	
	/**
	 * @see com.example.techshop.domain.Payment#id
	 **/
	public static volatile SingularAttribute<Payment, Long> id;
	
	/**
	 * @see com.example.techshop.domain.Payment
	 **/
	public static volatile EntityType<Payment> class_;

	public static final String ID = "id";

}

