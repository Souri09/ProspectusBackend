package com.sesame.prospection.controller;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Company;
import com.sesame.prospection.entities.Contact;
import com.sesame.prospection.entities.ProductRange;
import com.sesame.prospection.services.ICompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "*", allowedHeaders = "*")

public class CompanyController {
    @Autowired
    private ICompanyService companyService;
    @PostMapping("/addCompany")
    public Company addCompany(@RequestBody Company company) {
        return companyService.addCompany(company);
    }
    @PutMapping("/updateCompany")
    public Company updateCompany(@RequestBody Company company) {
        return companyService.updateCompany(company);
    }
    @GetMapping("/getAllCompanies")
    public List<Company> getAllCompanies() {
        return companyService.getAllCompanies();
    }
    @PostMapping("/importCsvCompanies")
    public void importCompanies(@RequestParam("file") MultipartFile file) {
        companyService.importCompaniesFromCsv(file);
    }
    @PutMapping("/check")
    public Company markAsCheck(@RequestParam String denomination) {
        return companyService.markCompanyAsCheck(denomination);
    }
    /*@GetMapping("/getAssignedCollab")
    public Collaborator getAssignedCollaborator(@RequestParam String denomination) {
        return companyService.getAssignedCollaborator(denomination);
    }*/
    @PostMapping("/addProductsToCompany")
    public Company addProductsToCompany(
            @RequestParam String denomination,
            @RequestBody List<String> productNames) {
        return companyService.addProductsToCompany(denomination, productNames);
    }
    @GetMapping("/getProductsByCompany")
    public List<ProductRange> getProductsByCompany(@RequestParam String denomination) {
        return companyService.getProductsByCompany(denomination);
    }
    @PutMapping("/addContactToCompany")
    public Company addContactToCompany(
            @RequestParam String denomination,
            @RequestBody Contact contact
    ){
        return companyService.addContactToCompany(denomination, contact);
    }
    @GetMapping("/getContactsByCompany")
    public List<Contact> getContactsByCompany(@RequestParam String denomination) {
        return companyService.getContactsByCompany(denomination);
    }
}
