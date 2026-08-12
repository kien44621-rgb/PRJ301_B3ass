/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package num;

/**
 *
 * @author Admin
 */
public enum Operator {
    ADD("+"),SUBTRACT("-"),MULTIPLY("*"),DIVIDE("/");

    public final String symbol;
    private Operator(java.lang.String symbol) {
        this.symbol = symbol;
    }
    
    //So sanh xem co dung ki tu ko
    public static Operator fromOperator(String symbol){
        for(Operator op : Operator.values()){
            if(op.symbol.equals(symbol)){
                return op;
            }
        }
        return null;
    }
}
