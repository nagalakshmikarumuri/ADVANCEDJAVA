package com.example.agrocare.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "schemes")
public class Scheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;                // Scheme name
    private String category;            // subsidy, loan, insurance, etc.
    private String description;         // Full description
    private String shortDescription;    // Short summary
    private String benefits;            // Benefits provided
    private String eligibility;         // Eligibility criteria
    private String ministry;            // Ministry name
    private String ministryCode;        // Ministry short code
    private String state;               // State name
    private String coverage;            // "All India" or state-specific
    private String applicationUrl;      // Apply link
    private String helpline;
    private String email;
    private String website;

    private Long maxBenefit;            // Numerical benefit amount
    private Long totalBeneficiaries;    // Statistics
    private Long budgetAllocated;

    private LocalDate launchDate;       // Launch date
    private LocalDate lastUpdated;      // Last updated date

    @Column(length = 2000)
    private String importantNotes;      // Notes

    // ✅ Constructors
    public Scheme() {}

    // ✅ Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getShortDescription() { return shortDescription; }
    public void setShortDescription(String shortDescription) { this.shortDescription = shortDescription; }

    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }

    public String getEligibility() { return eligibility; }
    public void setEligibility(String eligibility) { this.eligibility = eligibility; }

    public String getMinistry() { return ministry; }
    public void setMinistry(String ministry) { this.ministry = ministry; }

    public String getMinistryCode() { return ministryCode; }
    public void setMinistryCode(String ministryCode) { this.ministryCode = ministryCode; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCoverage() { return coverage; }
    public void setCoverage(String coverage) { this.coverage = coverage; }

    public String getApplicationUrl() { return applicationUrl; }
    public void setApplicationUrl(String applicationUrl) { this.applicationUrl = applicationUrl; }

    public String getHelpline() { return helpline; }
    public void setHelpline(String helpline) { this.helpline = helpline; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public Long getMaxBenefit() { return maxBenefit; }
    public void setMaxBenefit(Long maxBenefit) { this.maxBenefit = maxBenefit; }

    public Long getTotalBeneficiaries() { return totalBeneficiaries; }
    public void setTotalBeneficiaries(Long totalBeneficiaries) { this.totalBeneficiaries = totalBeneficiaries; }

    public Long getBudgetAllocated() { return budgetAllocated; }
    public void setBudgetAllocated(Long budgetAllocated) { this.budgetAllocated = budgetAllocated; }

    public LocalDate getLaunchDate() { return launchDate; }
    public void setLaunchDate(LocalDate launchDate) { this.launchDate = launchDate; }

    public LocalDate getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDate lastUpdated) { this.lastUpdated = lastUpdated; }

    public String getImportantNotes() { return importantNotes; }
    public void setImportantNotes(String importantNotes) { this.importantNotes = importantNotes; }
}