package com.notification.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class SingletonBean {

    public SingletonBean() {
        System.out.println("Singleton Bean Created");
    }

    public void display() {
        System.out.println(
            "Singleton Object HashCode: " +
            System.identityHashCode(this)
        );
    }
}
