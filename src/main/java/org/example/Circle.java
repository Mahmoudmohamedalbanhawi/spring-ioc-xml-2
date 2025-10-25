package org.example;

public class Circle implements Shape{
    private final double pi = 3.14;
    private double raduis;

    public Circle(){}
    public Circle(double r)
    {
        this.raduis = r;
    }
    public void setRadius(int r)
    {
        this.raduis = r ;
    }
   public double getRaduis()
    {
        return  this.raduis;
    }
    @Override
    public  double getArea()
    {
        return (this.raduis * this.raduis) * pi;
    }

    @Override
    public String toString() {
        return "Circle Area {" +
                getArea() +
                '}';
    }
}
