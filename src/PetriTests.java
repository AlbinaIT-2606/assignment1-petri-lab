public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else           { failed++; System.out.println("FAIL  " + name); }
    }

    public static void main(String[] args) {
        // normal
        Microbe m = new Microbe("Bob", "E.coli", 60, 2.0);
        check("normal: constructor keeps valid values",
                m.getName().equals("Bob") && m.getSpecies().equals("E.coli")
                        && m.getEnergy() == 60 && m.getSize() == 2.0 && m.isAlive());

        Microbe e = new Microbe("e", "s");
        check("normal: eat adds energy", e.eat(20) && e.getEnergy() == 70);

        Microbe parent = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe daughter = parent.divide();
        check("normal: divide gives 45/45 and name Bob-g2",
                parent.getEnergy() == 45 && daughter.getEnergy() == 45
                        && daughter.getName().equals("Bob-g2") && daughter.getGeneration() == 2);

        // boundary
        check("boundary: energy 0 is valid and alive",
                new Microbe("z", "s", 0, 1.0).getEnergy() == 0 && new Microbe("z", "s", 0, 1.0).isAlive());

        check("boundary: canDivide true at 80, false at 79",
                new Microbe("a", "s", 80, 1.0).canDivide() && !new Microbe("a", "s", 79, 1.0).canDivide());

        Microbe h = new Microbe("h", "s", 50, 1.0);
        h.eat(Integer.MAX_VALUE);
        check("boundary: huge food caps energy at 100", h.getEnergy() == 100);

        // invalid
        check("invalid: null name becomes microbe", new Microbe(null, "s").getName().equals("microbe"));

        Microbe s = new Microbe("s", "s", 50, 2.0);
        check("invalid: setSize(NaN) is rejected", !s.setSize(Double.NaN) && s.getSize() == 2.0);

        Microbe f = new Microbe("f", "s", 50, 1.0);
        check("invalid: eat(-5) is rejected", !f.eat(-5) && f.getEnergy() == 50);

        PetriDish d = new PetriDish(null, 0);
        check("invalid: null label and capacity 0 get defaults",
                d.getLabel().equals("dish") && d.getCapacity() == 10);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}