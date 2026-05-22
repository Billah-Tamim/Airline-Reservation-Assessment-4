/**
 * Stores passenger information and reward points.
 */
class Passenger extends User {
    private int rewardPoints;

    public Passenger(int id, String name, int rewardPoints) {
        super(id, name);
        this.rewardPoints = rewardPoints;
    }

    @Override
    public void display() {
        System.out.println("Passenger ID: " + id + ", Name: " + name + ", Points: " + rewardPoints);
    }

    public void addPoints(int points) {
        rewardPoints += points;
    }

    public void deductPoints(int points) {
        rewardPoints = Math.max(0, rewardPoints - points);
    }

    public int getPoints() {
        return rewardPoints;
    }

    public void setPoints(int rewardPoints) {
        this.rewardPoints = Math.max(0, rewardPoints);
    }

    public String toCsv() {
        return id + "," + escape(name) + "," + rewardPoints;
    }

    private String escape(String value) {
        return value.replace(",", " ").trim();
    }

    @Override
    public String toString() {
        return id + " - " + name + " (" + rewardPoints + " points)";
    }
}
