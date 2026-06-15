class ReadingDataFromFile
{
    public static void main(String args[])
    {
        try{
            File file=new File("demo.txt");
            Scanner reader=new Scanner(file);
            while(reader.hashNextLine){
                String line=reader.nextLine();
            System.out.println(line);
            }
        }
    }
}