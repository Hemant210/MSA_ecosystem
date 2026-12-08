/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package EJB;

import entity.Busmaster;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collection;

/**
 *
 * @author 123
 */
@Stateless
public class BusBean implements BusBeanLocal {

    @PersistenceContext(unitName = "buspu")
    private EntityManager em;

    @Override
    public Collection<Busmaster> getBuses(String source, String destination) {
        return em.createQuery(
                "SELECT b FROM Busmaster b WHERE b.source = :source AND b.destination = :destination",
                Busmaster.class)
                .setParameter("source", source)
                .setParameter("destination", destination)
                .getResultList();
    }
}
