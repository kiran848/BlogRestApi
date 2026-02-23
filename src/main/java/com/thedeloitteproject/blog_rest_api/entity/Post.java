package com.thedeloitteproject.blog_rest_api.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.HashSet;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name="posts"
)
public class Post {
    @Id
    @GeneratedValue(
            strategy= GenerationType.IDENTITY
    )
    private Long id;

    @NotEmpty(message  ="Post title must not be empty")
    @Size(min=2,message  ="Post title must be at least 2 characters long")
    @Column(name="title",nullable=false)
    private String title;

    @NotEmpty(message  ="Post description must not be empty")
    @Size(min=8,message ="Post description must be at least 8 characters long")
    @Column(name="description",nullable=false)
    private String description;


    @NotEmpty(message  ="Post content must not be empty")
    @Size(min=8,message ="Post content must be at least 8 characters long")
    @Column(name="content",nullable=false)
    private String content;

    @OneToMany(
            mappedBy = "post",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
     @JsonManagedReference
    private Set<Comment>comments =new HashSet<>();



}
