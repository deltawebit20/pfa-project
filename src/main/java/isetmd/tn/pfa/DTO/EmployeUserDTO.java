package isetmd.tn.pfa.DTO;

import isetmd.tn.pfa.Entity.User;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeUserDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String gmail;
    private String telephone;
    private LocalDate dateInscription;
    private String statut;

    public EmployeUserDTO(User user) {
        this.id = user.getId();
        this.nom = user.getLastName();
        this.prenom = user.getFirstName();
        this.gmail = user.getEmail();
        this.telephone = user.getTel();
        this.dateInscription = user.getDateInscription();
        this.statut = user.getStatut();
    }
}
