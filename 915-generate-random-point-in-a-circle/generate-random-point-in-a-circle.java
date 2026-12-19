class Solution {
    private double radius;
    private double x;
    private double y;
    private Random random;

    public Solution(double radius, double x_center, double y_center) {
        this.radius = radius;
        this.x = x_center;
        this.y = y_center;
        random = new Random();
    }

    public double[] randPoint() {
        double r = radius * Math.sqrt(random.nextDouble());
        double theta = 2 * Math.PI * random.nextDouble();

        return new double[]{
            x + r * Math.cos(theta),
            y + r * Math.sin(theta)
        };
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(radius, x_center, y_center);
 * double[] param_1 = obj.randPoint();
 */