public class Money {
    int r;
    int k;
    Money(int r,int k)
    {
        int tk=r*100+k;
        this.r=tk/100;
        this.k=tk%100;

    }
    int getR()
    {
        return r;
    }
    int getK()
    {
        return k;
    }

    Money plus(Money m)
    {
        int tk=(getR()*100+getK())+(m.getR()*100+m.getK());
        return new Money(0,tk);
    }

    Money minus(Money m)
    {
        int tk=(getR()*100+getK())-(m.getR()*100+m.getK());
        return new Money(0,tk);
    }

    String rform(int n)
    {
            if(n%10==1 && n%100!=11) return " Рубль ";
            if(n%10>=2 && n%10<=4 && (n%100>=20)) return " Рубля ";
            return " Рублей ";
    }
    public String toString()
    {
        String rb=rform(r);
        if(k==0) {
            return r + rb ;
        }
        else return r+rb +k+ " Коп.";

    }

}
