//package com.demshin.medpro.service;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import javax.transaction.Transactional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import com.demshin.medpro.entities.User;
//import com.demshin.medpro.entities.UserProfile;
//
//@Service("customUserDetailsService")
//@Transactional
//public class CustomUserDetailsService implements UserDetailsService {
//	@Autowired
//	private UserService userService;
//
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//////		User user = userService.findByUsername(username);
////		if (user == null) {
////			throw new UsernameNotFoundException("Username not found");
////		}
////		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
////				user.getState().equals("Active"), true, true, true, getGrantedAuthorities(user));
//	}
//
//	private List<GrantedAuthority> getGrantedAuthorities(User user) {
//		List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
//
//		for (UserProfile userProfile : user.getUserProfiles()) {
//
//			authorities.add(new SimpleGrantedAuthority("ROLE_" + userProfile.getType()));
//		}
//
//		return authorities;
//	}
//
//}
