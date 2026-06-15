import java.io.*;
class DataWriteInFile
{
    public static void main(String args[])
    {
        try
        {
        File file=new File("demo.txt");
        FileWriter writer=new FileWriter(file,true);
        writer.write("hello good afternoon! This is Nandini. Im pusuring final year of betch.");
        writer.close();
        System.out.println("Data written successfully");
        }
    catch(IOException e){
        System.out.println("File is having issue");
    }
    }
}