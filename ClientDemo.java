import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Product p = new Product();

        p.setName("Laptop - Hanish");
        p.setDescription("Dell Company Laptop");
        p.setDate(new Date());
        p.setStatus("Available");

        System.out.println("Product Details");
        System.out.println("Owner Name: Hanish");
        System.out.println("Product Name: " + p.getName());
        System.out.println("Company: Dell");
        System.out.println("Description: " + p.getDescription());
        System.out.println("Date: " + p.getDate());
        System.out.println("Status: " + p.getStatus());
    }
}