package eg.com.allianz.security.services;
import eg.com.allianz.login.model.AuthorizedUser;
import eg.com.allianz.login.repository.loginDAO;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;

//import eg.com.allianz.security.dal.repositories.UsersRepo;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@Service
public class AppUserDetailsService implements UserDetailsService {
	@Autowired
	private loginDAO loginRepo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
		  
		AuthorizedUser userAuthorized= loginRepo.CheckUserAuthorization(username);
		 if(userAuthorized !=null)
		 { 
			 System.out.print(" YES");
			return  new User(userAuthorized.getUserId(), userAuthorized.getPassword(), new ArrayList<>());
				
			 
		 }
		// eg.com.allianz.security.dal.entities.User user =
		// userrepo.getSpecificUser(username);
	///	return new User("mina.fayez@allianz.com.eg", "Mena123I*", new ArrayList<>());
		 else return  null; /// new User(username, userAuthorized, new ArrayList<>());
	}

}
