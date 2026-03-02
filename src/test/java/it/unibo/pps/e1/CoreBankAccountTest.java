package it.unibo.pps.e1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CoreBankAccountTest extends BankAccountTest {

    @BeforeEach
    void init(){
        this.account = new CoreBankAccount();
    }

    @Test
    public void testWithdraw() {
        this.account.deposit(1000);
        this.account.withdraw(200);
        assertEquals(800, this.account.getBalance());
    }

}
