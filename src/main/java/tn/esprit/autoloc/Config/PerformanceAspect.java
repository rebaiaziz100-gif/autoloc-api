package tn.esprit.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j

public class PerformanceAspect {

    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        long debut = System.currentTimeMillis();
        Object resultat = pjp.proceed();
        long duree = System.currentTimeMillis() - debut;

        String name = pjp.getSignature().getName();
        log.info("Méthode " + name + " exécutée en " + duree + " ms");
        if (duree > 1000) {
            log.warn("Méthode lente : " + name + " (" + duree + " ms)");
        }
        return resultat;
    }
}
