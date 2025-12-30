package model;

public class UserRequest {
	private String name;
	private Integer age;
	
	public String getName() {
		return name !=null ? name : "Guest";
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age !=null ? age : 18;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	
}
