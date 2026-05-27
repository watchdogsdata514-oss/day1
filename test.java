public class test {
    public static void main(String[] args) {

        String S = "red";

        switch(S) {
            case "red":
                System.out.println("Stop");
                break;

            case "green":
                System.out.println("go");
                break;

            case "yellow":
                System.out.println("slow");
                break;

            default:
                System.out.println("Invalid ");
        }
    }
}