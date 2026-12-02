package echoid.classcraft.data.classification;

public class Race {
    private String name;
    private String def;

    // effects
    // Attribute difference

    public Race(String name, String def) {
        this.name = name;
        this.def = def;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDef() {
        return def;
    }

    public void setDef(String def) {
        this.def = def;
    }

    // TU AR DAGEZAREBAT SUBRACES DAAMATET
}
