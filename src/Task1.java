public class Task1 {
    public static String formatList(String[] items){
        if (items== null || items.length==0){
            return "";
        }
        StringBuilder sb= new StringBuilder();
        for (int i=0; i<items.length;i++){
            sb.append(items[i]);
            if (i==items.length-1){
                sb.append(". ");

            } else if (i==items.length-2) {
                sb.append(" ve ");
            }else {
                sb.append(" , ");
            }
        }
        return  sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(formatList(new String[]{"Alma","Armud","Nar"}));
        System.out.println(formatList(new String[]{"Futbol", "Basketbol"}));
        System.out.println(formatList(new String[]{"Kitab"}));
        System.out.println(formatList(new String[]{}));

    }
}
