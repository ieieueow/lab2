package model;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = "model")
@EnableAspectJAutoProxy
public class AppConfig {

    @Bean
    public CompatibilityChecker compatibilityChecker() {
        CompositeCompatibilityChecker checker = new CompositeCompatibilityChecker();
        checker.addChecker(new CompatibilityStrategy.SocketCompatibility());
        checker.addChecker(new CompatibilityStrategy.RAMCompatibility());
        checker.addChecker(new CompatibilityStrategy.PCIeCompatibility());
        return checker;
    }
}
