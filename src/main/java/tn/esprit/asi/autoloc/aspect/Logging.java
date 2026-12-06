package tn.esprit.asi.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component

public class Logging {
    @Before("execution(* tn.esprit.asi.autoloc.services..*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed : " + name );


    }
    @AfterThrowing("execution(* tn.esprit.asi.autoloc.services..*.*(..))")
    public void logMethodWithErrors(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed : " + name );
    }
}
