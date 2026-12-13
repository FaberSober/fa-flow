package com.faber.api.flow.manage.biz;

import com.faber.api.base.icon.FaIcon;
import com.faber.api.flow.manage.entity.FlowProcess;
import com.faber.core.config.mybatis.handler.UniversalJsonTypeHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlowProcessIconTest {
    @Test
    void distinguishesStatusUpdateFromClear() throws Exception {
        var mapper = new ObjectMapper();
        var status = mapper.readValue("{\"processState\":1}", FlowProcess.class);
        assertFalse(status.isProcessIconProvided());
        var cleared = mapper.readValue("{\"processIcon\":null}", FlowProcess.class);
        assertTrue(cleared.isProcessIconProvided());
        assertNull(cleared.getProcessIcon());
    }

    @Test
    void preservesIconAcrossApiAndDatabaseMapping() throws Exception {
        var mapper = new ObjectMapper();
        var icon = new FaIcon("builtin", "mdi:home", "#4096FF");
        var process = new FlowProcess();
        process.setProcessIcon(icon);
        var request = mapper.readValue(mapper.writeValueAsString(process), FlowProcess.class);
        assertEquals(icon, request.getProcessIcon());
        var handler = new UniversalJsonTypeHandler(FaIcon.class);
        assertEquals(icon, handler.parse(handler.toJson(request.getProcessIcon())));
    }
}
