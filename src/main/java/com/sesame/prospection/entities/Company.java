package com.sesame.prospection.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.security.cert.Certificate;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Company implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Branche branche;
    private String denomination;
    private String socialreason;
    @Enumerated(EnumType.STRING)
    private Activity activity;
    private String address;
    private Governorate governorate;
    private String phone;
    private String fax;
    private String email;
    private String responsable;
    private int totalstaff;
    private Long socialcapital;
    @Enumerated(EnumType.STRING)
    private Regime regime;
    private String products;
    private String website;
    private String exportcounty;
    @Enumerated(EnumType.STRING)
    private SubBranch subbranch;
    @Enumerated(EnumType.STRING)
    private Certificates certificate;
    @Enumerated(EnumType.STRING)
    private Status status;
    @OneToOne(mappedBy = "company")
    @JsonIgnore
    private CollaboratorCompany affectation;

    @ManyToMany
    List<ProductRange> productsRange;
    @OneToMany(mappedBy = "company")
    List<Contact> contacts;
    @ManyToMany(mappedBy = "companies")
    @JsonIgnore
    List<Visit> visits;




    public void setBranche(Branche branche) {
        this.branche = branche;
    }
    public void setDenomination(String denomination) {
        this.denomination = denomination;

    }
    public void setSocialreason(String socialreason) {
        this.socialreason = socialreason;
    }

    public Activity getActivity() {
        return activity;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setFax(String fax) {
        this.fax = fax;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }
    public void setTotalstaff(int totalstaff) {
        this.totalstaff = totalstaff;
    }
    public void setSocialcapital(long socialcapital) {
        this.socialcapital = socialcapital;
    }
    public void setRegime(Regime regime) {
        this.regime = regime;
    }
    public void setProducts(String products) {
        this.products = products;
    }
    public void setWebsite(String website) {
        this.website = website;
    }
    public void setExportcounty(String exportcounty) {
        this.exportcounty = exportcounty;
    }

    public SubBranch getSubbranch() {
        return subbranch;
    }

    public Certificates getCertificate() {
        return certificate;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Branche getBranche() {
        return branche;
    }
    public String getDenomination() {
        return denomination;
    }
    public String getSocialreason() {
        return socialreason;
    }
    public String getAddress() {
        return address;
    }

    public Governorate getGovernorate() {
        return governorate;
    }

    public void setGovernorate(Governorate governorate) {
        this.governorate = governorate;
    }
    public String getPhone() {
        return phone;
    }
    public String getFax() {
        return fax;
    }
    public String getEmail() {
        return email;
    }
    public String getResponsable() {
        return responsable;
    }
    public int getTotalstaff() {
        return totalstaff;
    }
    public Long getSocialcapital() {
        return socialcapital;
    }
    public Regime getRegime() {
        return regime;
    }
    public String getProducts() {
        return products;
    }
    public String getWebsite() {
        return website;
    }
    public String getExportcounty() {
        return exportcounty;
    }
    public Status getStatus() {
        return status;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public void setSubbranch(SubBranch subbranch) {
        this.subbranch = subbranch;
    }
    public void setCertificate(Certificates certificate) {
        this.certificate = certificate;
    }

    public void setProductsRange(List<ProductRange> productsRange) {
        this.productsRange = productsRange;
    }

    public List<ProductRange> getProductsRange() {
        return productsRange;
    }

    public List<Contact> getContacts() {
        return contacts;
    }
}
