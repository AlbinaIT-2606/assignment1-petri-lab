public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;
        this.slots = new Microbe[(capacity >= 1 && capacity <= 100) ? capacity : 10];
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count == slots.length) return false;
        slots[count++] = m;
        return true;
    }

    public Microbe get(int index) {
        return (index >= 0 && index < count) ? slots[index] : null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) slots[i].eat(portion);
    }

    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i < before; i++) slots[i].live();
        int added = 0;
        for (int i = 0; i < before && count < slots.length; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) added++;
        }
        return added;
    }

    public int countAlive() {
        int n = 0;
        for (int i = 0; i < count; i++) if (slots[i].isAlive()) n++;
        return n;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive() && (best == null || slots[i].getEnergy() > best.getEnergy())) best = slots[i];
        }
        return best;
    }

    public double averageEnergy() {
        int sum = 0, n = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) { sum += slots[i].getEnergy(); n++; }
        }
        return n == 0 ? 0.0 : (double) sum / n;
    }

    public int removeDead() {
        int j = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) slots[j++] = slots[i];
        }
        int removed = count - j;
        for (int k = j; k < count; k++) slots[k] = null;
        count = j;
        return removed;
    }

    public void printReport() {
        System.out.println("--- " + label + " | tick " + tickNumber + " | alive " + countAlive()
                + " | count " + count + " | capacity " + slots.length + " ---");
        for (int i = 0; i < count; i++) System.out.println(slots[i]);
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}
