package model;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* model.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("[LOG] Вход: " + joinPoint.getSignature().toShortString()
                + ", параметры: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "execution(* model.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        System.out.println("[LOG] Выход: " + joinPoint.getSignature().toShortString()
                + " -> " + result);
    }

    @AfterThrowing(pointcut = "execution(* model.*.*(..))", throwing = "error")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable error) {
        System.out.println("[LOG] Ошибка в " + joinPoint.getSignature().toShortString()
                + ": " + error.getMessage());
    }
}
