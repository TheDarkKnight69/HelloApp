public class UC4 {

    public static void main(String[] args) {
        String name = "World!";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            sb.append(args[i]);
            if (i < args.length - 1) {
                sb.append(", ");
            }
        }
        if (sb.length() > 0) {
            name = sb.toString();
        }
        System.out.println("Hello " + name + "!");
    }
}
