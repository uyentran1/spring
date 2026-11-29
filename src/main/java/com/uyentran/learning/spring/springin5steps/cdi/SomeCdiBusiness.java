package com.uyentran.learning.spring.springin5steps.cdi;

import org.springframework.stereotype.Component;

import javax.inject.Inject;
import javax.inject.Named;

@Named
@Component
public class SomeCdiBusiness {

    @Inject
    SomeCdiDao someCdiDao;

    public SomeCdiDao getSomeCdiDao() {
        return someCdiDao;
    }

    public void setSomeCdiDao(SomeCdiDao someCdiDao) {
        this.someCdiDao = someCdiDao;
    }

}
