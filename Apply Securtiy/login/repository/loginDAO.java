package eg.com.allianz.login.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import eg.com.allianz.login.model.AuthorizedUser;
import eg.com.allianz.login.model.UserProfile;

@Component
public class loginDAO {

	@Autowired
	@Qualifier("jdbcTemplate1")
	private JdbcTemplate jdbcTemplateLife;

	public UserProfile ValidateLogin(String UserName, String password) {

		String sql = "SELECT *  FROM TABLE(CUSTOMER_PORTAL_PKG.VALIDATE_LOGIN ('" + UserName + "','" + password + "'))";
		try {
			UserProfile UserProfile = jdbcTemplateLife.queryForObject(sql,
					BeanPropertyRowMapper.newInstance(UserProfile.class));

			if (UserProfile != null) {

				return UserProfile;
			}
		} catch (EmptyResultDataAccessException e) {
			e.printStackTrace();
		}
		return null;
	}
//
//	public String CheckUserAuthorization(String UserName) {
//		System.out.println(" Enter   CheckUserAuthorization  >>>>>>>>>> ");
//		
//		String SQL = "SELECT   TOOLKIT.decrypt (USER_PASSWORD) FROM   CUSTOMER.PRT_USER_PROFILE P  WHERE   p.USER_ID = '"+ UserName + "'";	
//		String pass = jdbcTemplateLife.queryForObject(SQL, String.class);
//		System.out.println(" Password   CheckUserAuthorization   "+ pass);
//	
//		if (pass != null) {
//			return pass;
////			AuthorizedUser user = new AuthorizedUser();
////			user.setPassword(pass);
////			user.setUserId(UserName);
////			
//		} else
//			return null;
//	}

	public AuthorizedUser CheckUserAuthorization(String UserName) {
		/// System.out.println(" Enter CheckUserAuthorization >>>>>>>>>> ");

		String SQL = "SELECT   TOOLKIT.decrypt (USER_PASSWORD) FROM   CUSTOMER.PRT_USER_PROFILE P  WHERE   p.USER_ID = '"
				+ UserName + "'";
		String pass = jdbcTemplateLife.queryForObject(SQL, String.class);
		// System.out.println(" Password CheckUserAuthorization "+ pass);

		if (pass != null) {
			// return pass;
			AuthorizedUser user = new AuthorizedUser();
			user.setPassword(pass);
			user.setUserId(UserName);
			return user;
		} else
			return null;
	}
}
