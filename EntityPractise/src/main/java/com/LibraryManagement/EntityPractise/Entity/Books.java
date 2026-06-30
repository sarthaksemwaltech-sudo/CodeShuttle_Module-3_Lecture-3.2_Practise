package com.LibraryManagement.EntityPractise.Entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(
        name = "library_books",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"isbn"}),
                @UniqueConstraint(columnNames = {"title","author"})
        },

        indexes = {
                @Index(name="publisher_IDX", columnList = "publisher")
        }
)

public class Books {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,length = 20)
    private String isbn;

    @Column(nullable = false,length = 100)
    private String title;

    @Column(nullable = false,length = 50)
    private String author;

    @Column(length = 40)
    private String publisher;

    @Column(nullable = false)
    private BigDecimal price;

    private Integer pages;

    @Column(columnDefinition = "BOOLEAN DEFAULT TRUE")
    private boolean available;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
