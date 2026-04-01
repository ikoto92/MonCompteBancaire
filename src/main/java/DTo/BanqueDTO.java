package DTo;

import java.math.BigDecimal;

public class BanqueDTO {

    public static class CompteRequest {
        public String titulaire;
        public BigDecimal soldeInitial;
    }

    public static class MontantRequest {
        public BigDecimal montant;
    }

    public static class VirementRequest {
        public Long compteSourceId;
        public Long compteDestinationId;
        public BigDecimal montant;
    }
}