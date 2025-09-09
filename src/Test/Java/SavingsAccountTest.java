import org.example.SavingsAccount;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SavingsAccountTest {
    @Test
    public void testWithdraw(){
        System.out.println("Testing withdraw");
        double openingBalance=4000;
        double amountToWithdraw=2000;
        SavingsAccount acc1=new SavingsAccount(openingBalance);
        Assertions.assertTrue(acc1 !=null);
        System.out.println("Object creation test case passed");
        acc1.withdraw(amountToWithdraw);
        double expectedBalance=openingBalance-amountToWithdraw;
        Assertions.assertEquals(expectedBalance,acc1.balance());
        System.out.println("Withdraw test case passed");
        acc1.balance();
        System.out.println("Tested");
    }
}
