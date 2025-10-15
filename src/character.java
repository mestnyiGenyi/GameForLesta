
public class character {
    private final String className1;
    private int health;
    private String weapon;
    private String bonus1;
    private String bonus2;
    private String bonus3;
    private int power;
    private int dexterity;
    private int endurance;
    private int damage;
    private int level;
    private String[][] allWeapons = {{"Меч","3","Рубящий"},{"Дубина","3","Дробящий"},{"Кинжал","2","Колющий"},{"Топор","4","Рубящий"},{"Копье","3","Колющий"},{"Легендарный Меч","10","Рубящий"}};


    public character(String name){
        className1 = name;
        level = 1;
        power = (int) (Math.random()*3)+1;
        dexterity = (int) (Math.random()*3)+1;
        endurance = (int) (Math.random()*3)+1;
        switch (className1){
            case ("Разбойник"):
                health = 4 + endurance;
                damage = 2 + power;
                weapon = "Кинжал";
                bonus1 = "Скрытая атака";
                bonus2 = "Ловкость";
                bonus3 = "Яд";
                break;
            case ("Воин"):
                health = 5 + endurance;
                damage = 3 + power;
                weapon = "Мечь";
                bonus1 = "Порыв к действию";
                bonus2 = "Щит";
                bonus3 = "Сила";
                break;
            case ("Варвар"):
                health = 6 + endurance;
                damage = 3 + power;
                weapon = "Дубина";
                bonus1 = "Ярость";
                bonus2 = "Каменная кожа";
                bonus3 = "Выносливость";
                break;
        }

    }
    public String getClassName() {
        return className1;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getEndurance() {
        return endurance;
    }

    public void setEndurance(int endurance) {
        this.endurance = endurance;
    }

    public int getDexterity() {
        return dexterity;
    }

    public void setDexterity(int dexterity) {
        this.dexterity = dexterity;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public String getBonus3() {
        return bonus3;
    }

    public void setBonus3(String bonus3) {
        this.bonus3 = bonus3;
    }

    public String getBonus2() {
        return bonus2;
    }

    public void setBonus2(String bonus2) {
        this.bonus2 = bonus2;
    }

    public String getBonus1() {
        return bonus1;
    }

    public void setBonus1(String bonus1) {
        this.bonus1 = bonus1;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public String[][] getAllWeapons() {
        return allWeapons;
    }
}
