class AddLastDigits {
    static int addLastDigits(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        return (a % 10) + (b % 10);
    }

    public static void main(String[] args) {
        System.out.println(addLastDigits(267, -154));
    }
}