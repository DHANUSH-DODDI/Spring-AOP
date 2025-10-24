package com.sails.Spring_AOP.aopexample.business;

import com.sails.Spring_AOP.aopexample.data.DataService1;
import com.sails.Spring_AOP.aopexample.data.DataService2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class BusinessService2 {
    @Autowired
    private DataService2 dataService2;

    public BusinessService2(DataService2 dataService2){
        this.dataService2=dataService2;
    }

    public int calculateMin() throws InterruptedException {
        int[] data = dataService2.retrieveData();

        Thread.sleep(30);

        //throw new RuntimeException("Something wrong");
        return Arrays.stream(data).min().orElse(0);
    }


}
