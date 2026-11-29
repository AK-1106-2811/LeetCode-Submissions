class Solution {
    public String addBinary(String a, String b) {
        int sum = 0;
        int carry = 0;
        String binary_sum = "";
        StringBuilder a_1 = new StringBuilder(a).reverse();
        StringBuilder b_1 = new StringBuilder(b).reverse();
        if(a_1.length() > b_1.length())
        {
            while(a_1.length() > b_1.length())
            {
                b_1.append('0');
            }
        }
        if(a_1.length() < b_1.length())
        {
            while(a_1.length() < b_1.length())
            {
                a_1.append('0');
            }
        }
        for(int i = 0;i<a_1.length();i++)
        {
            if((a_1.charAt(i) == b_1.charAt(i)) && a_1.charAt(i) == '0')
            {
                sum = 0 + carry;
                binary_sum = binary_sum + carry;
                carry = 0;
                sum = 0;
            }
            else if(((a_1.charAt(i) == b_1.charAt(i)) && a_1.charAt(i) == '1'))
            {
                sum = 2 + carry;
                carry = 1;
                sum = (sum % 2 == 0) ? 0 : 1;
                binary_sum = binary_sum + sum;
                sum = 0;
            }
            else
            {
                sum = 1 + carry;
                carry = (sum % 2 == 0) ? 1 : 0;
                sum = (sum % 2 == 0) ? 0 : 1;
                binary_sum = binary_sum + sum;
                sum = 0;
            }
        }
        if(carry == 1)
        {
            binary_sum = binary_sum + carry;
        }
        StringBuilder binary_sum_1 = new StringBuilder(binary_sum).reverse();
        return binary_sum_1.toString();
    }
}
