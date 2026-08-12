/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package load;
import num.Number;
/**
 *
 * @author Admin
 */
public class LoadNumber {
    //Kiem tra xe co phai so ko
    public boolean isNumber(String value){
        if(value.isEmpty() || value.matches("a-zA-Z")){
            return false;
        }
        try{
            Double.parseDouble(value.trim());
            return true;
        }
        catch(NumberFormatException ex){
            return false;
        }
    }
    
    //Kiem tra ca hai so 1 va 2
    public boolean isValid(String number1 , String number2){
        return (isNumber(number1) && isNumber(number2));
    }
    
    //Neu da la so load lai vao number
    public Number load(String number1,String number2){
        if(!isValid(number1, number2)){
            throw new NumberFormatException("Value khong hop le");
        }
        double n1 = Double.parseDouble(number1.trim());
        double n2 = Double.parseDouble(number2.trim());
        
        return new Number(n1,n2);
    }

}
