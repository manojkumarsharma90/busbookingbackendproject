package com.busbooking.dto;

public class PassengerDto {
	
	private String name;
	
	private Integer age;
	
	private Integer seatNo;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public Integer getSeatNo() {
		return seatNo;
	}

	public void setSeatNo(Integer seatNo) {
		this.seatNo = seatNo;
	}

	public PassengerDto() {
		super();
	}

	public PassengerDto(String name, Integer age, Integer seatNo) {
		super();
		this.name = name;
		this.age = age;
		this.seatNo = seatNo;
	}
	
	

}
