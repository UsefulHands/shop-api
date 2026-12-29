package io.github.usefulhands.shop.common;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class PostgresConnectionCheck implements CommandLineRunner {
    private final JdbcTemplate template;

    public PostgresConnectionCheck(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public void run(String... args) throws Exception {
        template.queryForObject("SELECT version()", String.class);
    }
    
}
