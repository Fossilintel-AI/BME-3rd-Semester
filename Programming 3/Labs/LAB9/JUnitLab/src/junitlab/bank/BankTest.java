package junitlab.bank;
import junitlab.bank.impl.FirstNationalBank;

import junitlab.bank.Bank;
import junitlab.bank.AccountNotExistsException;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BankTest {
    private Bank bank;

    @Before
    public void setUp() {
        // Use FirstNationalBank as the implementation for testing
        bank = new FirstNationalBank();
    }

    @Test
    public void testOpenAccount() {
        String accountNumber = bank.openAccount();
        assertNotNull("Account number should not be null", accountNumber);

    }

    @Test
    public void testUniqueAccount() {
        String accountNumber1 = bank.openAccount();
        String accountNumber2 = bank.openAccount();
        assertNotEquals("Each account number should be unique", accountNumber1, accountNumber2);
    }

   



}
