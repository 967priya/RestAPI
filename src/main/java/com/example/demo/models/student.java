package com.example.demo.models;

public class student {
private int id;
private String name;
private String pinno;
private String email;
private String password ;
private boolean gender;
private String address;
private long mobile_no;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getPinno() {
	return pinno;
}
public void setPinno(String pinno) {
	this.pinno = pinno;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public boolean isGender() {
	return gender;
}
public void setGender(boolean gender) {
	this.gender = gender;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public long getMobile_no() {
	return mobile_no;
}
public void setMobile_no(long mobile_no) {
	this.mobile_no = mobile_no;
}
public student(int id, String name, String pinno, String email, String password, boolean gender, String address,
		long mobile_no) {
	super();
	this.id = id;
	this.name = name;
	this.pinno = pinno;
	this.email = email;
	this.password = password;
	this.gender = gender;
	this.address = address;
	this.mobile_no = mobile_no;
}
public student() {
	super();
	// TODO Auto-generated constructor stub
}

}
