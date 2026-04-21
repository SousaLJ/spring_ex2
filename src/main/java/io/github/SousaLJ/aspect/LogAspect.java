package io.github.SousaLJ.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

@Aspect
@Component
public class LogAspect {

    @Around("@annotation(Loga)")
    public Object logar(
            ProceedingJoinPoint jp)
            throws Throwable {

        Object result =
                jp.proceed();

        String linhaLog =

                jp.getSignature()
                        .getName()

                        + ","

                        + jp.getTarget()
                        .getClass()
                        .getSimpleName()

                        + ","

                        + LocalDateTime.now()

                        + "\n";

        Files.writeString(

                Path.of("logs.csv"),

                linhaLog,

                CREATE,
                APPEND
        );

        return result;
    }
}