package com.example.galeriedestars.service;

import com.example.galeriedestars.beans.Star;
import com.example.galeriedestars.dao.IDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StarService implements IDao<Star> {
    List<Star> stars;
    private static StarService instant;
    private StarService(){
        stars = new ArrayList<>();
        seed();
    }

    public static StarService getInstance(){
        if (instant == null) instant = new StarService();
        return instant;
    }

    private void seed(){
        stars.add(new Star("Cristiano Ronaldo", "https://i.imgur.com/denvbbo_d.webp?maxwidth=520&shape=thumb&fidelity=high", 4.5f));
        stars.add(new Star("Lionel Messi", "https://i.imgur.com/qNIlHDa_d.webp?maxwidth=520&shape=thumb&fidelity=high", 4.2f));
        stars.add(new Star("Neymar Jr", "https://i.imgur.com/ngJsSGz_d.webp?maxwidth=520&shape=thumb&fidelity=high", 4.7f));
        stars.add(new Star("Karim Benzema", "https://i.imgur.com/mXB4Zrt.jpeg", 4.8f));
        stars.add(new Star("Cristiano Ronaldo", "https://i.imgur.com/denvbbo_d.webp?maxwidth=520&shape=thumb&fidelity=high", 4.5f));
        stars.add(new Star("Lionel Messi", "https://i.imgur.com/qNIlHDa_d.webp?maxwidth=520&shape=thumb&fidelity=high", 4.2f));
        stars.add(new Star("Neymar Jr", "https://i.imgur.com/ngJsSGz_d.webp?maxwidth=520&shape=thumb&fidelity=high", 4.7f));
        stars.add(new Star("Karim Benzema", "https://i.imgur.com/mXB4Zrt.jpeg", 4.8f));
    }

    @Override
    public boolean create(Star o) {
        return stars.add(o);
    }

    @Override
    public boolean update(Star o) {
        for (Star s : stars){
            if (s.getId()==o.getId()){
                s.setName(o.getName());
                s.setImg(o.getImg());
                s.setRating(o.getRating());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(Star o) {
        return stars.remove(o);
    }

    @Override
    public Star findById(int id) {
        for (Star s:stars)
            if (s.getId()==id)
                return s;
        return null;
    }

    @Override
    public List<Star> findAll() {
        return stars;
    }
}
