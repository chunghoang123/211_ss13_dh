package re.edu.hackathon.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import re.edu.hackathon.entity.Logistic;
@Repository

public interface LogisticRepository extends JpaRepository<Logistic,Long> {
    @Query("""
        select m from Logistic m
        where m.isDeleted = false
        and (
            lower(m.ten) like lower(concat('%', :keyword, '%'))
            
           
        )
    """)
    Page<Logistic> search(
            @Param("keyword") String keyword,
            Pageable pageable
    );
}
