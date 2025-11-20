package com.mithun.StudyHaven.Security;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.mithun.StudyHaven.model.User;

public class UserPrincipal implements UserDetails{
	
private static final long serialVersionUID = 1L;

	
	private User user;

	public UserPrincipal(User user) {
this.user=user;
	}

//	@Override
//	public Collection<? extends GrantedAuthority> getAuthorities() {
//	
//		return Collections.singleton(new SimpleGrantedAuthority("USER"));
//	}
	
	
    public String getRole() {
        return user.getRole();
    }
    
    public User getUser() {
        return user;
    }
	
	
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority(user.getRole())); // Use the role from the user entity
    }
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        String role = user.getRole();
//        if (role == null || role.isEmpty()) {
//            throw new IllegalArgumentException("User role cannot be null or empty");
//        }
//        return Collections.singleton(new SimpleGrantedAuthority(role));
//    }

	@Override
	public String getPassword() {
		
		return user.getUserPassword();
	}

	@Override
	public String getUsername() {
	
		return user.getUserName();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;	}
	
	
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}
	

	@Override
	public boolean isEnabled() {
		return true;
	}


}
