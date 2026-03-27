package edu.infosys.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import edu.infosys.bean.LostfoundUser;

public interface LostfoundUserRepository extends JpaRepository<LostfoundUser,String> {

	
	@Query("SELECT a from LostfoundUser a where a.role='student'")
	public List<LostfoundUser> getAllStudents();
	
	
}
