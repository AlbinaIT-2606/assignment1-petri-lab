public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 10);
        dish.add(new Microbe("Albina", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 90, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 40, 0.5));
        dish.add(new Microbe("Anna", "S.aureus", 60, 1.5));
        dish.add(new Microbe("Big", "S.aureus", 10, 3.0));

        System.out.println("Invalid input -> " + new Microbe("", "E.coli", 500, -3));

        dish.printReport();
        for (int t = 1; t <= 8; t++) {
            int born = dish.tick();
            System.out.println("Tick " + t + ": " + born + " new");
            dish.printReport();
            System.out.println("Removed dead: " + dish.removeDead());
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
