package com.sails.Spring_AOP.aopexample.aspects;

import org.aspectj.lang.annotation.Pointcut;

public class CommonPointCutConfig {

    @Pointcut("execution(* com.sails.Spring_AOP.aopexample.*.*.*(..))")
    public void businessAndDataPackageConfig(){}

    @Pointcut("execution(* com.sails.Spring_AOP.aopexample.business.*.*(..))")
    public void businessPackageConfig(){}

    @Pointcut("execution(* com.sails.Spring_AOP.aopexample.data.*.*(..))")
    public void dataPackageConfig(){}

    @Pointcut("bean(*Service*) ")
    public void datPackageConfigUsingBean(){}

    @Pointcut("@annotation(com.sails.Spring_AOP.aopexample.annotations.TrackTime)")
    public void trackTimeAnnotation(){}

}
