/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import jakarta.json.bind.annotation.JsonbTransient;
import java.io.Serializable;
import java.util.Collection;

public class Routes implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer routeid;
    private String source;
    private String destination;

    @JsonbTransient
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
        return routeid != null ? routeid.hashCode() : 0;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Routes)) {
            return false;
        }
        Routes other = (Routes) object;
        return (this.routeid != null || other.routeid == null)
                && (this.routeid == null || this.routeid.equals(other.routeid));
    }

    @Override
    public String toString() {
        return "model.Routes[ routeid=" + routeid + " ]";
    }
}