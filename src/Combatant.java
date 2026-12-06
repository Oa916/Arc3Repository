public abstract class Combatant {
    private String type;
    private String species;
    private String name;
    private int toughness;
    private int wounds;
    private String weapon;
    private int weaponStrength;

    public Combatant(String type, String name, int toughness, int wounds, String weapon, int weaponStrength, String species) {
        this.type = type;
        this.species = species;
        this.name = name;
        this.toughness = toughness;
        this.wounds = wounds;
        this.weapon = weapon;
        this.weaponStrength = weaponStrength;
    }

    public String getType() { return type; }
    public String getName() { return name; }
    public int getToughness() { return toughness; }
    public int getWounds() { return wounds; }
    public String getWeapon() { return weapon; }
    public int getWeaponStrength() { return weaponStrength; }
    public String getSpecies() { return species; }

    public abstract void Attack(Combatant target);

    public interface MeleeAttack {
        void UseSpecialMelee(Combatant target);
    }

    @Override
    public String toString() {
        return "TYPE: " + type + " Name: " + name + " Toughness: " + toughness + " Wounds: " + wounds + " Weapon: " + weapon + " Weapon Strength: " + weaponStrength + " Species: " + species;
    }

    public String toCsv() {
        return this.getClass().getSimpleName() + "," + getName() + "," + getToughness() + "," + getWounds() + "," + getWeapon() + "," + getWeaponStrength() + "," + getSpecies();
    }
}