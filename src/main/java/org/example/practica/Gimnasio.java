package org.example.practica;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Entity
@Table(name = "gimnasio")
public class Gimnasio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private int branches;

    @Column(nullable = false)
    private String schedule;

    public Gimnasio() {
    }

    public Gimnasio(Long id, String name, String phone, int branches, String schedule) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.branches = branches;
        this.schedule = schedule;
    }

    public Gimnasio(String name, String phone, int branches, String schedule) {
        this.name = name;
        this.phone = phone;
        this.branches = branches;
        this.schedule = schedule;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getBranches() {
        return branches;
    }

    public void setBranches(int branches) {
        this.branches = branches;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }
}


