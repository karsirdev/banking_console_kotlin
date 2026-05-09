import java.util.Scanner

class bankingAccount (val accountNumber: String, val ownerName: String) {
    var balance: Double = 0.0

    fun deposite(amount: Double) {
        if (amount <= 0) {
            println("Invalid amount!")
            return
        }
        balance += amount
        println("Deposit successful. Current balance: $balance")
    }

    fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("Invalid amount")
            return
        }

        if (amount > balance) {
            println("Not enough balance")
            return
        }
        balance -= amount
        println("WithDrawal successful. Current balance: $balance")
    }

    fun showInfo() {
        println("Owner: $ownerName")
        println("Account Number: $accountNumber")
        println("Balance: $balance")
    }
}

class banking {
    val accountList = ArrayList<bankingAccount>()

    fun createAccount(accountNumber: String, ownerName: String) {
        for (account in accountList) {
            if (account.accountNumber == accountNumber) {
                println("Account Number already exists")
                return
            }
        }
        val newAccount = bankingAccount(accountNumber, ownerName)
        accountList.add(newAccount)
        println("Account created successfully")
    }

    fun findAccount(accountNumber: String): bankingAccount? {
        for (account in accountList) {
            if (account.accountNumber == accountNumber) {
                return account
            }
        }
        return null
    }
    fun printAllAccount() {
        if (accountList.isEmpty()) {
            println("No Accounts found")
            return
        }
        println("=+=+=+ Account List +=+=+=")
        for (account in accountList) {
            println("${account.accountNumber} - ${account.ownerName} - ${account.balance}")
        }
    }
}

fun main() {
    val scanner = Scanner(System.`in`)
    val bank = banking()

    bank.createAccount("19554832", "Vu Cao Nguyen")
    bank.findAccount("19554832")?.deposite(10000000.0)

    bank.createAccount("23975588", "Nguyen Van A")
    bank.findAccount("23975588")?.deposite(50000.0)

    while (true) {
        println("BANK MENU")
        println("1. Create Account")
        println("2. Deposit")
        println("3. Withdraw")
        println("4. Check balance")
        println("5. Show all account")
        println("0. Exit")

        println("Choose: ")
        val choice = scanner.nextLine()

        if (choice == "0") {
            println("GoodBye")
            break
        }

        when (choice) {
            "1" -> {
                print("Enter account number: ")
                val accountNumber = scanner.nextLine()
                print("Enter owner name: ")
                val ownerName = scanner.nextLine()
                bank.createAccount(accountNumber, ownerName)
            }
            "2" -> {
                var account: bankingAccount? = null
                while (account == null) {
                    print("Enter account number: ")
                    val accountNumber = scanner.nextLine()
                    account = bank.findAccount(accountNumber)
                    if (account == null) println("Account not found, Try Again: ")
                }
                var done = false
                while (!done) {
                    print("Enter amount: ")
                    val amount = scanner.nextLine().toDoubleOrNull()
                    if (amount == null) {
                        println("Invalid amount, Try Again: ")
                    } else if (amount <= 0) {
                        println("Amount must be greater than 0, Try Again: ")
                    } else {
                        account.deposite(amount)
                        done = true
                    }
                }
            }

            "3" -> {
                print("Enter account number: ")
                val accountNumber = scanner.nextLine()
                val account = bank.findAccount(accountNumber)

                if (account == null) {
                    println("Account not found")
                } else {
                    print("Enter amount: ")
                    val amount = scanner.nextLine().toDouble()
                    account.withdraw(amount)
                }
            }

            "4" -> {
                print("Enter account number: ")
                val accountNumber = scanner.nextLine()
                val account = bank.findAccount(accountNumber)
                if (account == null) {
                    println("Account not found")
                } else {
                    account.showInfo()
                }
            }

            "5" -> {
                bank.printAllAccount()
            }
            else -> println("Invalid choice")
        }
    }
}
