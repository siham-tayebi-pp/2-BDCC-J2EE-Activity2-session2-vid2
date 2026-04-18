package net.tayebi.jpa_enset.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
//entite JPA hna darori Id ett entity

@Entity
//pour utiliser Lombok
//Lombok  bib qui reduit le code repetitif
// Data  c annotation qui genenre ts ce qui necessaire pour une classe
@Data  @AllArgsConstructor @NoArgsConstructor @Getter @Setter
@Table(name="USERS")
public class User {
    @Id
    private String userId;
//    @Column(unique=true,length = 20,name="USER_NAME")
    private String username;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // pour ne pas le crasher ni le lire que ecrire
    private String password;
    //attributs users de User
    //par defaut c lazy ms eager cad a chaue fois je le demande de charger un user il va automatiquement charger les roles de ce user
    // qund eager darori initialiser ca avec arraylist pour eviter null pinter exception qund on veut associer un  role a un user
    @ManyToMany(mappedBy = "users", fetch = FetchType.EAGER)
    @ToString.Exclude
    //pour serialisaion json ou bien pour affciehr en format json
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<Role> roles=new ArrayList<>();

}
