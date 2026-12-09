/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enitiy;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author Rahul
 */
@Entity
@Table(name = "busmaster")
@NamedQueries({
    @NamedQuery(name = "Busmaster.findAll", query = "SELECT b FROM Busmaster b"),
    @NamedQuery(name = "Busmaster.findByBusid", query = "SELECT b FROM Busmaster b WHERE b.busid = :busid"),
    @NamedQuery(name = "Busmaster.findByBusname", query = "SELECT b FROM Busmaster b WHERE b.busname = :busname"),
    @NamedQuery(name = "Busmaster.findByBustype", query = "SELECT b FROM Busmaster b WHERE b.bustype = :bustype"),
    @NamedQuery(name = "Busmaster.findByRegistrationno", query = "SELECT b FROM Busmaster b WHERE b.registrationno = :registrationno"),
    @NamedQuery(name = "Busmaster.findByCapacity", query = "SELECT b FROM Busmaster b WHERE b.capacity = :capacity"),
    @NamedQuery(name = "Busmaster.findByArrivaltime", query = "SELECT b FROM Busmaster b WHERE b.arrivaltime = :arrivaltime")})
public class Busmaster implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "busid")
    private Integer busid;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "busname")
    private String busname;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "bustype")
    private String bustype;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "registrationno")
    private String registrationno;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "capacity")
    private String capacity;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "arrivaltime")
    private String arrivaltime;
    @JoinTable(name = "bus_route", joinColumns = {
        @JoinColumn(name = "busid", referencedColumnName = "busid")}, inverseJoinColumns = {
        @JoinColumn(name = "routeid", referencedColumnName = "routeid")})
    @ManyToMany
    @JsonbTransient
    private Collection<Routes> routesCollection;

    public Busmaster() {
    }

    public Busmaster(Integer busid) {
        this.busid = busid;
    }

    public Busmaster(Integer busid, String busname, String bustype, String registrationno, String capacity, String arrivaltime) {
        this.busid = busid;
        this.busname = busname;
        this.bustype = bustype;
        this.registrationno = registrationno;
        this.capacity = capacity;
        this.arrivaltime = arrivaltime;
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

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getArrivaltime() {
        return arrivaltime;
    }

    public void setArrivaltime(String arrivaltime) {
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
        int hash = 0;
        hash += (busid != null ? busid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Busmaster)) {
            return false;
        }
        Busmaster other = (Busmaster) object;
        if ((this.busid == null && other.busid != null) || (this.busid != null && !this.busid.equals(other.busid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Enitiy.Busmaster[ busid=" + busid + " ]";
    }
    
}
