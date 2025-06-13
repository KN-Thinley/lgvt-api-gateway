package com.lgvt.api_gateway.config;

import org.springframework.util.AntPathMatcher;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Predicate;

@Service
public class RouterValidator {

        private static final List<String> openEndpoints = List.of(
                        "/api/auth/voter/register", "/api/auth/voter/login",
                        "/api/auth/verify-login-otp", "/api/auth/voter/verify-otp",
                        "/api/auth/forgot-password", "/api/auth/verify-forgot-password-otp",
                        "/api/auth/resent-otp", "/api/auth/user/login", "/api/auth/reset-password",
                        "/api/auth/super-admin/invitation/verify", "/api/auth/super-user/register",
                        "/api/auth/super-admin/invitation/register", "/hello",
                        "/api/auth/exists/**", "/api/auth/userexists/**", "/api/voting/exists/**",
                        "/api/voting/active", "/api/ballot/exists/{id}", "/api/ballot/voter/{voterId}/status",
                        "/api/ballot/voter/{voterId}/election/{electionId}/exists", "/api/voting/evm-votes/**",
                        "/api/candidates/election/{electionId}/location", "/api/voting/vote/**", "/api/voting/demographics/**");

        private final AntPathMatcher pathMatcher = new AntPathMatcher();

        public Predicate<ServerHttpRequest> isSecured = request -> openEndpoints.stream()
                        .noneMatch(uri -> pathMatcher.match(uri, request.getURI().getPath()));
}
