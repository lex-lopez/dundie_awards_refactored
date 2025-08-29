package com.ninjaone.dundie_awards.repository;

import com.ninjaone.dundie_awards.model.Organization;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrganizationRepository extends CrudRepository<Organization, Long> {

}
