package creational;
//step by step procedure for obj creation

class House {
    String walls;
    String roof;

    void show() {
        System.out.println("House with " + walls + " and " + roof);
    }
}


class HouseBuilder {
    private House house = new House();

    public HouseBuilder buildWalls(String walls) {
        house.walls = walls;
        return this;
    }

    public HouseBuilder buildRoof(String roof) {
        house.roof = roof;
        return this;
    }

    public House build() {
        return house;
    }
}


public class builder_method {
    public static void main(String[] args) {
        House house = new HouseBuilder()
                .buildWalls("Brick Walls")
                .buildRoof("Concrete Roof")
                .build();

        house.show();
    }
}