package com.project.jobportal.company.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/companies")
public class CompanyController {

    @GetMapping(version="1.0")
    public ResponseEntity<String> getAllCompanies()
    {
        return ResponseEntity.ok().body("Companies List");
    }
}
