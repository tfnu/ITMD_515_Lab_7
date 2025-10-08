/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.tfnu.domain;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Version;
import java.time.LocalDateTime;

/**
 *
 * @author Tripti FNU (A20503656)
 */
@MappedSuperclass
public class AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @Version
    private Long version;


    private LocalDateTime cretaedTimeStamp;
    private LocalDateTime modifiedTimeStamp;

    @PrePersist
    public void initCreatedTimestamp() {
        cretaedTimeStamp = LocalDateTime.now();
    }

    @PreUpdate
    public void initModifiedTimeStamp(){
        modifiedTimeStamp = LocalDateTime.now();
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getCretaedTimeStamp() {
        return cretaedTimeStamp;
    }

    public void setCretaedTimeStamp(LocalDateTime cretaedTimeStamp) {
        this.cretaedTimeStamp = cretaedTimeStamp;
    }
    public LocalDateTime getModifiedTimeStamp() {
        return modifiedTimeStamp;
    }
    public void setModifiedTimeStamp(LocalDateTime modifiedTimeStamp) {
        this.modifiedTimeStamp = modifiedTimeStamp;
    }

}
