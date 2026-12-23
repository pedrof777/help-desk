package br.com.pferreira.helpdesk.usuario;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author Pedro Ferreira
 */

@Entity
@Table(name = "usuarios")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Usuario {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String email;

  @Column(name = "senha_hash")
  private String senhaHash;

  private String papel;

  public Usuario(String email, String senhaHash, String papel){
    this.email = email;
    this.senhaHash = senhaHash;
    this.papel = papel;
  }
}
