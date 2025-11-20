import HwJavaCore.HwStringBuilder;

public class Main {

    public static void main(String[] args){

        HwStringBuilder sb = new HwStringBuilder("Проверка");

        System.out.println(sb.toString());

        sb.append(" прошла");

        System.out.println(sb);

        sb.insert(15, " успешно");

        System.out.println(sb);

        sb.undo();

        System.out.println(sb);

        sb.undo();

        System.out.println(sb);

    }

}
