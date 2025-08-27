class SICI{
    public static void main(String[] args) {
        double p=2500;
        double r=2.5;
        int t=3;
        double si=(p*r*t)/100;
        System.out.println(si);
        double ci=p*Math.pow(1+r/100,t)-p;
        System.out.println(ci);

    }
}