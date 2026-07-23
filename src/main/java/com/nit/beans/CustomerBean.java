package com.nit.beans;

public class CustomerBean {
		private String username;
	    private String password;
	    private String fname;
	    private String lname;
	    private String address;
	    private String email;
	    private String mobile;
		public CustomerBean() {
			super();
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getFname() {
			return fname;
		}
		public void setFname(String fname) {
			this.fname = fname;
		}
		public String getLname() {
			return lname;
		}
		public void setLname(String lname) {
			this.lname = lname;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getMobile() {
			return mobile;
		}
		public void setMobile(String mobile) {
			this.mobile = mobile;
		}
		@Override
		public String toString() {
			return "CustomerBean [username=" + username + ", password=" + password + ", fname=" + fname + ", lname="
					+ lname + ", address=" + address + ", email=" + email + ", mobile=" + mobile + "]";
		}
	    
	    
}
