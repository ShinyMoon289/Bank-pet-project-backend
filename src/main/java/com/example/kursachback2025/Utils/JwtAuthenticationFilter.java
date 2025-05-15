package com.example.kursachback2025.Utils;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.lang.NonNull;
import org.springframework.lang.NonNullApi;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	private final JWTUtils jwtUtils;
	private final UserDetailsService userDetailsService;

	public JwtAuthenticationFilter(JWTUtils utils, UserDetailsService userDetailsService){
		this.jwtUtils=utils;
		this.userDetailsService=userDetailsService;

	}

	@Override
	protected void doFilterInternal
			( @NonNull HttpServletRequest request,
			  @NonNull HttpServletResponse response,
			   @NonNull FilterChain filterChain)
			throws ServletException, IOException
	{

		String authHeader = request.getHeader("Authorization");
		System.out.println(authHeader);
		String userName;
		if(authHeader==null){
			filterChain.doFilter(request,response);
			return;
		}


		userName= jwtUtils.extractUsername(authHeader);

		if(userName!=null && SecurityContextHolder.getContext().getAuthentication()==null){

			UserDetails userDetails=this.userDetailsService.loadUserByUsername(userName);
			if(jwtUtils.isTokenValid(authHeader, userDetails)){
				UsernamePasswordAuthenticationToken authToken =
						new UsernamePasswordAuthenticationToken(
								userDetails,null,userDetails.getAuthorities()
						);
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authToken);
			}
			filterChain.doFilter(request,response);
		}

	}

	private String getJwtFromRequest(HttpServletRequest request){
		return request.getHeader("Authentication");
	}
}
