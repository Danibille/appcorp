package to.output;

import model.Usuario;

public class UsuarioTOoutput {
    private String email;
    private String senha;
    private boolean ativo;
    private String papel;

    public UsuarioTOoutput(Usuario usuario) {
        this.email = usuario.getEmail();
        this.senha = usuario.getSenha();
        this.ativo = usuario.isAtivo();
        this.papel = usuario.getPapel();
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public String getPapel() {
        return papel;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void setPapel(String papel) {
        this.papel = papel;
    }
}
