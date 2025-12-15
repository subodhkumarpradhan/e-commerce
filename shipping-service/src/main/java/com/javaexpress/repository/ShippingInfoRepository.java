package com.javaexpress.repository;

import com.javaexpress.models.ShippingInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShippingInfoRepository extends JpaRepository<ShippingInfo, Long> {
    ShippingInfo findByOrderId(Long orderId);
}
