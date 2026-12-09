/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import entity.Category;
import entity.Stocks;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author 123
 */
@Stateless
public class DataBean {

    @PersistenceContext(unitName = "mypu")
    EntityManager em;

    public Collection<Category> getAllCategory() {
        return em.createNativeQuery("select * from category ", Category.class).getResultList();
    }

    public Collection<Stocks> getStocks(
            String category,
            Date fromDate,
            Date toDate
    ) {
        return em.createNativeQuery("select s.* from stocks s "
                + "join category c on s.catid = c.catid "
                + "where c.catname = ? "
                + "and s.stockdate between ? and ? ",
                Stocks.class
        )
                .setParameter(1, category)
                .setParameter(2, new java.sql.Date(fromDate.getTime()))
                .setParameter(3, new java.sql.Date(toDate.getTime()))
                .getResultList();
    }

    public Collection<Stocks> getAllStocks() {
        return em.createNativeQuery("select * from stocks", Stocks.class).getResultList();
    }
}
