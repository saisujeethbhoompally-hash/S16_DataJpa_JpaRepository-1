package src.main.java.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import src.main.java.entity.UserEntity;

public interface ICustomJPARepository extends JpaRepository<UserEntity,Integer>{
	
public List<UserEntity> findBygender(String gndr);

public List<UserEntity> findByAgeGreaterThan(int ag);

public List<UserEntity> findByPhoneNumberIn(long... phno);

 @Query(value="from UserEntity where gender=:gndr and age=:ag")
public List<UserEntity> retrieveDatabyGenderAndAge (String gndr,int ag);
}
