package com.example.techshop.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDateTime;

@StaticMetamodel(Order.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Order_ {

	
	/**
	 * @see com.example.techshop.domain.Order#updateDate
	 **/
	public static volatile SingularAttribute<Order, LocalDateTime> updateDate;
	
	/**
	 * @see com.example.techshop.domain.Order#totalPrice
	 **/
	public static volatile SingularAttribute<Order, Double> totalPrice;
	
	/**
	 * @see com.example.techshop.domain.Order#receiverName
	 **/
	public static volatile SingularAttribute<Order, String> receiverName;
	
	/**
	 * @see com.example.techshop.domain.Order#receiverAddress
	 **/
	public static volatile SingularAttribute<Order, String> receiverAddress;
	
	/**
	 * @see com.example.techshop.domain.Order#orderDetails
	 **/
	public static volatile ListAttribute<Order, OrderDetail> orderDetails;
	
	/**
	 * @see com.example.techshop.domain.Order#receiverPhone
	 **/
	public static volatile SingularAttribute<Order, String> receiverPhone;
	
	/**
	 * @see com.example.techshop.domain.Order#paymentMethod
	 **/
	public static volatile SingularAttribute<Order, String> paymentMethod;
	
	/**
	 * @see com.example.techshop.domain.Order#return_url
	 **/
	public static volatile SingularAttribute<Order, String> return_url;
	
	/**
	 * @see com.example.techshop.domain.Order#id
	 **/
	public static volatile SingularAttribute<Order, Long> id;
	
	/**
	 * @see com.example.techshop.domain.Order
	 **/
	public static volatile EntityType<Order> class_;
	
	/**
	 * @see com.example.techshop.domain.Order#user
	 **/
	public static volatile SingularAttribute<Order, User> user;
	
	/**
	 * @see com.example.techshop.domain.Order#cancel_url
	 **/
	public static volatile SingularAttribute<Order, String> cancel_url;
	
	/**
	 * @see com.example.techshop.domain.Order#orderDate
	 **/
	public static volatile SingularAttribute<Order, LocalDateTime> orderDate;
	
	/**
	 * @see com.example.techshop.domain.Order#paymentStatus
	 **/
	public static volatile SingularAttribute<Order, String> paymentStatus;
	
	/**
	 * @see com.example.techshop.domain.Order#status
	 **/
	public static volatile SingularAttribute<Order, String> status;

	public static final String UPDATE_DATE = "updateDate";
	public static final String TOTAL_PRICE = "totalPrice";
	public static final String RECEIVER_NAME = "receiverName";
	public static final String RECEIVER_ADDRESS = "receiverAddress";
	public static final String ORDER_DETAILS = "orderDetails";
	public static final String RECEIVER_PHONE = "receiverPhone";
	public static final String PAYMENT_METHOD = "paymentMethod";
	public static final String RETURN_URL = "return_url";
	public static final String ID = "id";
	public static final String USER = "user";
	public static final String CANCEL_URL = "cancel_url";
	public static final String ORDER_DATE = "orderDate";
	public static final String PAYMENT_STATUS = "paymentStatus";
	public static final String STATUS = "status";

}

