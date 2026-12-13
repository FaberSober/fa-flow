package com.faber.api.base.admin.biz;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlowIconMigrationTest {
    @Test
    void migratesFormAndProcessIconsInOneVersion() throws IOException {
        var updates = new SystemUpdateLogBiz();
        for (String dialect : new String[]{"mysql", "postgre"}) {
            var resource = new ClassPathResource("sql/fa-flow/" + dialect + "/1.0.8_flow_icon.sql");
            var header = updates.getSqlFileHeader(resource);
            assertEquals(1_000_008L, header.getVer());
            assertTrue(header.getSql().contains("ALTER TABLE flow_form "));
            assertTrue(header.getSql().contains("ALTER TABLE flow_process "));
        }
    }
}
