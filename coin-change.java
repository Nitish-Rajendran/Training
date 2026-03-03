import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int coin[] = {10,5,2,1};
        int amount = sc.nextInt();
        int count = 0;
        for(int c:coin)
        {
            count = count + amount/c;
            amount = amount%c;
        }
        System.out.print(count);
    }
}