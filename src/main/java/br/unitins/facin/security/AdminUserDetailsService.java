package br.unitins.facin.security;

import br.unitins.facin.model.Administrador;
import br.unitins.facin.model.Conta;
import br.unitins.facin.repository.AdministradorRepository;
import br.unitins.facin.repository.ContaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

/** Carrega o administrador (perfil ADMIN) ou o aluno com conta confirmada (perfil ALUNO). */
@Service
public class AdminUserDetailsService implements UserDetailsService {

    private final AdministradorRepository administradores;
    private final ContaRepository contas;

    public AdminUserDetailsService(AdministradorRepository administradores, ContaRepository contas) {
        this.administradores = administradores;
        this.contas = contas;
    }

    @Override
    public UserDetails loadUserByUsername(String usuario) throws UsernameNotFoundException {
        Optional<Administrador> admin = administradores.findByUsuario(usuario);
        if (admin.isPresent()) {
            return User.withUsername(admin.get().getUsuario())
                    .password(admin.get().getSenhaHash())
                    .roles("ADMIN")
                    .build();
        }

        Conta conta = contas.findByEmail(usuario.trim().toLowerCase())
                .filter(Conta::isVerificada)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return User.withUsername(conta.getEmail())
                .password(conta.getSenhaHash())
                .roles("ALUNO")
                .build();
    }
}
