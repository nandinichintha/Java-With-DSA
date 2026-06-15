class ExceptionEg
{
    public static void main(String args[])
    {
        String s="bits";
        try{
        System.out.println(s.length());
        }
        catch(Exception e){
            System.out.println("Exception occured");
        }
        finally{
            System.out.println("today is monday");
        }
    }
}