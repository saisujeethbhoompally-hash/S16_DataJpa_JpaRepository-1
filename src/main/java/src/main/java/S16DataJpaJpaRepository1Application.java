package src.main.java;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import src.main.java.entity.UserEntity;
import src.main.java.repository.ICustomJPARepository;

@SpringBootApplication
public class S16DataJpaJpaRepository1Application {

    private final ICustomJPARepository ICustomJPARepository;

    S16DataJpaJpaRepository1Application(ICustomJPARepository ICustomJPARepository) {
        this.ICustomJPARepository = ICustomJPARepository;
    }

	public static void main(String[] args) {
		ConfigurableApplicationContext cac=SpringApplication.run(S16DataJpaJpaRepository1Application.class, args);
		
		ICustomJPARepository icjr=cac.getBean(ICustomJPARepository.class);
		
		UserEntity ue=new UserEntity();
		ue.setUserID(3);
		ue.setAge(36);
		ue.setGender("MALE");
		ue.setName("Bhoompally Padma Rao Sai Sujeeth Chary");
		ue.setPhoneNumber(9160009996l);
		
		// UserEntity uet=icjr.save(ue);
		// System.out.println(uet.toString() + " Single Record saving in save method");
		
		UserEntity ue1=new UserEntity();
		ue1.setUserID(4);
		ue1.setAge(33);
		ue1.setGender("FEMALE");
		ue1.setName("Bhoompally Pallavi");
		ue1.setPhoneNumber(9491844400l);
		
		UserEntity ue2=new UserEntity();
		ue2.setUserID(5);
		ue2.setAge(07);
		ue2.setGender("MALE");
		ue2.setName("Bhoompally Ayansh Chary");
		ue2.setPhoneNumber(9491844400l);
		
		UserEntity ue3=new UserEntity();
		ue3.setUserID(1);
		ue3.setAge(66);
		ue3.setGender("MALE");
		ue3.setName("Bhoompally Padma Rao");
		ue3.setPhoneNumber(9440880655l);
		
		UserEntity ue4=new UserEntity();
		ue4.setUserID(2);
		ue4.setAge(60);
		ue4.setGender("FEMALE");
		ue4.setName("Bhoompally Roopa Rani");
		ue4.setPhoneNumber(9490803655l);
		
		
		// List<UserEntity> lse1 =icjr.saveAll(Arrays.asList(ue,ue1,ue2,ue3,ue4));
		// lse1.forEach(UserEntity->{System.out.println(UserEntity + " multiple records saving using saveAll method ");});
		
		// Optional<UserEntity> opt=icjr.findById(2);
		// System.out.println(opt.toString()+" data retrieval using finfById method ");
		
		// List<UserEntity> lue2=icjr.findAllById(Arrays.asList(1,2));
		// for (UserEntity uet2:lue2) {
		//	System.out.println(uet2 + " Data Retrieval using findAllById method ");
		// }
		
		// List<UserEntity> lue3=icjr.findAll();
		// for (int i=0;i<lue3.size();i++) {
		//	System.out.println(lue3.get(i).toString()+ " data retrieval using findAll method ");
		// }
		
		// boolean b=icjr.existsById(6);
		// if(b)
		//	System.out.println(" Records not exists");
		// else
		//	System.out.println(" Records exists with count as "+icjr.count());
		
		// icjr.deleteById(3);
		// icjr.deleteAllById(Arrays.asList(4));
		// icjr.deleteAll();
		
		// icjr.delete(ue);
		// icjr.deleteAll(Arrays.asList(ue1,ue2));
		 
		// List<UserEntity> lsort=icjr.findAll(Sort.by("gender").descending());
		// lsort.forEach(UserEntity->{System.out.println(UserEntity.toString()+" Sorting recording in descending order using sort method ");});
		
		// List<UserEntity> lpr=icjr.findAll(PageRequest.of(0,2)).getContent();
		// lpr.forEach(UserEntity->{System.out.println(UserEntity.toString());});
		
		// UserEntity ue5=new UserEntity();
		// ue5.setGender("FEMALE");
		// Example<UserEntity> euet=Example.of(ue5);
		// List<UserEntity> let=icjr.findAll(euet);
		// for(UserEntity uet6:let) {
		//	System.out.println(let.toString());
		// }
		
		// List<UserEntity> lfg=icjr.findBygender("Male");
		// lfg.forEach(UserEntity->{System.out.println(UserEntity.toString()+ " find by Gender ");});
		
		// List<UserEntity> lfatg=icjr.findByAgeGreaterThan(35);
		// for(UserEntity uty:lfatg) {
		//	System.out.println(uty.toString());
		// }
		
		// List<UserEntity> lpc=icjr.findByPhoneNumberIn(9491844400l,9491844400l);
		// lpc.forEach(UserEntity->{System.out.println(UserEntity.toString());});
		
		List<UserEntity> lg=icjr.retrieveDatabyGenderAndAge("Male", 20);
		for(int i=0;i<lg.size();i++) {
			System.out.println(lg.toString());
		}
	}

}
