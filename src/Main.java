public class Main {
    private enum Opcode
    {
        OP_PUSH(new uByte((byte)0x01)),
        OP_ADD(new uByte((byte)0x02)),
        OP_SHOW(new uByte((byte)0x03)),
        OP_STOP(new uByte((byte)0x04));

        private final uByte byte_code;

        Opcode(uByte byte_code)
        {
            this.byte_code = byte_code;
        }


        public uByte GetByteCode()
        {
            return this.byte_code;
        }

        public static Opcode of(uByte byte_code)
        {
            for(Opcode v : values())
            {
                if(v.GetByteCode().Equels(byte_code))
                {
                    return v;
                }
            }
            throw new RuntimeException("this byte_code does not present in standart library of byte_code");
        }
    }

    public static class Memory
    {
        private static uByte[] code_memory;
        private static Stacks[] frames;
        private static Stacks heap;

        private static int registerPC = 0;

        public static uByte GetByte()
        {
            return code_memory[registerPC++];
        }
        public static void InICodeMemory(uByte[] code)
        {
            code_memory = code;
        }
        public static Stacks NewFrame()
        {
            if(frames != null) {
                Stacks[] tmp = new Stacks[frames.length + 1];

                for (int i = 0; i < frames.length; i++) {
                    tmp[i] = frames[i];
                }
                tmp[frames.length] = new Stacks();

                frames = tmp;
            }
            else
            {
                frames = new Stacks[1];
                frames[0] = new Stacks();
            }

            return frames[frames.length-1];
        }
    }

    public static class Processor
    {

        public static void StartProcess()
        {
            Memory.InICodeMemory(new uByte[]
                    {
                            Opcode.OP_PUSH.GetByteCode(),
                            new uByte((byte)0x19),
                            Opcode.OP_PUSH.GetByteCode(),
                            new uByte((byte)0x19),
                            Opcode.OP_ADD.GetByteCode(),
                            Opcode.OP_SHOW.GetByteCode(),
                            Opcode.OP_STOP.GetByteCode()
                    });

            StartFrame();
        }

        public static void StartFrame()
        {
            Stacks st = Memory.NewFrame();
            for(;;)
            {
                switch(Opcode.of(Memory.GetByte()))
                {
                    case OP_PUSH:
                        st.AddToStack(Memory.GetByte());
                        break;
                    case OP_ADD:
                        Add(st, (byte)0x01, (byte)0x01);
                        break;
                    case OP_SHOW:
                        uByte b = st.RemoveToStack();
                        System.out.println(b.toString());
                        st.AddToStack(b);
                        break;
                    case OP_STOP: return;
                }
            }
        }

        public static void Add(Stacks st, byte size_a, byte size_b)
        {
            uByte[] a = new uByte[size_a], b = new uByte[size_b];

            for(byte i = 0; i < size_a; i++)
            {
                a[i] = st.RemoveToStack();
            }
            for(byte i = 0; i < size_b; i++)
            {
                b[i] = st.RemoveToStack();
            }

            byte index = 0;
            uByte c = new uByte((byte)0);
            byte bigger;
            uByte[] tmp_arr;

            if(size_a>size_b){
                bigger = size_a;
            }
            else {
                bigger = size_b;
                tmp_arr = a;
                a = b;
                b = tmp_arr;
            }

            uByte[] res = new uByte[bigger+1];
            for(byte i = 0; i < bigger+1; i++)
            {
                res[i] = new uByte();
            }

            for(byte k = 0; k < bigger; k++)
            {
                if(b.length <= k){
                    uByte b_tmp = new uByte(a[k]);
                    b_tmp.Plus(c);

                    res[index++].SetNumber(b_tmp);
                    c.SetNumber((byte)0);
                    break;
                }


                uByte f = new uByte(Byte.MIN_VALUE);
                f.Minus(a[k]);


                uByte b_tmp = new uByte(b[k]);
                b_tmp.Plus(c);

                if(f.Bigger(b_tmp)){
                    res[index].Plus(a[k]);
                    res[index].Plus(b[k]);
                    res[index].Plus(c);
                    c = new uByte((byte)0);
                    index++;
                }
                else {
                    res[index].Plus(b[k]);
                    res[index].Minus(f);
                    res[index].Minus(new uByte((byte)0x01));
                    res[index].Plus(c);
                    c = new uByte((byte)0);;
                    c.Plus(new uByte((byte)1));
                    index++;
                }

            }
            if(!c.Equels(new uByte((byte)0)))res[index++] = c;

            for(int i = index; i >= 0; i--)
            {
                st.AddToStack(res[i]);
            }
        }

    }

    public static void main(String[] args)
    {
        Processor.StartProcess();
    }
}

