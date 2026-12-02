class Addition
{
    public static void sum()
    {
        int a = 3, b = 2, c = 0;
        c = a + b;
        System.out.println(c);
    }

    public void sum(int i, int j)
    {
        int o = i + j;
        System.out.println(o);
    }

    public void sum(float s, int r)
    {
        float t = s + r;
        System.out.println(t);
    }
}

class Addition2 extends Addition
{
    void sub()
    {
        int d = 1000, f = 2000, e = 0;
        e = f - d;
        System.out.println(e);
    }

    public static void main(String args[])
    {
        Addition2 obj = new Addition2();

        obj.sub();
        obj.sum(10, 20);
        obj.sum(10.5f, 20);
      
    }
}

