class main
{
    public static void main(String[] args) {
        try
        {
        int a = 10/0;
        throw new Exception("cannot divisible by zero");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

    }

}