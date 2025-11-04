package com.demo.stepdefinitions.hook;

import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.junit.Before;

public class Hook {
    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        //  OnStage.theActorCalled(Constants.ACTOR);
    }
}
