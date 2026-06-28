package org.example;

interface AccountService {

    Account findAccountByOwnerId(long id);

    long countAccountsWithBalanceGreaterThan(long value);
}