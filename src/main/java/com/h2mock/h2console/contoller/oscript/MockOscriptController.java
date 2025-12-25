package com.h2mock.h2console.contoller.oscript;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class MockOscriptController {

    @PostMapping(value = "/v2/jaja/finalState")
    public ResponseEntity postFinalState(@RequestBody String body) {
        log.info("postFinalState : {}", body);
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/v2/jaja/admin/alarm")
    public ResponseEntity postAdminAlarm(@RequestBody String body) {
        log.info("postAdminAlarm : {}", body);
        return ResponseEntity.ok().build();
    }

}
