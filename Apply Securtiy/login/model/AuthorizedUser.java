package eg.com.allianz.login.model;

public class AuthorizedUser {
	
	
	
  public String getUserId() {
		return UserId;
	}
	public void setUserId(String userId) {
		UserId = userId;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		Password = password;
	}
private String UserId ;
 private String Password;
}
