package com.ninjaone.dundie_awards.config;

import com.ninjaone.dundie_awards.model.Employee;
import com.ninjaone.dundie_awards.model.Organization;
import com.ninjaone.dundie_awards.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class DataLoader implements CommandLineRunner {
    private final OrganizationRepository organizationRepository;

    @Value("${reseed-data:false}")
    private Boolean reseedData;

    @Override
    public void run(String... args) {
        if (reseedData) {
            reseedEmployeeData();
        }
    }

    private void reseedEmployeeData() {
        Organization organizationPikashu = new Organization();
        organizationPikashu.setName("Pikashu");
        organizationPikashu.getEmployees().add(createEmployee("John", "Doe", organizationPikashu));
        organizationPikashu.getEmployees().add(createEmployee("Jane", "Smith", organizationPikashu));
        organizationPikashu.getEmployees().add(createEmployee("Creed", "Braton", organizationPikashu));
        organizationRepository.save(organizationPikashu);

        Organization organizationSquanchy = new Organization();
        organizationSquanchy.setName("Squanchy");
        organizationSquanchy.getEmployees().add(createEmployee("Michael", "Scott", organizationSquanchy));
        organizationSquanchy.getEmployees().add(createEmployee("Dwight", "Schrute", organizationSquanchy));
        organizationSquanchy.getEmployees().add(createEmployee("Jim", "Halpert", organizationSquanchy));
        organizationSquanchy.getEmployees().add(createEmployee("Pam", "Beesley", organizationSquanchy));
        organizationRepository.save(organizationSquanchy);
    }

    private Employee createEmployee(String firstName, String lastName, Organization organization) {
        return Employee.builder()
                .firstName(firstName)
                .lastName(lastName)
                .organization(organization)
                .build();

    }
}
