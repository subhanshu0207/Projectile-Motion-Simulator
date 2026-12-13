package physics;

public class Physics {

    private CustomTime time;

    private SimulationState simulationState;

    //All are in SI units
    private double initU;
    private double initAngle;
    private double g;
    private double initH;
    private double ballRadius;
    private double timeScale;
    private double vx, vy;
    private double x, y;
    private Vector velocityX, velocityY, velocityNet;
    private Vector gravity;

    public Physics(double initU, double initAngle, double g, double initH, double ballRadius, double timeScale) {
        this.initU = initU;
        this.initAngle = initAngle;
        this.g = g;
        this.initH = initH;
        this.ballRadius = ballRadius;
        this.timeScale = timeScale;

        time = new CustomTime();
        time.pause();
        time.setTimeScale(timeScale);
        reset();
    }

    public void reset() {

        vx = initU * Math.cos(initAngle);
        vy = initU * Math.sin(initAngle);

        x = y = 0;

        velocityX = new Vector(vx, 0);
        velocityY = new Vector(Math.abs(vy), vy > 0 ? Math.toRadians(90) : -Math.toRadians(90));
        velocityNet = new Vector(initU, initAngle);
        gravity = new Vector(g, -Math.toRadians(90));

        time.reset();

        simulationState = SimulationState.READY;

    }

    public void update() {

        if(y >= -initH) {

            time.update();

            double dt = time.getDeltaTime();

            x += vx * dt;
            y += vy * dt;

            vy -= g * dt;

            updateVectors();

        }
        else {

            time.pause();
            y = -initH;

            simulationState = SimulationState.PROJECTILE_LANDED;

        }

    }

    private void updateVectors() {

        velocityX.setMagnitude(vx);
        velocityY.setMagnitude(Math.abs(vy));
        velocityY.setAngle(vy > 0 ? Math.toRadians(90) : -Math.toRadians(90));
        velocityNet.setMagnitude(Math.sqrt((vx * vx) + (vy * vy)));
        velocityNet.setAngle(Math.atan2(vy, vx));

    }

    public double getInitU() {
        return initU;
    }

    public void setInitU(double initU) {
        this.initU = initU;
    }

    public double getInitAngle() {
        return initAngle;
    }

    public void setInitAngle(double initAngle) {
        this.initAngle = initAngle;
    }

    public double getG() {
        return g;
    }

    public void setG(double g) {
        this.g = g;
    }

    public double getInitH() {
        return initH;
    }

    public void setInitH(double initH) {
        this.initH = initH;
    }

    public double getBallRadius() {
        return ballRadius;
    }

    public void setBallRadius(double ballRadius) {
        this.ballRadius = ballRadius;
    }

    public void setSimulationState(SimulationState simulationState) {
        this.simulationState = simulationState;
    }

    public CustomTime getTime() {
        return time;
    }

    public double getTimeScale() {
        return timeScale;
    }

    public void setTimeScale(double timeScale) {
        this.timeScale = timeScale;
        time.setTimeScale(timeScale);
    }

    public double getVx() {
        return vx;
    }

    public double getVy() {
        return vy;
    }

    public double[] getPos() {
        return new double[]{x, y};
    }

    public SimulationState getSimulationState() {
        return simulationState;
    }

    public Vector getVelocityX() {
        return velocityX;
    }

    public Vector getVelocityY() {
        return velocityY;
    }

    public Vector getVelocityNet() {
        return velocityNet;
    }

    public Vector getGravity() {
        return gravity;
    }
}