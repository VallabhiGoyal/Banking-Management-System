package app;

import domain.Account;
import domain.Transaction;
import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundsException;
import exceptions.ValidationException;
import service.BankService;
import service.impl.BankServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankServiceImpl();
        boolean running = true;
        System.out.println("Welcome to Console bank");
        while(running){
            System.out.println("""
                1) Open Account
                2) Deposit
                3) Withdraw
                4) Transfer
                5) Account Statement
                6) List Accounts
                7) Search Accounts by Customer Name
                0) Exit
                """);
            System.out.print("CHOOSE: ");
            String choice = sc.nextLine().trim();
            System.out.println("CHOICE: " + choice);
            System.out.println("--------------------------------");

            try {
                switch(choice){
                    case "1" -> openAccount(sc, bankService);
                    case "2" -> deposit(sc, bankService);
                    case "3" -> withdraw(sc, bankService);
                    case "4" -> transfer(sc, bankService);
                    case "5" -> statement(sc, bankService);
                    case "6" -> listAccounts(sc, bankService);
                    case "7" -> searchAccounts(sc, bankService);
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice!");
                }
            }
            catch (ValidationException e){
                System.out.println("Validation Error: " + e.getMessage());
            }
            catch (AccountNotFoundException e){
                System.out.println("Account Error: " + e.getMessage());
            }
            catch (InsufficientFundsException e){
                System.out.println("Transaction Error: " + e.getMessage());
            }
            catch (NumberFormatException e){
                System.out.println("Please enter a valid number.");
            }
            catch (Exception e){
                System.out.println("Unexpected Error: " + e.getMessage());
            }
        }

        sc.close();
    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.println("Customer name: ");
        String name = sc.nextLine().trim();
        System.out.println("Customer email: ");
        String email = sc.nextLine().trim();
        System.out.println("Account Type (SAVINGS/ CURRENT): ");
        String type = sc.nextLine().trim();
        System.out.println("Initial deposit (optional, blank for 0): ");
        String amountStr = sc.nextLine().trim();
        if(amountStr.isBlank()) amountStr = "0";
        Double initial = Double.valueOf(amountStr);
        String accountNumber = bankService.openAccount(name, email, type);
        if(initial > 0)
            bankService.deposit(accountNumber, initial, "Initial Deposit");
        System.out.println("Account opened: " + accountNumber);
    }

    private static void deposit(Scanner sc, BankService bankService) {
        System.out.println("Account Number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount  = Double.valueOf(sc.nextLine().trim());
        bankService.deposit(accountNumber, amount, "Deposit");
        System.out.println("Deposited");
    }

    private static void withdraw(Scanner sc, BankService bankService) {
        System.out.println("Account Number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount  = Double.valueOf(sc.nextLine().trim());
        bankService.withdraw(accountNumber, amount, "Withdrawal");
        System.out.println("Withdrawn Successfully");
    }

    private static void transfer(Scanner sc, BankService bankService) {
        System.out.println("Sender's Account Number: ");
        String senderAccountNumber = sc.nextLine().trim();
        System.out.println("Receiver's Account Number: ");
        String receiverAccountNumber = sc.nextLine().trim();
        System.out.println("Amount: ");
        Double amount  = Double.valueOf(sc.nextLine().trim());
        bankService.transfer(senderAccountNumber, receiverAccountNumber, amount, "Transfer");
        System.out.println("Transferred Successfully");
    }

    private static void statement(Scanner sc, BankService bankService) {
        System.out.println("Account Number: ");
        String account = sc.nextLine().trim();
        List<Transaction> list = bankService.getStatement(account);

        if(list.isEmpty()){
            System.out.println("No transactions found.");
        }else{
            list.forEach(t -> {
                System.out.println(t);
                System.out.println("----------------------------------------");
            });
        }
    }

    private static void listAccounts(Scanner sc, BankService bankService) {
        bankService.listAccounts().forEach(a -> {
            System.out.println(a);
            System.out.println("--------------------------------");
        });
    }

    private static void searchAccounts(Scanner sc, BankService bankService) {
        System.out.println("Customer name contains: ");
        String q = sc.nextLine().trim();
        List<Account> accounts = bankService.searchAccountsByCustomerName(q);

        if(accounts.isEmpty()){
            System.out.println("No matching accounts found.");
        }else{
            accounts.forEach(account -> {
                System.out.println(account);
                System.out.println("--------------------------------");
            });
        }
    }

}
