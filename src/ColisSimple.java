import java.util.Objects;

public class ColisSimple {
    private String ref;
    private double poids;
    private ClientSimple client;

    public ColisSimple(String ref, double poids, ClientSimple client) {
        if(ref == null || ref.isEmpty()) {
            throw new IllegalArgumentException("Reference pas valide");
        }

        if(poids < 0 || poids > Colis.POID_MAX) {
            throw new IllegalArgumentException("Poids invalide");
        }

        if(client == null) {
            throw new IllegalArgumentException("Client pas valide");
        }

        this.ref = ref;
        this.poids = poids;
        this.client = client;
    }

    public String getRef() {
        return ref;
    }

    public double getPoids() {
        return poids;
    }

    public ClientSimple getClient() {
        return client;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public void setClient(ClientSimple client) {
        this.client = client;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ColisSimple that = (ColisSimple) o;
        return Objects.equals(ref, that.ref) && Objects.equals(client, that.client);
    }

    @Override
    public String toString() {
        return "ColisSimple{" +
                "ref='" + ref + '\'' +
                ", poids=" + poids +
                ", client=" + client +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(ref, client);
    }
}
