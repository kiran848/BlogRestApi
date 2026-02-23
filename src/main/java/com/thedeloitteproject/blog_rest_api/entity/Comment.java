package com.thedeloitteproject.blog_rest_api.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name="comments"
)

public class Comment {
    @Id
    @GeneratedValue(
            strategy= GenerationType.IDENTITY
    )
    private Long id;
    private String name;
    private String email;
    private String body;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "post_id",
            nullable = false
    )

    @JsonBackReference
    private Post post;



}

