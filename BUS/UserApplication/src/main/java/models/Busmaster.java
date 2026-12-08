/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import jakarta.json.bind.annotation.JsonbTransient;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

public class Busmaster implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer busid;
    private String busname;
    private String bustype;
    private String registrationno;
    private Integer capacity;
    private Date arrivaltime;

    @JsonbTransient
    private Collection<Routes> routesCollection;

    public Busmaster() {
    }

    public Busmaster(Integer busid) {
        this.busid = busid;
    }

    public Integer getBusid() {
        return busid;
    }

    public void setBusid(Integer busid) {
        this.busid = busid;
    }

    public String getBusname() {
        return busname;
    }

    public void setBusname(String busname) {
        this.busname = busname;
    }

    public String getBustype() {
        return bustype;
    }

    public void setBustype(String bustype) {
        this.bustype = bustype;
    }

    public String getRegistrationno() {
        return registrationno;
    }

    public void setRegistrationno(String registrationno) {
        this.registrationno = registrationno;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Date getArrivaltime() {
        return arrivaltime;
    }

    public void setArrivaltime(Date arrivaltime) {
        this.arrivaltime = arrivaltime;
    }

    public Collection<Routes> getRoutesCollection() {
        return routesCollection;
    }

    public void setRoutesCollection(Collection<Routes> routesCollection) {
        this.routesCollection = routesCollection;
    }

    @Override
    public int hashCode() {
        return busid != null ? busid.hashCode() : 0;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Busmaster)) {
            return false;
        }
        Busmaster other = (Busmaster) object;
        return (this.busid != null || other.busid == null)
                && (this.busid == null || this.busid.equals(other.busid));
    }

    @Override
    public String toString() {
        return "model.Busmaster[ busid=" + busid + " ]";
    }
}