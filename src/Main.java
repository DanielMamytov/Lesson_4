import java.util.Random;

public class Main {
    public static int bossHealth = 1000;
    public static int bossDamage = 50;
    public static String bossDefence;

    public static int[] heroesHealth = {290, 270, 250};
    public static int[] heroesDamage = {20, 20, 10};
    public static String[] heroesAttackType = {"Физический тип", "Магический тип", "Кинетический тип"};

    public static int roundNumber;

    public static void main(String[] args) {
        printStatistics();

        while (!isGameOver()){
            playRound();
        }
    }

    public static void playRound(){
        roundNumber++;
        chooseBossDefence();
        bossAttack();
        heroesAttack();
        printStatistics();
    }

    public static void printStatistics() {
        System.out.println("РАУНД " + roundNumber + " ----------------");

        System.out.println("Здоровье босса: " + bossHealth + " Урон: " + bossDamage + " защита: " + (bossDefence == null ? "Нету защиты": bossDefence));

        for (int i = 0; i < heroesHealth.length; i++) {
            System.out.println(heroesAttackType[i] + "|" + " Здроровье: " + heroesHealth[i] + "|" + " Урон: " + heroesDamage[i]);
        }
    }

    public static void bossAttack(){
        for (int i = 0; i < heroesHealth.length; i++) {
            if (heroesHealth[i] > 0){
                heroesHealth[i] = heroesHealth[i] - bossDamage;

                if (heroesHealth[i] < 0){
                    heroesHealth[i] = 0;
                }
            }
        }
    }

    public static void heroesAttack(){
        for (int i = 0; i < heroesDamage.length; i++) {
            if (heroesHealth[i] >0 && bossHealth > 0){
                int damage = heroesDamage[i];

                if (heroesAttackType[i] == bossDefence){
                    Random random = new Random();
                    damage = heroesDamage[i] * random.nextInt(2,11);
                    System.out.println("Критический урон: " + damage + " Умножилось на - " + (damage/heroesDamage[i]) + " для " +heroesAttackType[i]);
                }

                bossHealth = bossHealth - damage;


                if (bossHealth < 0){
                    bossHealth = 0;
                }
            }
        }
    }

    public static void chooseBossDefence(){
        Random random = new Random();
        int randomIndex = random.nextInt(heroesAttackType.length);
        bossDefence = heroesAttackType[randomIndex];
        System.out.println("Босс получил способность - " + bossDefence);
    }

    public static boolean isGameOver(){
        if (bossHealth <= 0){
            System.out.println("Герои победили!!");
            return true;
        }

        boolean allHeroesDead = true;

        for (int i = 0; i < heroesHealth.length; i++) {
            if (heroesHealth[i] > 0){
                allHeroesDead = false;
                break;
            }
        }

        if (allHeroesDead){
            System.out.println("Босс победил!!");
            return true;
        }

        return false;
    }

}