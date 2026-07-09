package io.github.peeyushkumar.bookmyshow.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@MappedSuperclass //This class is not an entity itself, but its fields should become part of every child entity.
@Getter
@NoArgsConstructor
public abstract class BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name="created_at", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private LocalDateTime createdAt;

    @Column(name="updated_at", nullable = false)
    @Setter(AccessLevel.NONE)
    private LocalDateTime updatedAt;

    /*
* save()
↓
@Before INSERT
↓
@PrePersist
↓
INSERT*/

    @PrePersist
    protected void onCreate(){
        LocalDateTime now = LocalDateTime.now();

        /*Helpful at the time of migration*/
        if (this.createdAt == null) {
            this.createdAt = now;
        }

        this.updatedAt = now;
    }

    /*
* save()
↓
@Before UPDATE
↓
@PreUpdate
↓
UPDATE*/
    @PreUpdate
    protected void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }
}
