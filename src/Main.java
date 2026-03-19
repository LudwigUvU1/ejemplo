public class Main {
    public static void main(String[] args){
        String cliente  = "Luis Hernandez";
        String telefono ="656 4567890";
        String pedido   ="Helados Holanda";

        System.out.printf("| Cliente : %-32s|%n", cliente);
        System.out.printf("| Telefono: %-32s|%n", telefono);
        System.out.printf("| Pedido  : %-32s|%n", pedido);
        System.out.println("--------------------------------------------");

        System.out.printf("| %-10s %-15s %-10s %8s |%n","Codigo","Sabor","Complemento","Precio");
        System.out.println("------------------------------------------");

        System.out.printf("| %-10s %-15s %-10s %8.2f |%n","H01","Chocolate","Chispas",35.00);
        System.out.printf("| %-10s %-15s %-10s %8.2f |%n","H02","Vainilla","Oreo",38.00);
        System.out.printf("| %-10s %-15s %-10s %8.2f |%n","H03","Fresa","Nuez",36.50);
        System.out.printf("| %-10s %-15s %-10s %8.2f |%n","H04","Napolitano","Galleta",40.00);

        System.out.println("---------------------------------------------");

    }
}
