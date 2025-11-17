class MyException extends Exception {
    String msg;

    MyException(String s) {
        msg = s;
    }

    void printMsg() {
        System.out.println(msg);
    }
}

public class DemoString {
    public static void main(String[] args) {
        System.out.println("Apoorav 24csu327");
        try {
            throw new MyException("Custom Exception Occurred!");
        }
        catch (MyException e) {
            e.printMsg();
        }
    }
}
