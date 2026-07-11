package SourcePackages.Integradora;

// Esta clase permite mapear el Nombre de la categoría con su ID real de la base de datos dentro del JComboBox
public class ComboItem {
    private int id;
    private String value;

    public ComboItem(int id, String value) { this.id = id; this.value = value; }
    public int getId() { return id; }
    @Override
    public String toString() { return value; }
}