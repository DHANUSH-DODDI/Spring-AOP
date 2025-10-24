package com.sails.Spring_AOP.aopexample.data;


import org.springframework.stereotype.Repository;

@Repository
public class DataService1 {

    public int[] retrieveData(){

        try{
            Thread.sleep(30);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
          return new int[] {11,23,44,33};
    }
}

