class LastDigit {
    static int lastDigit(int n) {
        n = Math.abs(n);
        return n % 10;
    }

    public static void main(String[] args) {
        System.out.println(lastDigit(-197));
    }
}