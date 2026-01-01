package com.avaneesh.support_bot.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);
	
	@Around("execution(* com.avaneesh.support_bot.services..*(..))")
	public Object logServiceMethods(ProceedingJoinPoint joinPoint) throws Throwable {
		long start = System.currentTimeMillis();
		
		log.info("Entering method: {} with args {}", joinPoint.getSignature(), joinPoint.getArgs());

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;

            log.info("Exiting method: {} returned {} (Execution time: {} ms)",
                     joinPoint.getSignature(), result, duration);

            return result;
        } catch (Exception ex) {
            log.error("Exception in method: {} with cause: {}",
                      joinPoint.getSignature(), ex.getMessage(), ex);
            throw ex;
        }
	}
}
