package org.example.проекти_відео;

public abstract class Transport {

    protected float speed;
    protected int weight;
    protected String color;
    protected byte[] coordinates;

    public Transport(){}

    public Transport(float _speed, int _weight, String _color, byte[] _coordinates){
        setValues( _speed, _weight, _color, _coordinates);
        System.out.println(getValues());
    }

    public Transport(float speed, int weight, String color){
        this.speed = speed;
        this.weight = weight;
        this.color = color;
        this.coordinates=new byte[0];
    }

    public void setValues(float _speed, int _weight, String _color, byte[] _coordinates) {
        speed = _speed;
        weight = _weight;
        color = _color;
        coordinates=_coordinates;

    }

    public String getValues() {
        String info = "Object speed: " + speed + " Weight: " + weight + " Color " + color + "\n";
        if(coordinates.length>0) {

            String infocoordinates = "Coordinates:\n";
            for (byte el : coordinates)
                infocoordinates += el + "\n";
            return info + infocoordinates;
        }
        return info;
    }

    public abstract void moveObject();
    public abstract void stopObject();


}
