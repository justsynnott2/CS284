//Justin Synnott - Section C - I pledge my honor that I have abided by the Stevens Honor System
public class BinaryNumber {

    private int[] data;
    private int length;

    //Constructor that creates a BinaryNumber with an inner array of size equal to the inputted length
    public BinaryNumber(int length) {
        this.length = length;
        data = new int[length];
    }

    //Constructor that creates a BinaryNumber with an inner array with values indicated by the given string
    public BinaryNumber(String str) {
        length = str.length();
        data = new int[length];
        for (int bit = 0; bit < length; bit++) {
            data[bit] = Character.getNumericValue(str.charAt(bit));
        }
    }

    //Returns the length
    public int getLength() {
        return length;
    }

    //Returns the digit at the given index
    public int getDigit(int index) {
        try {
            return data[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.print("Index does not exist!: ");
            return -1;
        }
    }

    //Returns the inner array
    public int[] getInnerArray() {
        return data;
    }

    //Computes the bitwise or of two binary numbers
    //Creates an integer array based on two binary numbers of the same size
    //If there is 1 in the index of either binary number, then that index of this array will also contain a 1
    //Returns this new array
    public static int[] bwor(BinaryNumber bn1, BinaryNumber bn2) {
        if (bn1.getLength() != bn2.getLength()) {
            throw new IllegalArgumentException("Inputted BinaryNumbers must be of the same length!");
        } else {
            int[] bwor = new int[bn1.getLength()];
            for (int bit = 0; bit < bn1.getLength(); bit++) {
                if (bn1.getDigit(bit) == 1 || bn2.getDigit(bit) == 1) {
                    bwor[bit] = 1;
                } else {
                    bwor[bit] = 0;
                }
            }
            return bwor;
        }
    }

    //Computes the bitwise and of two binary numbers
    //Creates an integer array based on two binary numbers of the same size
    //If there is 1 in the index of both binary numbers, then that index of this array will also contain a 1
    //Returns this new array
    public static int[] bwand(BinaryNumber bn1, BinaryNumber bn2) {
        if (bn1.getLength() != bn2.getLength()) {
            throw new IllegalArgumentException("Inputted BinaryNumbers must be of the same length!");
        } else {
            int[] bwand = new int[bn1.getLength()];
            for (int bit = 0; bit < bn1.getLength(); bit++) {
                if (bn1.getDigit(bit) == 1 && bn2.getDigit(bit) == 1) {
                    bwand[bit] = 1;
                } else {
                    bwand[bit] = 0;
                }
            }
            return bwand;
        }
    }

    //Performs a bit shift based on the given direction and amount
    //-1 represents a left shift and 1 a right shift
    //The amount specifies how many digits the binary number will be shifted
    //This method mutates the binary number it is applied to
    public void bitShift(int direction, int amount) {
        if (Math.abs(direction) != 1) {
            throw new IllegalArgumentException("Direction must be either -1 or 1");
        } else {

            if (direction == -1) {
                int[] newData = new int[length + amount];
                for (int index = 0; index < data.length; index++) {
                    newData[index] = data[index];
                }
                data = newData;
            } else {
                int[] newData = new int[length - amount];
                for (int index = 0; index < newData.length; index++) {
                    newData[index] = data[index];
                }
                data = newData;
            }

            length = data.length;
        }
    }

    //Adds the given binary number to the receiving binary number
    public void add(BinaryNumber aBinaryNumber) {
        //if(aBinaryNumber.getClass() != )

        //Initializes two arrays to hold the two arrays based on their lengths
        int[] biggerArray = null;
        int[] smallerArray = null;

        //If aBinaryNumber is larger, biggerArray references it's inner array, otherwise smallerArray does
        //Vice-versa for the BinaryNumber being acted on
        if(aBinaryNumber.getLength() > length){
            biggerArray = aBinaryNumber.getInnerArray();
            smallerArray = data;
        }
        else{
            biggerArray = data;
            smallerArray = aBinaryNumber.getInnerArray();
        }

        //Initializes array to hold the result
        int[] result = new int[biggerArray.length];

        //Initializes two ints, one to hold the carry and one for the sum
        int carry = 0;
        int sum = 0;
        //Loops through the bigger array
        for(int bit = 0; bit < biggerArray.length; bit++){

            //Tries to add the values located in the same index and the carried value
            //If the index does not exist in one of the arrays, instead add the carry and the value at the index in the larger array
            //Then check if this sum can be represented in binary, if not update the cary and sum accordingly
            try{
                sum = biggerArray[(biggerArray.length - 1) - bit] + smallerArray[(smallerArray.length -1) - bit] + carry;

            }
            catch(ArrayIndexOutOfBoundsException e){
                sum = biggerArray[(biggerArray.length - 1) - bit] + carry;
            }
            finally {

                if(sum >= 2){
                    carry = sum / 2;
                    sum -= 2;
                }
                else{
                    carry = 0;
                }

                result[(biggerArray.length - 1) - bit] = sum;
            }

        }

        //If the end of the larger array is reached and carry contains a non-zero value,
        //Create a new array that is one larger than result, place the carry in front, and copy result into this new array
        //Then set result to reference this larger array
        if(carry != 0){
            int[] expandResult = new int[result.length + 1];
            expandResult[0] = carry;
            for(int bit = 1; bit < expandResult.length; bit++){
                expandResult[bit] = result[bit - 1];
            }
            result = expandResult;
        }

        //Sets data to reference the result array
        data = result;

    }

    //Represents the BinaryNumber in binary
    @Override
    public String toString(){
        String result = "";
        for(int bit: data){
            result += String.valueOf(bit);
        }
        return result;
    }

    //Converts the receiving binary number into decimal
    public int toDecimal(){
        int toDecimal = 0;
        for (int bit = 0; bit <= length-1; bit++){
            toDecimal += data[bit] * Math.pow(2, (length -1) - bit);
        }
        return toDecimal;
    }

}
