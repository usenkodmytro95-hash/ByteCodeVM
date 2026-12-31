public class Stacks {
    private uByte[] byte_stack;
    int index;


    public uByte RemoveToStack() {
        return RemoveToStack((byte)1)[0];
    }

    public uByte[] RemoveToStack(byte size_of_type) {
        if (size_of_type > byte_stack.length) throw new IndexOutOfBoundsException("Size of type is more bigger than stack");

        uByte[] ret = new uByte[size_of_type];
        byte i = 0;

        while (size_of_type > 0) {
            ret[i++] = byte_stack[--index];
            size_of_type--;
        }

        uByte[] new_stack = new uByte[index];

        for(int k = 0; k < index; k++)
        {
            new_stack[k] = byte_stack[k];
        }

        byte_stack = new_stack;

        return ret;
    }

    public void AddToStack(uByte b) {
        if(byte_stack != null) {
            uByte[] tmp = new uByte[1 + byte_stack.length];
            index = 0;

            for (; index < byte_stack.length; index++) {
                tmp[index] = byte_stack[index];
            }

            tmp[index++] = b;

            byte_stack = tmp;
        }
        else
        {
            byte_stack = new uByte[1];
            byte_stack[index++] = b;
        }
    }

    public void AddToStack(uByte[] b) {
        uByte[] tmp;
        index = 0;
        if(byte_stack != null) {
            tmp = new uByte[b.length + byte_stack.length];

            for (int i = 0; i < byte_stack.length; i++, index++) {
                tmp[index] = byte_stack[i];
            }
        }
        else tmp = new uByte[b.length];

        for (int i = 0; i < b.length; i++, index++) {
            tmp[index] = b[i];
        }

        byte_stack = tmp;
    }

    //KillStack();

}
