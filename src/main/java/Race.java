public class Race {
    String name="";
    int distance=0;
    void theBestCar(Car car){
        if(car.speed*24>distance){
            name=car.name;
            distance=car.speed*24;
        }
    }
}
