package eg.com.allianz.login.model;

import java.sql.Date;

public class UserProfile {
	

	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	

	public Number getPartId() {
		return partId;
	}
	public void setPartId(Number partId) {
		this.partId = partId;
	}
	
	public String getIsActiveYn() {
		return isActiveYn;
	}
	public void setIsActiveYn(String isActiveYn) {
		this.isActiveYn = isActiveYn;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	private String userId;

  
    private Number partId;
 
    private String isActiveYn;
    private String userEmail;

    private String userName;
    private String customerName;
	private String customerNameAr;
    private String token;
  
    public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerNameAr() {
		return customerNameAr;
	}
	public void setCustomerNameAr(String customerNameAr) {
		this.customerNameAr = customerNameAr;
	}

	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
}
