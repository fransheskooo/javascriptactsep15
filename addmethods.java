public class addmethods {

    private boolean[] data;
    private int maxValue;

    public int getMaxValue() {
        return maxValue;
    }

    public boolean[] getData() {
        return data;
    }

    public addmethods(int max) {
        this.maxValue = max;
        data = new boolean[max+1];
    }

    public void add(int val) {
        data[val] = true;
    }

    public void remove(int val) {
        data[val] = false;
    }

    public void show() {
        System.out.print("{");
        boolean first = true;
        for (int i = 0; i < data.length; i++) {
            if (data[i]) {
                if (first) {
                    first = false;
                } else {
                    System.out.print(",");
                }
                System.out.print(i);
            }
        }
        System.out.println("}");
    }

    public addmethods union(addmethods b) {
        int max = this.getMaxValue() > b.getMaxValue() ? this.getMaxValue() : b.getMaxValue();
        addmethods newSet = new addmethods(max);

        boolean[] data1 = this.getData();
        for (int i = 0; i < data1.length; i++) {
            if (data1[i]) newSet.add(i);
        }

        boolean[] data2 = b.getData();
        for (int i = 0; i < data2.length; i++) {
            if (data2[i]) newSet.add(i);
        }

        return newSet;
    }

    public int sumOfElements() {
        int sum = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i]) {
                sum += i;
            }
        }
        return sum;
    }

    public int highest() {
        for (int i = data.length - 1; i >= 0; i--) {
            if (data[i]) {
                return i;
            }
        }
        return -1;
    }

    public int lowest() {
        for (int i = 0; i < data.length; i++) {
            if (data[i]) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        addmethods set1 = new addmethods(100);

        set1.add(56);
        set1.add(23);
        set1.add(12);
        set1.add(45);

        System.out.println("Show Set 1");
        set1.show();

        addmethods set2 = new addmethods(200);

        set2.add(188);
        set2.add(50);
        set2.add(120);

        System.out.println("\nShow Set 2");
        set2.show();

        addmethods set3 = set1.union(set2);

        System.out.println("\nShow Set 3");
        set3.show();

        System.out.println("\nSum of elements in Set 1: " + set1.sumOfElements());
        System.out.println("Highest element in Set 1: " + set1.highest());
        System.out.println("Lowest element in Set 1: " + set1.lowest());

        System.out.println("\nSum of elements in Set 2: " + set2.sumOfElements());
        System.out.println("Highest element in Set 2: " + set2.highest());
        System.out.println("Lowest element in Set 2: " + set2.lowest());
    }
}