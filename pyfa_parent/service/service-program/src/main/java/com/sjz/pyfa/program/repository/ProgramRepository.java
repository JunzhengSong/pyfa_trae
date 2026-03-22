package com.sjz.pyfa.program.repository;

import com.sjz.pyfa.model.program.Program;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/5 14:28
 */
@Repository
public interface ProgramRepository extends MongoRepository<Program,String> {

    Program getProgramByName(String name);

    Program getAllByName(String name);

    Program getProgramById(String id);

    Program deleteProgramById(String id);


}
