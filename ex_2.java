package assignments.assi_2;

class Counter {

    private int count;

    public void setoZero() {
        count = 0;
    }

    public void addOne() {
        count++;
    }

    public void subtract() {
        count--;
        if (count < 0) {
            count = 0;
            System.out.println("error negative value");
        }
    }

    public int current_count() {
        return this.count;
    }

    @Override
    public String toString() {
        return "current count is: " + this.current_count();
    }

    public void print_count() {
        System.out.println(this.toString());
    }

    public boolean equals(Counter obj) {
        if (this.current_count() == obj.current_count()) {
            return true;
        } else {
            return false;
        }
    }
}

public class ex_2 {

    public static void main(String[] args) {

        Counter c1 = new Counter();
        Counter c2 = new Counter();

        c1.addOne();
        c2.subtract();

        c1.print_count();
        c2.print_count();

        c2.addOne();
        System.out.print(c1.equals(c2));

    }

}

// output:
// error negative value
// current count is: 1
// current count is: 0
// true
