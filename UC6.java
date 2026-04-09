public class UC6 {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (String name : args) {
            sb.append(name).append(", ");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 2); // Remove the trailing ", "
        } else {
            sb.append("World");
        }
        System.out.println("Hello, " + sb);
    }
}
