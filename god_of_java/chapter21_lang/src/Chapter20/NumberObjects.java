package Chapter20;

public class NumberObjects {
    public static void main(String[] args) {
        NumberObjects sample = new NumberObjects();

        sample.parseLong("1024");
        sample.parseLong("r1024");
        sample.printOtherVase(1024);
    }

    /**
     * data 라는 문자열을 받아 long 타입으로 변환하여 리턴
     * data 값은 숫자나 문자열이 올 수 있다
     */
    public long parseLong(String data) {
        long retLong = -1;

        try {
            retLong = Long.parseLong(data);
            System.out.println(retLong);
        } catch (NumberFormatException e) {
            System.out.println(data + " is not a number.");
        } catch (Exception e) {

        }
        return retLong;
    }

    /**
     * value로 받은 값을 2진수, 8진수, 16진수로 변환하여 출력
     */
    public void printOtherVase(long value) {
        System.out.println("Original:" + value);
        System.out.println("Binary  :" + Long.toBinaryString(value));
        System.out.println("Hex     :" + Long.toHexString(value));
        System.out.println("Octal   :" + Long.toOctalString(value));
    }
}
