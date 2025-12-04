package com.sesame.prospection.services;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.sesame.prospection.entities.*;
import com.sesame.prospection.repository.ICompanyRepository;
import com.sesame.prospection.repository.IContactRepository;
import com.sesame.prospection.repository.IProductRangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class CompanyService implements ICompanyService {
    @Autowired
    private ICompanyRepository companyRepository;
    @Autowired
    private IProductRangeRepository productRangeRepository;
    @Autowired
    IContactRepository contactRepository;

    @Override
    public Company addCompany(Company company) {
        return companyRepository.save(company);
    }

    /*@Override
    public Company updateCompany(Company company) {
        return companyRepository.save(company);
    }*/
    @Override
    public Company updateCompany(Company company) {
        Company existingCompany = companyRepository.findById(company.getId()).orElse(null);
        existingCompany.setBranche(company.getBranche());
        existingCompany.setDenomination(company.getDenomination());
        existingCompany.setSocialreason(company.getSocialreason());
        existingCompany.setActivity(company.getActivity());
        existingCompany.setAddress(company.getAddress());
        existingCompany.setGovernorate(company.getGovernorate());
        existingCompany.setPhone(company.getPhone());
        existingCompany.setFax(company.getFax());
        existingCompany.setEmail(company.getEmail());
        existingCompany.setResponsable(company.getResponsable());
        existingCompany.setTotalstaff(company.getTotalstaff());
        existingCompany.setSocialcapital(company.getSocialcapital());
        existingCompany.setRegime(company.getRegime());
        existingCompany.setProducts(company.getProducts());
        existingCompany.setWebsite(company.getWebsite());
        existingCompany.setExportcounty(company.getExportcounty());
        existingCompany.setSubbranch(company.getSubbranch());
        existingCompany.setCertificate(company.getCertificate());
        existingCompany.setStatus(company.getStatus());
        return companyRepository.save(existingCompany);
    }



    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
    @Override
    public void importCompaniesFromCsv(MultipartFile file) {
        try (
                CSVReader reader = new CSVReaderBuilder(
                        new InputStreamReader(file.getInputStream(), StandardCharsets.ISO_8859_1)
                )
                        .withCSVParser(new CSVParserBuilder().withSeparator(';').build())
                        .build()
        ) {
            List<String[]> lignes = reader.readAll();

            for (String[] ligne : lignes) {
                if (ligne.length >= 18) { // adapter selon ton CSV
                    Company company = new Company();
                    company.setBranche(mapBranche(ligne[0]));
                    company.setDenomination(ligne[1].trim());
                    company.setSocialreason(ligne[2].trim());
                    company.setActivity(mapActivity(ligne[3].trim()));
                    company.setAddress(ligne[4].trim());
                    company.setGovernorate(mapGovernorate(ligne[5].trim()));
                    company.setPhone(ligne[6].trim());
                    company.setFax(ligne[7].trim());
                    company.setEmail(ligne[8].trim());
                    company.setResponsable(ligne[9].trim());
                    company.setTotalstaff(Integer.valueOf(ligne[10].trim())); // directement
                    company.setSocialcapital(Long.valueOf(ligne[11].trim()));  // directement
                    company.setRegime(mapRegime(ligne[12]));
                    company.setProducts(ligne[13].trim());
                    company.setWebsite(ligne[14].trim());
                    company.setExportcounty(ligne[15].trim());
                    company.setSubbranch(mapSubBranch(ligne[16].trim()));
                    company.setCertificate(mapCertificate(ligne[17].trim()));
                    company.setStatus(mapStatus(ligne.length > 18 ? ligne[18] : null));

                    companyRepository.save(company);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'import CSV des companies", e);
        }
    }
    private Status mapStatus(String value) {
        if (value == null) return null;
        switch (value.trim()) {
            case "à vérifié": return Status.CHECK;
            case "réservée": return Status.RESERVED;
            case "contacté": return Status.CONTACTED;
            case "non qualifié": return Status.NON_QUALIFIED;
            case "visité": return Status.VISITED;
            case "client": return Status.SUCCEEDED;
            default: return null;
        }
    }

    private Branche mapBranche(String value) {
        if (value == null) return null;
        switch (value.trim()) {
            case "Industries agro-alimentaires": return Branche.IND_AGROALIMENT;
            case "Industries chimiques": return Branche.IND_CHIMIQUES;
            case "Industries des matériaux de contruction céramique et verre": return Branche.IND_MATERIAL_CONSTRUCTION_CERAMIQUE;
            case "Industries diverses": return Branche.IND_DIVERSE;
            case "Industries du bois, du liége et de l'ameublement": return Branche.IND_BOIS_LIEGE;
            case "Industries du cuir et de la chaussure": return Branche.IND_CUIR_CHAUSSURE;
            case "Industries mécaniques et métallurgiques": return Branche.IND_MECANIC_METAL;
            case "Industries textiles et habillement": return Branche.IND_TEXTILE;
            case "Industries électriques, électroniques et de l'électroménager": return Branche.IND_ELECTRIC_ELECTRO;
            default: return null;
        }
    }
    private Governorate mapGovernorate(String value) {
        if (value == null) return null;
        switch (value.trim()) {
            case "Tunis": return Governorate.TUNIS;
            case "Ariana": return Governorate.ARIANA;
            case "Ben Arous": return Governorate.BEN_AROUS;
            case "Manouba": return Governorate.MANOUBA;
            case "Nabeul": return Governorate.NABEUL;
            case "Zaghouan": return Governorate.ZAGHOUAN;
            case "Bizerte": return Governorate.BIZERTE;
            case "Béja": return Governorate.BEJA;
            case "Jendouba": return Governorate.JENDOUBA;
            case "Le Kef": return Governorate.KEF;
            case "Siliana": return Governorate.SILIANA;
            case "Sousse": return Governorate.SOUSSE;
            case "Monastir": return Governorate.MONASTIR;
            case "Mahdia": return Governorate.MAHDIA;
            case "Sfax": return Governorate.SFAX;
            case "Kairouan": return Governorate.KAIROUAN;
            case "Kasserine": return Governorate.KASSERINE;
            case "Sidi Bouzid": return Governorate.SIDI_BOUZID;
            case "Gabès": return Governorate.GABES;
            case "Médenine": return Governorate.MEDENINE;
            case "Tataouine": return Governorate.TATAOUINE;
            case "Gafsa": return Governorate.GAFSA;
            case "Tozeur": return Governorate.TOZEUR;
            case "Kébili": return Governorate.KEBILI;
            default: return null;
        }
    }

    private SubBranch mapSubBranch(String value) {
        if (value==null) return null;
        switch (value.trim()) {
            case "Industries des fruits et légumes - Autres industries alimentaires": return SubBranch.INDUSTRIES_FRUITS_LEGUMES_AUTRES_ALIMENTAIRES;
            case "Industries automobiles": return SubBranch.INDUSTRIES_AUTOMOBILES;
            case "Matériel de distribution et commande électrique - Composants électroniques": return SubBranch.MATERIEL_ELECTRO_COMPOSANTS;
            case "Fils, câbles isolés et faisceaux de câbles": return SubBranch.FILS_CABLES;
            case "Articles de voyage et de maroquinerie": return SubBranch.ARTICLES_VOYAGE_MAROQUINERIE;
            case "Confection chaîne & trame et maille": return SubBranch.CONFECTION_CHAINE_TRAME_MAILLE;
            case "Industries du plastique": return SubBranch.INDUSTRIES_PLASTIQUE;
            case "Matériel de distribution et commande électrique": return SubBranch.MATERIEL_DISTRIBUTION_ELECTRIQUE;
            case "Composants électroniques": return SubBranch.COMPOSANTS_ELECTRONIQUES;
            case "Confection chaîne & trame et maille - Autres industries textiles": return SubBranch.CONFECTION_MAILLE_AUTRES_TEXTILES;
            case "Fils, câbles isolés et faisceaux de câbles - Composants électroniques": return SubBranch.FILS_CABLES_COMPOSANTS;
            case "Divers": return SubBranch.DIVERS;
            case "Moteurs, génératrices et transformateurs électriques - Matériel de distribution et commande électrique - Appareils d'émission et de transmission": return SubBranch.MOTEURS_ET_ELECTRO_TRANSMISSION;
            case "Industries Pharmaceutiques": return SubBranch.INDUSTRIES_PHARMACEUTIQUES;
            case "Moteurs, génératrices et transformateurs électriques - Matériel de distribution et commande électrique - Divers": return SubBranch.MOTEURS_ET_ELECTRO_DIVERS;
            case "Fils, câbles isolés et faisceaux de câbles - Matériel de distribution et commande électrique": return SubBranch.FILS_CABLES_MATERIEL_ELECTRIQUE;
            case "Autres industries textiles": return SubBranch.AUTRES_INDUSTRIES_TEXTILES;
            case "Bonneterie - Confection chaîne & trame et maille": return SubBranch.BONNETERIE_CONFECTION;
            case "Entreposage frigorifique": return SubBranch.ENTREPOSAGE_FRIGORIFIQUE;
            case "Construction métallique et quincaillerie - Ouvrages en métaux": return SubBranch.CONSTRUCTION_METALLIQUE;
            case "Moteurs, génératrices et transformateurs électriques": return SubBranch.MOTEURS_GENERATRICES;
            case "Filature": return SubBranch.FILATURE;
            case "Bonneterie": return SubBranch.BONNETERIE;
            case "Chaussures et tiges": return SubBranch.CHAUSSURES_TIGES;
            case "Articles en papier ou en carton - Imprimerie": return SubBranch.ARTICLES_PAPIER_IMPRIMERIE;
            case "Industries du poisson": return SubBranch.INDUSTRIES_POISSON;
            case "Industries chimiques de base": return SubBranch.INDUSTRIES_CHIMIQUES_BASE;
            case "Tissage": return SubBranch.TISSAGE;
            case "Composants électroniques - Appareils d'émission et de transmission": return SubBranch.COMPOSANTS_ELECTRONIQUES_TRANSMISSION;
            case "Autres industries alimentaires": return SubBranch.AUTRES_INDUSTRIES_ALIMENTAIRES;
            default: return null;
        }
    }

    private Activity mapActivity(String value) {
        if (value==null) return null;
        switch (value.trim()) {
            case "Industries textiles n.c.a": return Activity.IND_TEXTILE_NCA;
            case "Matériel de distribution et commande électrique - Composants électroniques": return Activity.MATERIEL_ELECTRO_COMPOSANTS;
            case "Confection de vêtements de dessous - Confection de vêtements et accessoires": return Activity.CONFECTION_DESSOUS_ACCESSOIRES;
            case "Fabrication de pull-overs et articles similaires en mailles - Confection de vêtements de dessus": return Activity.PULL_OVER_CONFECTION_DESSUS;
            case "Conditionnement et entreposage frigorifique de fruits et de légumes": return Activity.CONDITIONNEMENT_FRUITS_LEGUMES;
            case "Confection de vêtements de dessous": return Activity.CONFECTION_DESSOUS;
            case "Constructions métalliques - Ouvrages divers en métaux": return Activity.CONSTRUCTIONS_METALLIQUES;
            case "Composants électroniques": return Activity.COMPOSANTS_ELECTRONIQUES;
            case "Fabrication de linges domestiques divers - Confection de vêtements de dessus - Confection de vêtements de dessous": return Activity.LINGES_DOMESTIQUES_CONFECTION;
            case "Fabrication de non-tissés": return Activity.FAB_NON_TISSES;
            case "Confection de vêtements de dessus": return Activity.CONFECTION_DESSUS;
            case "Fabrication d'articles de voyage et de maroquinerie": return Activity.ARTICLES_VOYAGE_MAROQUINERIE;
            case "Matériel médicochirurgical et orthopédie": return Activity.MATERIEL_MEDICOCHIRURGICAL;
            case "Réparation de matériels électriques": return Activity.REPARATION_MATERIEL_ELECTRIQUE;
            case "Confection de vêtements de dessus - Confection de vêtements de dessous": return Activity.CONFECTION_DESSUS_DESSOUS;
            case "Fabrication de fils à coudre": return Activity.FILS_A_CLOUDRE;
            case "Fils, câbles isolés et faisceaux de câbles": return Activity.FILS_CABLES;
            case "Fils, câbles isolés et faisceaux de câbles - Composants électroniques": return Activity.FILS_CABLES_COMPOSANTS;
            case "Instruments de mesure et de contrôle": return Activity.INSTRUMENTS_MESURE_CONTROLE;
            case "Équipements automobiles": return Activity.EQUIPEMENTS_AUTOMOBILES;
            case "Confection de vêtements de travail - Confection de vêtements de dessus": return Activity.CONFECTION_TRAVAIL_DESSUS;
            case "Matériel de distribution et commande électrique": return Activity.MATERIEL_DISTRIBUTION_ELECTRIQUE;
            case "Fabrication de pull-overs et articles similaires en mailles": return Activity.FAB_PULL_OVER;
            case "Confection de vêtements de travail": return Activity.CONFECTION_TRAVAIL;
            case "Fabrication de pull-overs et articles similaires en mailles - Confection de vêtements de dessus - Confection de vêtements de dessous": return Activity.PULL_OVER_DESSUS_DESSOUS;
            case "Fabrication de pull-overs et articles similaires en mailles - Confection de vêtements de dessus - Confection de vêtements et accessoires": return Activity.PULL_OVER_DESSUS_ACCESSOIRES;
            case "Chaussures industrielles en toutes matières": return Activity.CHAUSSURES_INDUSTRIELLES;
            default: return null;
        }
    }


    private Regime mapRegime(String value) {
        if (value == null) return null;
        switch (value.trim()) {
            case "Totalement exportatrice": return Regime.TOTAL_EXPORT;
            case "Non totalement exportatrice": return Regime.NON_TOTAL_EXPORT;
            default: return null;
        }
    }
    private Certificates mapCertificate(String value) {
        if (value==null) return null;
        switch (value.trim()) {
            case "HACCP - ISO-9000": return Certificates.HACCP_ISO_9000;
            case "ISO-14001": return Certificates.ISO_14001;
            case "ISO-16949": return Certificates.ISO_16949;
            case "ISO-16949 - ISO-14000 - ISO-9001": return Certificates.ISO_16949_ISO_14000_ISO_9001;
            case "ISO-16949 - ISO-9000": return Certificates.ISO_16949_ISO_9000;
            case "ISO-16949 - ISO-9001": return Certificates.ISO_16949_ISO_9001;
            case "ISO-9000": return Certificates.ISO_9000;
            case "ISO-9001 - ISO-14001": return Certificates.ISO_9001_ISO_14001;
            case "ISO-9001 - ISO-16949": return Certificates.ISO_9001_ISO_16949;
            case "NT.CE - OHSAS - ISO-9000 - ISO-14001": return Certificates.NT_CE_OHSAS_ISO_9000_ISO_14001;
            default: return null;
        }
    }


    @Override
    public Company markCompanyAsCheck(String denomination) {
        // Cherche la company par sa dénomination
        Company company = companyRepository.findByDenomination(denomination);

        if (company != null) {
            company.setStatus(Status.CHECK); // Modifie le status
            return companyRepository.save(company); // Sauvegarde la modification
        } else {
            throw new RuntimeException("Company avec la dénomination '" + denomination + "' non trouvée");
        }
    }
    /*@Override
    public Collaborator getAssignedCollaborator(String denomination) {
        Company company = companyRepository.findByDenomination(denomination);

        if (company != null) {
            return company.getCollaborator(); // retourne le collaborateur ou null
        }

        return null; // entreprise non trouvée
    }*/
    @Override
    public Company addProductsToCompany(String denomination, List<String> productNames) {
        // 1️⃣ Chercher la company par sa dénomination
        Company company = companyRepository.findByDenomination(denomination);
        List<ProductRange> foundProducts = productRangeRepository.findByProductNameIn(productNames);

        if (foundProducts.isEmpty()) {
            throw new RuntimeException("Aucun produit correspondant trouvé pour les noms : " + productNames);
        }
        if (company.getProducts() == null) {
            company.setProductsRange(foundProducts);
        } else {
            company.getProductsRange().addAll(foundProducts);
        }
        return companyRepository.save(company);
    }
    @Override
    public List<ProductRange> getProductsByCompany(String denomination) {
        Company company = companyRepository.findByDenomination(denomination);
        if (company == null) {
            throw new RuntimeException("Aucune company trouvée avec la dénomination : " + denomination);
        }
        return company.getProductsRange();
    }

    @Override
    public Company addContactToCompany(String denomination, Contact contact) {
        // Récupérer la company
        Company company = companyRepository.findByDenomination(denomination);
        if (company == null) {
            throw new RuntimeException("Entreprise introuvable avec la dénomination : " + denomination);
        }
        contact.setCompany(company);
        contactRepository.save(contact);
        company.getContacts().add(contact);

        // Sauvegarder la company pour mise à jour
        return companyRepository.save(company);
    }

    @Override
    public List<Contact> getContactsByCompany(String denomination) {
        Company company = companyRepository.findByDenomination(denomination);
            return company.getContacts(); // retourne la liste des contacts
    }




}
