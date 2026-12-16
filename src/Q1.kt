package question1
fun main (){
    val acc = BankAccount("ACC-101" , 1000.0)
    println("Account ${acc.accountID} created with balance : ${acc.balance.toInt()}")
    acc.deposit(500.0)
    acc.withdraw(400.0)
    acc.withdraw(2000.0)


}

class BankAccount (val accountID: String, var balance:Double){
    constructor() : this ("ACC-000", 0.0)

    fun deposit(amount:Double){
       balance = balance + amount
       println("Deposited ${amount.toInt()} -> New balance: ${balance.toInt()}")
    }


    fun withdraw(amount:Double){
        if (balance >= amount){
            balance = balance - amount
            println ("Withdraw ${amount.toInt()} -> New balance : ${balance.toInt()}")


        }else {
            println("Error : Insufficient balance to withdraw ${amount.toInt()}")
        }
    }
}