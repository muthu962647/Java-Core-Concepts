package com.example.muthu.quiz_app.Excercices;

class CustomException extends Exception{
    CustomException(String msg){
        super(msg);
    }
}

class Check {
    static {
        System.out.println("Checking First");
    }

    public void checkThrows() throws Exception{
        throw new Exception("Throwing Exception");
    }
}

public class ExceptionMachine {

    static {
        System.out.println("Hello first");
    }

    public static void main(String[] args) {
        try{

            Check check = new Check();
            check.checkThrows();
            int k = 10/0;
            int[] arr = new int[4];
            arr[5] = 10;
            throw new CustomException("Custom Exception Throwing");
//            throw new RuntimeException("Just for Fun i am throwing it");
        }catch (ArithmeticException e){
            System.out.println("Divison by 0 Error occured");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Please try within the Limit");
        }
        catch (CustomException e ){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
