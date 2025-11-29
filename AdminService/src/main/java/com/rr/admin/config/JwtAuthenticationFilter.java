package com.rr.admin.config;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import com.rr.admin.model.User;
import com.rr.admin.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

	private final JwtUtil jwtUtil;
	private final UserRepository userRepository;
	private final List<String> publicUrls;
	private final AntPathMatcher pathMatcher = new AntPathMatcher();

	// Attribute key constants
	public static final String AUTHORIZEDUSER = "AuthorizedUser";
	public static final String USERID = "userId";

	public JwtAuthenticationFilter(JwtUtil jwtUtil, UserRepository userRepository, List<String> publicUrls) {
		this.jwtUtil = jwtUtil;
		this.userRepository = userRepository;
		this.publicUrls = publicUrls;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String path = request.getRequestURI();
		String method = request.getMethod();
		logger.info("➡️ Incoming request: [{}] {}", method, path);

		// ✅ Skip JWT validation for public URLs
		for (String pattern : publicUrls) {
			if (pathMatcher.match(pattern, path)) {
				logger.info("🟢 Public endpoint accessed: {}", path);
				filterChain.doFilter(request, response);
				return;
			}
		}

		final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			logger.warn("🚫 Missing or invalid Authorization header for {}", path);
			sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header");
			return;
		}

		final String token = authHeader.substring(7);

		// ✅ Validate token
		if (!jwtUtil.validateToken(token)) {
			logger.warn("❌ Invalid or expired token for request: {}", path);
			sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
			return;
		}

		String username = jwtUtil.getUsernameFromToken(token);
		logger.info("🔑 Token validated successfully for user: {}", username);

		// ✅ Fetch actual user from DB
		User user = userRepository.findByEmail(username);

		if (user == null) {
			logger.error("❌ User not found in DB for username: {}", username);
			sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "User not found");
			return;
		}

		// ✅ Set user in request attributes (your requirement)
		request.setAttribute(AUTHORIZEDUSER, user);
		request.setAttribute(USERID, user.getUserId());
		logger.info("📦 Added AUTHORIZEDUSER and USERID in request attributes for user: {}", user.getUserId());

		UserDetails userDetails = loadUserByUsername(username);

		UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null,
				userDetails.getAuthorities());
		SecurityContextHolder.getContext().setAuthentication(authentication);

		logger.info("✅ Authentication set in SecurityContext for user: {}", username);

		filterChain.doFilter(request, response);

		logger.info("🏁 Completed request: [{}] {}", method, path);
	}

	private UserDetails loadUserByUsername(String username) {
		// Since token is already validated, we can directly build the user object
		return new org.springframework.security.core.userdetails.User(username, "", // no password needed here
				Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));
	}

	private void sendErrorResponse(HttpServletResponse response, int statusCode, String message) throws IOException {
		response.setStatus(statusCode);
		response.setContentType("application/json");
		response.getWriter().write("{\"error\": \"" + message + "\"}");
		logger.error("❗ Error response sent: [{}] {}", statusCode, message);
	}
}
