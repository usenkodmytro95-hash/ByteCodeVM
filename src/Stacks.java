public class Stacks {
    private byte[] byte_stack;
    int index;


    public byte RemoveToStack() {
        return RemoveToStack((byte)1)[0];
    }

    public byte[] RemoveToStack(byte size_of_type) {
        if (size_of_type > byte_stack.length) throw new IndexOutOfBoundsException("Size of type is more bigger than stack");

        byte[] ret = new byte[size_of_type];
        byte i = 0;

        while (size_of_type > 0) {
            ret[i++] = byte_stack[--index];
            size_of_type--;
        }

        byte[] new_stack = new byte[index];

        for(int k = 0; k < index; k++)
        {
            new_stack[k] = byte_stack[k];
        }

        byte_stack = new_stack;

        return ret;
    }

    public void AddToStack(byte b) {
        if(byte_stack != null) {
            byte[] tmp = new byte[1 + byte_stack.length];
            index = 0;

            for (; index < byte_stack.length; index++) {
                tmp[index] = byte_stack[index];
            }

            tmp[index++] = b;

            byte_stack = tmp;
        }
        else
        {
            byte_stack = new byte[1];
            byte_stack[index++] = b;
        }
    }

    public void AddToStack(byte[] b) {
        byte[] tmp;
        index = 0;
        if(byte_stack != null) {
            tmp = new byte[b.length + byte_stack.length];

            for (int i = 0; i < byte_stack.length; i++, index++) {
                tmp[index] = byte_stack[i];
            }
        }
        else tmp = new byte[b.length];

        for (int i = 0; i < b.length; i++, index++) {
            tmp[index] = b[i];
        }

        byte_stack = tmp;
    }

    //KillStack();

}
