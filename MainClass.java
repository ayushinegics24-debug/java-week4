import mypackage.Addition;
    public class MainClass {
        public static void main(String[]args){
            Addition obj = new Addition();
            int result = obj.add(5,7);
            System.out.println("The result is"+ result);
        }
    }