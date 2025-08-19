package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.Collectors;

@SpringBootApplication
@RestController
@RequestMapping("transaction")
public class ExamApplication {

	List<Transaction> transactions = Arrays.asList(
			new Transaction("300", "credit", 500, LocalDate.of(2024, 10, 1)),
			new Transaction("150", "debit", 100, LocalDate.of(2024, 10, 5)),
			new Transaction("456", "credit", 200, LocalDate.of(2024, 10, 10)),
			new Transaction("123", "credit", 300, LocalDate.of(2024, 10, 15)),
			new Transaction("456", "debit", 50, LocalDate.of(2024, 10, 20))
	);

	public static void main(String[] args) {
		SpringApplication.run(ExamApplication.class, args);
	}
/*
	@GetMapping
	public String test () {
		return "test";
	}
*/
	@GetMapping("/{acctNumber}")
	public List<Transaction> getTransactions (@PathVariable String acctNumber) {
		return transactions.stream()
				.filter(field -> field.getAcctNumber().equals(acctNumber))
				.collect(Collectors.toList());
	}

	@GetMapping("/getTotal")
	public int getTotal (@RequestParam String transactionType, @RequestParam String acctNumber) {
		return transactions.stream()
				.filter(fieldTransactionType -> fieldTransactionType.getAcctNumber().equals(acctNumber))
				.filter(fieldAcctNumber -> fieldAcctNumber.transactionType.equals(transactionType))
				.mapToInt(Transaction::getAmount)
				.sum();
	}

	@GetMapping("/getMax/{acctNumber}")
	public OptionalInt getMax (@PathVariable String acctNumber) {
		return transactions.stream()
				.filter(field -> field.getAcctNumber().equals(acctNumber))
				.mapToInt(Transaction::getAmount)
				.max();
	}
}

class Transaction {
	String acctNumber;
	String transactionType;
	int amount;
	LocalDate currentDate;

	public Transaction(String acctNumber, String transactionType, int amount, LocalDate currentDate) {
		this.acctNumber = acctNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.currentDate = currentDate;
	}

	public String getAcctNumber() {
		return acctNumber;
	}

	public int getAmount() {
		return amount;
	}

	public String transactionType() {
		return transactionType;
	}

	public LocalDate currentDate() {
		return currentDate;
	}
}

/*
Create a Spring Boot App  REST- Bank Transaction Analyzer API.

		- Create a TransactionAnalyzer class that processes a list of bank transactions. Each Transaction has details such as account number, transaction type(credit or debit), amount, and date. The API should be  able to query and analyze transactions.

		1. As a user, I should be able to save a transaction, given the above details.

   2. As a user, I should be able to get all the transactions, given a specific account number.

   3. As a user, I should be able to get the total debits/credits amount, given a specific account number and transaction type.

   4. As a user, I should be able to get the largest transaction, given a specific account number.

		List<Transaction> transactions = Arrays.asList(

		new Transaction("300", "credit", 500, LocalDate.of(2024, 10, 1)),

		new Transaction("150", "debit", 100, LocalDate.of(2024, 10, 5)),

		new Transaction("456", "credit", 200, LocalDate.of(2024, 10, 10)),

		new Transaction("123", "credit", 300, LocalDate.of(2024, 10, 15)),

		new Transaction("456", "debit", 50, LocalDate.of(2024, 10, 20))

);
 */