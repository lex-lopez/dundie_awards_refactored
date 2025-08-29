package com.ninjaone.dundie_awards.repository;

import com.ninjaone.dundie_awards.model.Activity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityRepository extends CrudRepository<Activity, Long> {

}
