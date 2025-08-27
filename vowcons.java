class vowcons {
    public static void main(String[] args) {
        String my_str = "hello";
        int vcount = 0;
        int ccount = 0;

        my_str = my_str.toLowerCase(); 

        for (int i = 0; i < my_str.length(); i++) {
            char ch = my_str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vcount++;
            }
            else if (ch >= 'a' && ch <= 'z') { 
                ccount++;
            }
        }

        System.out.println("Vowels: " + vcount);
        System.out.println("Consonants: " + ccount);
    }
}
