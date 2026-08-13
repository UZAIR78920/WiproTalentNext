class IsEven {
    static int isEven(int n) {
        if (n % 2 == 0)
            return 2;
        return 1;
    }

    public static void main(String[] args) {
        System.out.println(isEven(8));
    }
}