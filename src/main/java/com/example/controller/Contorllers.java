package com.example.controller;


import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class Controllers {

    private final Counter requestCounter;
    private final Timer methodTimer;

    public Controllers(MeterRegistry registry) {
        this.requestCounter = registry.counter("demo_get_requests_total");
        this.methodTimer = registry.timer("demo_method_duration_seconds");
    }

    @GetMapping("/get")
    public String getFunction() {
        requestCounter.increment();

        methodTimer.record(() -> {
            try {
                method();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        return "Hello World";
    }

    public void method() throws InterruptedException {
        Thread.sleep(2000);
    }
}

