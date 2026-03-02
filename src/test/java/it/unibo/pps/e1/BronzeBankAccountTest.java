package it.unibo.pps.e1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BronzeBankAccountTest extends BankAccountTest {

    @BeforeEach
    void init(){
        this.account = new BronzeBankAccount(new CoreBankAccount());
    }

    @Test
    public void testWithdrawNoFee() {
        this.account.deposit(200);
        this.account.withdraw(99);
        assertEquals(101, this.account.getBalance());
    }

    @Test
    public void testWithdrawFee() {
        this.account.deposit(200);
        this.account.withdraw(100);
        assertEquals(99, this.account.getBalance());
    }

    @Test
    public void testWithdrawFail() {
        this.account.deposit(1000);
        assertThrows(IllegalStateException.class, () -> this.account.withdraw(1001));
    }

}
