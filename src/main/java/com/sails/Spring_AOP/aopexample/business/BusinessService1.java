package com.sails.Spring_AOP.aopexample.business;

import com.sails.Spring_AOP.aopexample.annotations.TrackTime;
import com.sails.Spring_AOP.aopexample.data.DataService1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class BusinessService1 {

    @Autowired
    private DataService1 dataService1;

    @TrackTime
    public int calculateMax() throws InterruptedException {
        int[] data = dataService1.retrieveData();


        Thread.sleep(30);

        //throw new RuntimeException("Something wrong");
        return Arrays.stream(data).max().orElse(0);
    }
}
