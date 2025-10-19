public class Main {
    public static void main(String[] args) {

        Box a = new Box();                 

        Box b = new Box(2, 3, 4);         

        Box c = new Box(b);

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);

        System.out.println("volume(a)  = " + a.volume());
        System.out.println("surface(a) = " + a.surface());

        System.out.println("volume(b)  = " + b.volume());
        System.out.println("surface(b) = " + b.surface());

        System.out.println("volume(c)  = " + c.volume());
        System.out.println("surface(c) = " + c.surface());
    }
}

class Box 
{

    int w; 
    int h; 
    int d; 


    public Box() 
    {
        this.w = 10;
        this.h = 10;
        this.d = 10;
    }


    public Box(int w, int h, int d)
    {
        this.w = w;
        this.h = h;
        this.d = d;
    }


    public Box(Box other) 
    {
        this.w = other.w;
        this.h = other.h;
        this.d = other.d;
    }



    public int volume() 
    {
        return w * h * d;
    }


    public int surface() 
    {
        return 2 * (w * h + w * d + h * d);
    }


    @Override
    public String toString() 
    {
        return "Box{w=" + w + ", h=" + h + ", d=" + d + "}";
    }
}
