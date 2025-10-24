package com.sails.Spring_AOP.aopexample.data;

import com.sails.Spring_AOP.aopexample.annotations.TrackTime;
import org.springframework.stereotype.Repository;

@Repository
public class DataService2 {
    @TrackTime
    public int[] retrieveData(){
        try{
            Thread.sleep(30);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return new int[] {11,23,44,33};
    }
}
