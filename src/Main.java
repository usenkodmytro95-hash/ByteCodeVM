public class Main {
    private enum Opcode
    {
        OP_PUSH(0x01),
        OP_ADD(0x02),
        OP_SHOW(0x03),
        OP_STOP(0x04);

        private final byte byte_code;
        private static Opcode[] Table = new Opcode[256];

        Opcode(int byte_code)
        {
            this.byte_code = (byte)byte_code;
        }

        static
        {
            for (Opcode v : values())
            {
                Table[v.byte_code] = v;
            }
        }

        public byte GetByteCode()
        {
            return this.byte_code;
        }

        public static Opcode of(byte byte_code)
        {
            Opcode v = Table[byte_code];
            if(v != null)return v;
            throw new RuntimeException("this byte_code does not present in standart library of byte_code");
        }
    }

    public static class Memory
    {
        private static byte[] code_memory;
        private static Stacks[] frames;
        private static Stacks heap;

        private static int registerPC = 0;

        public static byte GetByte()
        {
            return code_memory[registerPC++];
        }
        public static void InICodeMemory(byte[] code)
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
            Memory.InICodeMemory(new byte[]
                    {
                            Opcode.OP_PUSH.GetByteCode(),
                            0x01,
                            Opcode.OP_PUSH.GetByteCode(),
                            0x02,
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
                        byte b = st.RemoveToStack();
                        System.out.println(b);
                        st.AddToStack(b);
                        break;
                    case OP_STOP: return;
                }
            }
        }

        public static void Add(Stacks st, byte size_a, byte size_b)
        {
            byte[] a = new byte[size_a], b = new byte[size_b];

            for(byte i = 0; i < size_a; i++)
            {
                a[i] = st.RemoveToStack();
            }
            for(byte i = 0; i < size_b; i++)
            {
                b[i] = st.RemoveToStack();
            }

            byte index = 0;
            byte c = 0;
            byte bigger;
            byte[] tmp_arr;

            if(size_a>size_b){
                bigger = size_a;
            }
            else {
                bigger = size_b;
                tmp_arr = a;
                a = b;
                b = tmp_arr;
            }

            byte[] res = new byte[bigger+1];

            for(byte k = 0; k < bigger; k++)
            {
                if(b.length <= k){
                    res[index++] = (byte)(a[k]+c);
                    c = 0;
                    break;
                }

                byte f = (byte)(Byte.MAX_VALUE - a[k]);
                if(f >= b[k]+c){
                    res[index++] = (byte)(a[k]+ b[k]+ c);
                    c = 0;
                }
                else {
                    res[index++] = (byte)(b[k] - f - 1+ c);
                    c = 0;
                    c++;
                }

            }
            if(c != 0)res[index++] = c;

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

