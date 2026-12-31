public class uByte {
    private boolean[] number = new boolean[8];
    private byte index = 0;


    uByte()
    {

    }

    uByte(uByte b)
    {
        this.number = b.number.clone();
        this.index = b.index;
    }

    uByte(boolean[] arr)
    {
        this.number = arr;
    }
    uByte(byte b)
    {
        this.SetNumber(b);
    }

    public void SetNumber(uByte b)
    {
        this.number = b.number;
        this.index = b.index;
    }
    public void SetNumber(byte b)
    {
        int c = 0;

        if(b < 0){
            c = b + 256;
        }
        else c = b;

        for(byte i= 7; i >= 0; i--)
        {
            if(c % 2 > 0)number[i] = true;
            else number[i] = false;

            index++;
            c /= 2;

        }

        //RemoveZero();
    }

    public boolean[] GetNumber()
    {
        return this.number;
    }

    private void RemoveZero()
    {
        boolean[] tmp = new boolean[8];
        for (byte i = (byte)(((byte)(number.length)) - index), k = 0;i < number.length;i++,k++)
        {
            tmp[k] = number[i];
        }
        number = tmp;
    }

    public void Plus(uByte b)
    {
        boolean c = false;
        for (int i = 7; i >= 0; i--)
        {
            if(b.number[i] == true && this.number[i] == true)
            {
                this.number[i] = c;
                c = true;
            } else if (b.number[i] == true || this.number[i] == true) {
                this.number[i] = !c;
            } else if(b.number[i] == false || this.number[i] == false)
            {
                this.number[i] = c;
                c = false;
            }
        }
        //RemoveZero();
    }

    public void Minus(uByte b)
    {
        if(!this.Bigger(b))throw new RuntimeException("b must be less than or equal to this value");
        boolean c = false;
        for (int i = 7; i >= 0; i--)
        {
            if(this.number[i] == true && b.number[i] == true) {
                this.number[i] = c;
            }
            else if(this.number[i] == true && b.number[i] == false)
            {
                this.number[i] = !c;
                c = false;
            } else if (b.number[i] == true && this.number[i] == false) {
                this.number[i] = !c;
                c = true;
            } else if (b.number[i] == false && this.number[i] == false) {
                this.number[i] = c;
            }
        }
        //RemoveZero();
    }

    public boolean Bigger(uByte b)
    {
        for (int i = 0; i < 8; i++)
        {
            if(this.number[i] == true &&  b.number[i] == false)return true;
            else if(this.number[i] == false &&  b.number[i] == true)return false;
        }
        return true;
    }

    public boolean Equels(uByte b)
    {
        for (int i = 0; i < 8; i++)
        {
            if(this.number[i] != b.number[i])return false;
        }
        return true;
    }

    public void Multiply(uByte b)
    {
        uByte res = new uByte();
        for(int i = 7; i >= 0; i--)
        {
            boolean[] tmp = new boolean[]{false,false,false,false,false,false,false,false};
            for(int j = 7; j >= 7-i; j--)
            {
                if(this.number[i] == true && b.number[j] == true)tmp[j - (7 - i)] = true;
                else tmp[j - (7 - i)] = false;
            }
            res.Plus(new uByte(tmp));
        }
        this.number = res.GetNumber();
    }

    private void ShiftLeft(boolean bit)
    {
        for (int j = 0; j < 7; j++) number[j] = number[j + 1];
        number[7] = bit;
    }

    public void Division(uByte b)
    {
        if (new uByte().Bigger(b)) throw new ArithmeticException("division by zero");

        uByte rem = new uByte();
        boolean[] res = new boolean[8];

        for (int i = 0; i < 8; i++)
        {
            boolean overflow = rem.number[0];
            rem.ShiftLeft(this.number[i]);

            if (overflow || rem.Bigger(b))
            {
                rem.Minus(b);
                res[i] = true;
            }
        }

        this.number = res;
    }

    public String toString()
    {
        int res_int = 0;
        for(int i = this.number.length-1; i >=0; i--)
        {
            if(this.number[i])res_int += Math.pow(2,this.number.length-1-i);
        }
        return String.valueOf(res_int);
    }


}
