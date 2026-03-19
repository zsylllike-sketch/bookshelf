package com.zsy.bookshelf.book;

import com.zsy.bookshelf.user.User;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private String publisher;

    private Integer rating;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;
}
