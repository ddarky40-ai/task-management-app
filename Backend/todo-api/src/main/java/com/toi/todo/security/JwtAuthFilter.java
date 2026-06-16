package com.toi.todo.security;

import com.toi.todo.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

// OncePerRequestFilter = ce filtre s'execute exactement une fois par requete HTTP
// C'est l'equivalent d'un middleware dans Django ou Laravel
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Autowired
    public JwtAuthFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // Recupere le header Authorization de la requete
        // Ex: "Bearer eyJhbGciOiJIUzI1NiJ9..."
        String authHeader = request.getHeader("Authorization");

        // Si pas de header ou ne commence pas par "Bearer ", on laisse passer
        // La requete sera bloquee plus loin par Spring Security si la route est protegee
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extrait le token en enlevant le prefixe "Bearer "
        String token = authHeader.substring(7);

        // Verifie que le token est valide puis authentifie l'utilisateur
        if (jwtService.isTokenValid(token)) {
            String email = jwtService.extractEmail(token);

            // Verifie que l'utilisateur existe toujours en BDD
            userRepository.findByEmail(email).ifPresent(user -> {

                // Cree un objet d'authentification Spring Security
                // C'est comme dire "cet utilisateur est connecte"
                // List.of() = pas de roles pour l'instant, on les ajoutera plus tard
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                user, null, List.of()
                        );

                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                // Enregistre l'authentification dans le contexte de la requete courante
                // Spring Security sait maintenant qui fait la requete
                SecurityContextHolder.getContext().setAuthentication(authToken);
            });
        }

        // Passe la requete au filtre suivant (ou au controller si c'est le dernier filtre)
        filterChain.doFilter(request, response);
    }
}