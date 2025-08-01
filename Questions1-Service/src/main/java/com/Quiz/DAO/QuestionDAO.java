package com.Quiz.DAO;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Quiz.model.Questions;

@Repository
public interface QuestionDAO extends JpaRepository<Questions, Integer> {
    List<Questions> findByLanguage(String language);

    @Query(value = "SELECT q.id FROM question q WHERE q.language = :language ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
    List<Integer> FindQuestionsByLanguage(@Param("language") String language, @Param("numQ") int numQ);
}
