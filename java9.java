package org.example.проекти_відео;

class java9 {

    public static void main(String[]args){
        Car bmw = new Car( 200.5f,  2000, "Black", new byte[]{0,0,0});

        Truck truck = new Truck( 130f, 5000, "white",true);
        truck.setValues(130f, 5000, "white",new byte[]{0,0,0},true);
        System.out.println(truck.getValues());



    }

}
