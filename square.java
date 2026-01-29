public class square {
double side;
void getinput(double s){
    s=side;
    }
double calArea()
{
    return side*side;
}
public static void main(String[] args) {
    square s1=new square();
    s1.getinput(4.5);
    System.out.println("area of square"+s1.calArea());
}
}
