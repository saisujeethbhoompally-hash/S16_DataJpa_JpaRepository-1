package src.main.java.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user_dtls")
public class UserEntity {
	
	@Id
	@Column(name="user_id")
	private int userID;
	
	@Column(name="user_name")
	private String name;
	
	@Column(name="user_age")
	private int age;
	
	@Column(name="user_gender")
	private String gender;
	
	@Column(name="user_phone_number")
	private long phoneNumber;
	
	
	public int getUserID() {
		return userID;
	}
	public void setUserID(int userID) {
		this.userID=userID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public long getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	@Override
	public String toString() {
		return "UserEntity [userID=" + userID + ", name=" + name + ", age=" + age + ", gender=" + gender
				+ ", phoneNumber=" + phoneNumber + "]";
	}
	
	
}
