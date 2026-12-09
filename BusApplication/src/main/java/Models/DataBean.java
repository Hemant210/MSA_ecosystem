/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package Models;

import Enitiy.Busmaster;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collection;

/**
 *
 * @author Rahul
 */
@Stateless
public class DataBean {
    
    @PersistenceContext(unitName = "PersistenceUnit")
    EntityManager em;
    
    
    //find by form 
    public Collection<Busmaster> getBus(String source, String destination) {
        return em.createNativeQuery("select * from busmaster b join routes r join bus_route br on b.busid=br.busid and r.routeid=br.routeid where r.source=? and r.destination=?", Busmaster.class)
                .setParameter(1, source).setParameter(2, destination).getResultList();
    }
    
    //getall
    public Collection<Busmaster> getAllBus()
    {
        return em.createNativeQuery("select * from busmaster",Busmaster.class).getResultList();
    }


    // Add business logic below. (Right-click in editor and choose
    
}
