package ar.uba.fi.cb100.clases.a2026.c02.s03.zoo.animales;

public class Gallina extends Animal {
    private static final String ESPECIE = "Gallina";
    private static final boolean ES_CARNIVORO = false;
    private static final int DESGASTE_DIARIO = 7;

    public Gallina(String nombre, double peso, double pesoOptimo) {
        super(nombre, peso, pesoOptimo);
    }

    @Override
    public String especie() {
        return ESPECIE;
    }

    @Override
    public boolean esCarnivoro() {
        return ES_CARNIVORO;
    }

    @Override
    protected int desgasteDiario() {
        return DESGASTE_DIARIO;
    }
}
