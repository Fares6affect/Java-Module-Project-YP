import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        ArrayList<Car> arrayCar= new ArrayList<>(3);
        Race race = new Race();
        for(int i=0;i<3;i++){
            String name="";
            System.out.println("— Введите название машины №"+(i+1)+":");
            while (true){
                name = scanner.nextLine();
                if(name != null && !name.trim().isEmpty())
                    break;
                System.out.println("— Введена пустая строка");
                System.out.println("— Введите название машины №"+(i+1)+":");
            }
            int speed;
            while(true) {
                System.out.println("— Введите скорость машины №"+(i+1)+":");
                while (!scanner.hasNextInt()) {
                    scanner.next();
                    System.out.println("— Недопустимые данные");
                    System.out.println("— Введите скорость машины №"+(i+1)+":");
                }
                speed = scanner.nextInt();
                scanner.nextLine();
                if(speed>=0&&speed<=250)
                    break;
                System.out.println("— Неправильная скорость ");
            }
            arrayCar.add(new Car(name,speed));
            race.theBestCar(new Car(name,speed));
        }
        System.out.println("Самая быстрая машина: "+race.name);
    }
}