package it.tommasofloro.resource_allocation_backend.repository;

import it.tommasofloro.resource_allocation_backend.entity.Activity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivitiesRepository extends JpaRepository<Activity, Long> {

    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    List<Activity> findAllByOrderByCodeAsc();

    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    List<Activity> findByCodeIgnoreCaseOrderByCodeAsc(String code);

    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    List<Activity> findByNameContainingIgnoreCaseOrderByCodeAsc(String name);

    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    List<Activity> findByCodeIgnoreCaseAndNameContainingIgnoreCaseOrderByCodeAsc(String code, String name);

    @Override
    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    Page<Activity> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    Page<Activity> findByCodeIgnoreCase(
            String code,
            Pageable pageable);

    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    Page<Activity> findByNameContainingIgnoreCase(
            String name,
            Pageable pageable);

    @EntityGraph(attributePaths = {"processNode", "processNode.parent"})
    Page<Activity> findByCodeIgnoreCaseAndNameContainingIgnoreCase(
            String code,
            String name,
            Pageable pageable);
}
