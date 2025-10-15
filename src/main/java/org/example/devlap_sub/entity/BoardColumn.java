package org.example.devlap_sub.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "BoardColumn", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"project_id", "name"}),
    @UniqueConstraint(columnNames = {"project_id", "order_index"})
})
public class BoardColumn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "column_id")
    private Long columnId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "order_index", nullable = false)
    private Integer orderIndex = 0;

    @Column(name = "is_default", nullable = false)
    private Boolean isDefault = false;
}
