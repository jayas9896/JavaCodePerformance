package com.example;

import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.matcher.ElementMatchers;

import java.lang.instrument.Instrumentation;

public class Agent {
    public static void premain(String args, Instrumentation inst) {
        new AgentBuilder.Default()
            .type(ElementMatchers.any())
            .transform((builder, typeDescription, classLoader, module) ->
                builder.method(ElementMatchers.isAnnotatedWith(Profiled.class))
                       .intercept(Advice.to(AgentAdvice.class))
            ).installOn(inst);
    }
}
