package exceptions;

public class InvalidBalanceMisenought extends BankOperationException{
    private final double currentBalance;
     public InvalidBalanceMisenought(double amount, double currentBalance) {
        super("Снимаемая сумма(" + amount +") должна быть меньше ьнкущего баланса:" + currentBalance );
        this.currentBalance = currentBalance;
    }
    public double getCurrentBalance() { return currentBalance; }
}
