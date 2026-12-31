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
                            new uByte((byte)0xAA),
                            Opcode.OP_PUSH.GetByteCode(),
                            new uByte((byte)0xAB),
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
                        uByte b[] = st.RemoveToStack((byte)2);
                        for(int i = 0; i < 2;i++)
                        {
                            System.out.println(b[i].toString());
                        }
                        st.AddToStack(b);
                        break;
                    case OP_STOP: return;
                }
            }
        }

        public static void Add(Stacks st, byte size_a, byte size_b) {
            uByte[] a = new uByte[size_a], b = new uByte[size_b];

            for (int i = 0; i < size_a; i++) a[i] = st.RemoveToStack();
            for (int i = 0; i < size_b; i++) b[i] = st.RemoveToStack();

            if (a.length < b.length) {
                uByte[] t = a;
                a = b;
                b = t;
            }

            uByte[] res = new uByte[a.length];
            boolean carry = false;

            for (int k = 0; k < a.length; k++) {
                uByte sum = new uByte(a[k]);
                boolean c1 = k < b.length && sum.Plus(b[k]);
                boolean c2 = carry && sum.Plus(new uByte((byte) 1));
                carry = c1 || c2;
                res[k] = sum;
            }
            if (carry) st.AddToStack(new uByte((byte) 1));
            for (int i = res.length - 1; i >= 0; i--) st.AddToStack(res[i]);
        }

    }

    public static void main(String[] args)
    {
        Processor.StartProcess();
    }
}

