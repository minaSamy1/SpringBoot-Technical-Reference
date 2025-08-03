package eg.com.allianz.login.Controller;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import eg.com.allianz.security.models.UserAuthRequest;
import eg.com.allianz.security.models.UserAuthResponse;
import eg.com.allianz.security.services.AppUserDetailsService;
import eg.com.allianz.security.utils.JWTUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import eg.com.allianz.security.controllers.AuthenticationController;
import eg.com.allianz.security.models.UserAuthRequest;
import eg.com.allianz.security.models.UserAuthResponse;
import eg.com.allianz.security.services.AppUserDetailsService;
import eg.com.allianz.security.utils.JWTUtil;
import eg.com.allianz.login.model.UserProfile;
import eg.com.allianz.login.repository.loginDAO;
import eg.com.allianz.profile.model.FullCutomerData;
import eg.com.allianz.respones.CustomerProfileResponse;
import eg.com.allianz.respones.LoginResponse;

@RestController
@RequestMapping(value = "/login")
public class LoginServices {

	@Autowired
	private LoginResponse response;

	@Autowired
	private loginDAO loginRepo;
//	@Autowired
//	AuthenticationManager authenticationManager;

	@Autowired
	JWTUtil jwtUtil;

	@Autowired
	AppUserDetailsService appUserDetailsService;

//	@Autowired
//	UserAuthRequest userAuthRequest;
//	
	@Autowired
	AuthenticationManager authenticationManager;
	


	
	@GetMapping(value = "/test")
	public String Test(String x , String Y ) throws Exception {

		System.out.print(" TOOKEN >>>>>>>>>>>>>>> inasasa");
		 String Tooken =null;
		UserProfile UserProfile = loginRepo.ValidateLogin(x, Y);
		System.out.print(" 22222222");
		if (UserProfile != null) {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken("Allianz",
					"AllianzDT*"));
			System.out.println(" userAuthRequest 22222 ");
			// 2 - get authorized user details
			final UserDetails userDetails = appUserDetailsService.loadUserByUsername(x);
			
			System.out.println(" userAuthRequest 44444");
			// 3 - generate token using JWTUtil.java
			final String JWT_TOKEN = jwtUtil.generateJWTToken(userDetails);
			System.out.println(" userAuthRequest 555 "+JWT_TOKEN);
			Tooken=JWT_TOKEN;
			System.out.print(" 333333333333333333333333333333333");
			response.setStatus(0);
			response.setMessage("get login user Data");
			response.setUserProfile(UserProfile);
		}
		return Tooken;
	}
	
	@PostMapping
	(value = "/UserLogin")
//	@GetMapping(value = "/UserLogin")
	public LoginResponse Login (String UserName , String password) throws Exception {
		
		UserProfile UserProfile = loginRepo.ValidateLogin(UserName, password);
		System.out.print(" Password UserLogin "+password);
		if (UserProfile != null) {
			
			// incase user have account but not active
			if(UserProfile.getIsActiveYn().equalsIgnoreCase("N"))
			{
				response.setStatus(403);
				response.setMessage("Deactivated user");
				response.setUserProfile(null);
				return response;
			}
			// userlogin normally so will generate tooken
		   try {
			///System.out.print(" 222222222222222222222222222222");
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(UserName,
					password));
		} catch (BadCredentialsException e) {
			throw new Exception("Invalid Authentication", e);
		}
			//System.out.print(" 333333333333333333333333333333333");
			// 2 - get authorized user details
			final UserDetails userDetails = appUserDetailsService.loadUserByUsername(UserName);
			// 3 - generate token using JWTUtil.java
			final String JWT_TOKEN = jwtUtil.generateJWTToken(userDetails);
			UserProfile.setToken(JWT_TOKEN);
			response.setStatus(0);
			response.setMessage("Logged in successfully");
			response.setUserProfile(UserProfile);
		} 
		
		/// user not existing
		else {
			response.setStatus(401);
			response.setMessage("Invalid username or password");
			response.setUserProfile(null);
		}
		
		return response;
	}
}
