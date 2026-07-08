package com.eazybyteexample.cards.Entity;

import jakarta.persistence.EntityListeners;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@EntityListeners(AuditingEntityListener.class)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseEntity {
    @CreatedDate
private LocalDateTime createdDate;
    @CreatedBy
private String createdBy;
    @LastModifiedDate
private LocalDateTime LastModifiedDate;
    @LastModifiedBy
private String modifiedBy;
}
