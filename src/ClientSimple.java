import java.util.Objects;

final class ClientSimple {
    final private String nom;
    final private String codePostal;

    public ClientSimple(String nom, String codePostal) {
        if (nom == null || nom.isEmpty() ) {
            throw new IllegalArgumentException("nom non valide");
        }

        if (codePostal == null || !(codePostal.matches("[0-9]{5}"))) {
            throw new IllegalArgumentException("Code non valide");
        }
      this.nom = nom;
      this.codePostal = codePostal;
    }

    public String getNom() {
        return nom;
    }

    public String getCodePostal() {
        return codePostal;
    }

    @Override
    public String toString() {
        return "ClientSimple{" +
                "nom='" + nom + '\'' +
                ", codePostal='" + codePostal + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ClientSimple that = (ClientSimple) o;
        return Objects.equals(nom, that.nom) && Objects.equals(codePostal, that.codePostal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom, codePostal);
    }
}
