public class Main {
    public static void main(String[] args) {
        Administrador admin = new Administrador("Lucas", "lucas@email.com", "Basico");
        admin.setNivelAcesso("Avancado");
        admin.exibirDados();
    }
}
