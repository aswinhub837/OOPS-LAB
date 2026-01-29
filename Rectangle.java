public class Rectangle {
double lenght,breadth;
void getData(double l,double b){
    lenght=l;
    breadth=b;
}
double calArea(){
    return lenght*breadth;
}
public static void main(String[] args) {
    Rectangle r=new Rectangle();
    r.getData(23.48, 13);
    System.out.println("Area of rectangle="+r.calArea());
}
}
