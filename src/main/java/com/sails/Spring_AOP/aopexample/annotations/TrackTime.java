package com.sails.Spring_AOP.aopexample.annotations;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//used only on methods
@Target(ElementType.METHOD)
//used only on runtime
@Retention(RetentionPolicy.RUNTIME)
public @interface TrackTime {
}
