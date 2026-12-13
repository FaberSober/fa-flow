package com.faber.api.flow.form;

import com.faber.api.flow.form.entity.FlowForm;
import com.faber.api.base.icon.*;
import com.faber.core.exception.BuzzException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlowFormIconTest {
    @Test
    void distinguishesOmittedAndClearedIcon() throws Exception {
        var mapper = new ObjectMapper();
        assertFalse(mapper.readValue("{}", FlowForm.class).isIconProvided());
        assertTrue(mapper.readValue("{\"icon\":null}", FlowForm.class).isIconProvided());
        var icon = new FaIcon("builtin", "mdi:home", "#abcdef");
        var form = new FlowForm();
        form.setIcon(icon);
        assertEquals(icon, mapper.readValue(mapper.writeValueAsString(form), FlowForm.class).getIcon());
    }

    @Test
    void validatesConfig() {
        var validator = new IconValidator(null);
        validator.validate(new FaIcon("builtin", "mdi:home", "#abcd01"));
        assertThrows(BuzzException.class, () -> validator.validate(new FaIcon("builtin", "mdi:home", "red")));
        assertThrows(BuzzException.class, () -> validator.validate(new FaIcon("image", "url", null)));
        assertThrows(BuzzException.class, () -> validator.validate(new FaIcon("svg", "<script/>", null)));
    }
}
