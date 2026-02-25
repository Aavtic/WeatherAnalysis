package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "weather_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateTimeUTC;

    @Column(nullable = false)
    private String conds;

    @Column(nullable = true)
    private Integer dew_ptm;

    @Column(nullable = true)
    private Integer fog;

    @Column(nullable = true)
    private Integer hail;

    @Column(nullable = true)
    private Integer heat_index;

    @Column(nullable = true)
    private Integer hum;

    @Column(nullable = true)
    private Integer precipm;

    @Column(nullable = true)
    private Integer pressurem;

    @Column(nullable = true)
    private Integer rain;

    @Column(nullable = true)
    private Integer snow;

    @Column(nullable = true)
    private Integer tempm;

    @Column(nullable = true)
    private Integer thunder;

    @Column(nullable = true)
    private Integer tornado;

    @Column(nullable = true)
    private Double vism;

    @Column(nullable = true)
    private Integer wdird;

    @Column(nullable = true)
    private String wdire;

    @Column(nullable = true)
    private Integer wgustum;

    @Column(nullable = true)
    private Integer windchillm;

    @Column(nullable = true)
    private Double wspdm;
}
