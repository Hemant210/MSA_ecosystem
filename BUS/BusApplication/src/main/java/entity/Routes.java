/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
 * @author 123
 */
@Entity
@Table(name = "routes")
@NamedQueries({
    @NamedQuery(name = "Routes.findAll", query = "SELECT r FROM Routes r"),
    @NamedQuery(name = "Routes.findByRouteid", query = "SELECT r FROM Routes r WHERE r.routeid = :routeid"),
    @NamedQuery(name = "Routes.findBySource", query = "SELECT r FROM Routes r WHERE r.source = :source"),
    @NamedQuery(name = "Routes.findByDestination", query = "SELECT r FROM Routes r WHERE r.destination = :destination")})
public class Routes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "routeid")
    private Integer routeid;
    @Size(max = 100)
    @Column(name = "source")
    private String source;
    @Size(max = 100)
    @Column(name = "destination")
    private String destination;
    
    @JsonbTransient
    @JoinTable(name = "bus_route", joinColumns = {
        @JoinColumn(name = "routeid", referencedColumnName = "routeid")}, inverseJoinColumns = {
        @JoinColumn(name = "busid", referencedColumnName = "busid")})
    
    @ManyToMany
    private Collection<Busmaster> busmasterCollection;

    public Routes() {
    }

    public Routes(Integer routeid) {
        this.routeid = routeid;
    }

    public Integer getRouteid() {
        return routeid;
    }

    public void setRouteid(Integer routeid) {
        this.routeid = routeid;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Collection<Busmaster> getBusmasterCollection() {
        return busmasterCollection;
    }

    public void setBusmasterCollection(Collection<Busmaster> busmasterCollection) {
        this.busmasterCollection = busmasterCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (routeid != null ? routeid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Routes)) {
            return false;
        }
        Routes other = (Routes) object;
        if ((this.routeid == null && other.routeid != null) || (this.routeid != null && !this.routeid.equals(other.routeid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.Routes[ routeid=" + routeid + " ]";
    }
    
}
