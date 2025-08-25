public class GitUsers {
    private String login;
    private int id;
    private int public_repos;

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public int getPublic_repos() {
        return public_repos;
    }

    @Override
    public String toString() {
        return "Usuario encontrado: " +
                "Login = " + login + '\'' +
                ", Numero ID  = " + id +
                ", Quantidade de repositorios = " + public_repos +
                "";
    }
}