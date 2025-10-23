public class Baby {
    int servings;
    void feed(int servings) {
        this.servings = this.servings + servings;
        System.out.println(servings);
    }
    void poop() {
        System.out.println("All better!");
        servings = 0;
        System.out.println(servings);
    }
    int getServins() {
        return servings;
    }
} 