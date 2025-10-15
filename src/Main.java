import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Класс\t\t|  Здоровье за уровень  |  Начальное оружие  |  Бонус на 1 уровне  |  Бонус на 2 уровне   |  Бонус на 3 уроане");

        System.out.println("-------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("Разбойник\t|\t\t    4\t\t\t|    \tКинжал\t     |  Cкрытая атака:\t   |\tЛовкость +1\t      |  Яд:");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |  +1 к урону если    |\t\t\t          |  Наносит дополнительные +1");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |  ловкость персонажа |\t\t\t          |  урона на втором ходу, ");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |  выше ловкости цели |\t\t\t          |  +2 на третьем и так далее. ");

        System.out.println("-------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("Воин     \t|\t\t    5\t\t\t|    \t  Меч \t     |  Порыв к действию:  |   Щит:               |  Сила +1");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     | В первый ход наносит|   -3 к получаемому   |");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |     двойной урон    | урону если сила пер- |");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |       оружием       |   сонажа выше cилы   |");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |                     |      атакующего      |");

        System.out.println("-------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("Варвар   \t|\t\t    6\t\t\t|    \tДубина\t     |       Ярость:       |   Каменная кожа:     |  Выносливость +1");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |+2 к урону в первые 3|   Получаемый урон    |");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |хода,потом -1 к урону|снижается на значение |");
        System.out.println("         \t|\t\t     \t\t\t|    \t      \t     |       оружием       |     выносливости     |");

        System.out.println("-------------------------------------------------------------------------------------------------------------------------------");

        System.out.println("Выбери своего бойца: \n1.Разбойник\n2.Воин\n3.Варвар");
        System.out.print("Ваш выбор(1-3): ");
        Scanner scanner = new Scanner(System.in);
        int choose = 0;
        try {
            choose = scanner.nextInt();
        }catch (InputMismatchException e){
            System.out.println("ОШИБКА! ВЫ ВВЕЛИ НЕ ЧИСЛО");
            return;
        }

        while (choose<1 || choose>3){
            System.out.print("Число должно быть от 1 до 3(включительно).\nВаш выбор(1-3): ");
            choose = scanner.nextInt();
        }
        character charac;
        switch (choose){
            case(1):
                charac = new character("Разбойник");
                break;
            case(2):
                charac = new character("Воин");
                break;
            case(3):
                charac = new character("Варвар");
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + choose);
        }
        System.out.println("\nВы выбрали " + charac.getClassName()+ "a.\nВаши главные хараткеристики:\nУровень - "+ charac.getLevel() +"\nЗдоровье - "+
                charac.getHealth() + "\nУрон - " + charac.getDamage() + "(3 - сила, 3 - "+ charac.getWeapon() +"\nСила - " + charac.getPower() + "\nВыносливость - " + charac.getEndurance() +
                "\nЛовкость - " + charac.getDexterity());
        System.out.println("\nЧтобы найти противника нажми Enter.");
        scanner.nextLine();

    }
}