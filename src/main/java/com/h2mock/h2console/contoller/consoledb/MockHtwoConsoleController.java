package com.h2mock.h2console.contoller.consoledb;

import com.h2mock.h2console.entity.XmlProcessOperation;
import com.h2mock.h2console.repository.XmlProcessOperationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class MockHtwoConsoleController {

    private final XmlProcessOperationRepository repository;

    @GetMapping("/")
    public String listOperations(Model model) {
        List<XmlProcessOperation> operations = repository.findAll();
        log.info("operations : {}", operations);
        model.addAttribute("operations", operations);
        return "operations";
    }

}
