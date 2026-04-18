//Depo1
package net.tayebi.jpa_enset.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Entity

//Annotation dta pour genenrer ts ce qui est necessaire
@Data
@NoArgsConstructor @AllArgsConstructor @Getter @Setter
public class Role  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;
    private String roleName;
    @Column(length=20,unique = true , name="Description")
    private String desc;// pour tester car c mot cle de sql
    @ManyToMany(fetch = FetchType.EAGER)
    //Many to many darori mapped by soit f role wla users
    @JoinTable(name="USERS_ROLES")  // nom de tab supplementaire sinn par defaut kikhtarha haka n9dro nssmiw hta les foreign key

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<User> users=new ArrayList<>();

}
