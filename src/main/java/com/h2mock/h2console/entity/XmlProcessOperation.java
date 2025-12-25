package com.h2mock.h2console.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "xml_process_operation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class XmlProcessOperation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_id")
    private String externalId;

    private String status;

    private Integer counter;

    @Column(name = "error_counter")
    private Integer errorCounter;

    @Column(name = "creation_date")
    private LocalDateTime creationDate;

}
