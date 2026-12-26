public abstract class RoundShape {
    // Koordinat titik pusat direpresentasikan oleh inner class
    protected class Center {
        int x, y;
    }

    protected Center C = new Center();
    protected float radiusOfCircle;

    // Constructor
    public RoundShape(int xCenter, int yCenter, float radius) {
        C.x = xCenter;
        C.y = yCenter;
        radiusOfCircle = radius;
    }

    // Abstract method
    abstract public float area();
}
