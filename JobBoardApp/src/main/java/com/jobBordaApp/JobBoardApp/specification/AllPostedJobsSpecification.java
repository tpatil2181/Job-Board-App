package com.jobBordaApp.JobBoardApp.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.jobBordaApp.JobBoardApp.entity.Job;
import com.jobBordaApp.JobBoardApp.enums.JobStatus;

import jakarta.persistence.criteria.Predicate;

public class AllPostedJobsSpecification {

    public static Specification<Job> getAllPostedJobSpecification(
            Integer employeerId,
            JobStatus status) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            // Get jobs posted by the logged-in employer
            predicates.add(
                criteriaBuilder.equal(
                    root.get("employer").get("employeerId"),
                    employeerId
                )
            );

            // Filter by job status, if provided
            if (status != null) {
                predicates.add(
                    criteriaBuilder.equal(
                        root.get("status"),
                        status
                    )
                );
            }

            return criteriaBuilder.and(
                predicates.toArray(new Predicate[0])
            );
        };
    }
}
