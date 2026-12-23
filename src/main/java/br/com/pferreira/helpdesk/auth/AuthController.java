package br.com.pferreira.helpdesk.auth;

import br.com.pferreira.helpdesk.usuario.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;
import java.time.Instant;

/**
 * @author Pedro Ferreira
 */

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final UsuarioRepository usuarioRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtEncoder jwtEncoder;

  public AuthController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtEncoder jwtEncoder){
    this.usuarioRepository = usuarioRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtEncoder = jwtEncoder;
  }

  @PostMapping("/login")
  public TokenResponse login(@Valid @RequestBody LoginRequest loginRequest){
    var usuario = usuarioRepository.findByEmail(loginRequest.email())
            .filter(u -> passwordEncoder.matches(loginRequest.senha(), u.getSenhaHash()))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));

    var agora = Instant.now();
    var claims = JwtClaimsSet.builder()
            .subject(usuario.getEmail())
            .claim("papel", usuario.getPapel())
            .issuedAt(agora)
            .expiresAt(agora.plus(Duration.ofHours(1)))
            .build();
    var header = JwsHeader.with(MacAlgorithm.HS256).build();

    return new TokenResponse(
            jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue()
    );
  }
}
