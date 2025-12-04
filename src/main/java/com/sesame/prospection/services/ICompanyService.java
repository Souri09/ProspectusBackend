package com.sesame.prospection.services;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Company;
import com.sesame.prospection.entities.Contact;
import com.sesame.prospection.entities.ProductRange;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ICompanyService {
    public Company addCompany(Company company);
    public Company updateCompany(Company company);
    public List<Company> getAllCompanies();
    public void importCompaniesFromCsv(MultipartFile file);
    public Company markCompanyAsCheck(String denomination);
   /* public Collaborator getAssignedCollaborator(String denomination);*/
   public Company addProductsToCompany(String denomination, List<String> productNames);
    public List<ProductRange> getProductsByCompany(String denomination);
    public Company addContactToCompany(String denomination, Contact contact);
    public List<Contact> getContactsByCompany(String denomination);
}
