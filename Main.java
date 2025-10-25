public class Main {
    public static void main(String[] args) {
        // Создаём массив машин
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Серебристый", 25000.0, "А123БВ77"),
            new Car(2, "BMW", "X5", 2018, "Чёрный", 45000.0, "Б456CD77"),
            new Car(3, "Toyota", "Corolla", 2022, "Белый", 22000.0, "В789ЕЖ77"),
            new Car(4, "Audi", "A4", 2019, "Красный", 35000.0, "Г012ИК77")
        };

        // Тестируем метод getCarByBrend
        System.out.println("Машины марки 'Toyota':");
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        for (Car car : toyotaCars) {
            System.out.println("ID: " + car.getId() + ", Марка: " + car.getMarka() + ", Модель: " + car.getModel());
        }

        System.out.println("\nМашины марки 'Mercedes' (не должно быть):");
        Car[] mercedesCars = getCarByBrend(cars, "Mercedes");
        if (mercedesCars.length == 0) {
            System.out.println("Нет машин этой марки.");
        } else {
            for (Car car : mercedesCars) {
                System.out.println("ID: " + car.getId() + ", Марка: " + car.getMarka());
            }
        }
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        if (cars == null || cars.length == 0) {
            return new Car[0];
        }

        int count = 0;
        for (Car car : cars) {
            if (car.getMarka().equals(brend)) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;

        for (Car car : cars) {
            if (car.getMarka().equals(brend)) {
                result[index++] = car;
            }
        }

        return result;
    }
}
