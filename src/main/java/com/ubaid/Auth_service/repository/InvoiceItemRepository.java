package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem,Long> {
}
