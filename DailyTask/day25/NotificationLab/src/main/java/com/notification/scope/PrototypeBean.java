package com.notification.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeBean {

    public PrototypeBean() {
        System.out.println("Prototype Bean Created");
    }

    public void display() {
        System.out.println(
            "Prototype Object HashCode: " +
            System.identityHashCode(this)
        );
    }
}
