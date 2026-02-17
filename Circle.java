public class Circle extends GeometricObject implements Comparable<Circle>{
    private double radius;
    public Circle(){
    }
    public Circle(double radius){
        this.radius = radius;
    }

    public double getRadius(){
        return radius;
    }

    public void setRadius(double radius){
        this.radius = radius;
    }
    public double getDiameter(){
        return radius + radius;
    }

    @Override
    public double getArea() {
        return radius * radius * Math.PI;
    }

    @Override
    public double getPerimeter() {
        return (radius + radius) * Math.PI;
    }

    public void printCircle(){
        System.out.println("This circle is created " + getDateCreated() + " and the radius is " + radius);
    }

    @Override
    public int compareTo(Circle o) {
        return Double.compare(this.radius,o.radius);
    }
}
