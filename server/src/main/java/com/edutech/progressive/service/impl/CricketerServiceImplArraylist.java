package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplArraylist  implements CricketerService{
    static List<Cricketer> cricketers = new ArrayList<>();
    @Override
    public List<Cricketer> getAllCricketers() {
        return cricketers;
    }

    @Override
    public Integer addCricketer(Cricketer cricketer) {
        if(cricketer == null){
            return -1;
        }
        cricketers.add(cricketer);
        return cricketers.size();
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience() {
        List<Cricketer> sortedCricketers = new ArrayList<>(cricketers);
        Collections.sort(sortedCricketers);
        return sortedCricketers;
    }
    public void emptyArrayList(){
        cricketers = new ArrayList<>();
    }
}