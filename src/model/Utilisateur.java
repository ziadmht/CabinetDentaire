package model;
import java.util.ArrayList;
import java.util.List;
public class Utilisateur extends BaseEntity{
    //Attributs
    protected String nom;
    protected String email;
    protected String password;
    protected List<Role> roles;
    //constructeur par defaut
    public Utilisateur() {
        this.roles=new ArrayList<>();
    }
    //constructeur avec parametre
    public Utilisateur(String nom, String email, String password) {
        this.nom=nom;
        this.email=email;
        this.password=password;
        this.roles=new ArrayList<>();
    }
    // Getters et Setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        //  Protection comme dans Role
        this.roles = (roles != null) ? new ArrayList<>(roles) : new ArrayList<>();
    }
    //ajouter role
    public void addRole(Role role){
        if(this.roles==null){
            this.roles=new ArrayList<>();
        }
        this.roles.add(role);
    }
    // Vérifier si l'utilisateur a un privilège (parmi tous ses rôles)
    public boolean hasPrivilege(String privilege) {
        if (roles == null) return false;
        return roles.stream().anyMatch(role -> role.hasPrivilege(privilege));
    }
    @Override
    //Parcourt la liste (stream())
    //Récupère le libelle de chaque Role
    //Transforme en liste → [Admin, User, ...]
    //Sinon :
    //Affiche "[]"
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                ", roles=" + (roles != null ? roles.stream().map(Role::getLibelle).toList() : "[]") +
                ", dateCreation=" + dateCreation +
                ", creePar='" + creePar + '\'' +
                '}';
    }
}
