package com.javaauction.global.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Getter
@MappedSuperclass
@FilterDef(
        name = "notDeleted",
        defaultCondition = "deleted_at IS NULL",
        autoEnabled = true,
        applyToLoadByKey = true
)
@Filter(name = "notDeleted")
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private Instant createdAt;

    @CreatedBy
    @Column(name = "created_by", updatable = false, nullable = false)
    private String createdBy;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;

    @LastModifiedBy
    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @Column(name = "deleted_by")
    private String deletedBy;

    public void setCreate(Instant createdAt, String username) {
        this.createdAt = createdAt;
        this.createdBy = username;
    }
    public void setUpdated(Instant updatedAt, String username) {
        this.updatedAt = updatedAt;
        this.updatedBy = username;
    }
    public void softDelete(Instant deletedAt, String username) {
        this.deletedAt = deletedAt;
        this.deletedBy = username;
    }

}
