package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>Үндсэн дөрвөн үйлдэл Java-ийн int дүрмийг, percentOf нь double тооцооллыг ашиглана.</p>
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тооны үржвэр; int хязгаар давбал Java-ийн overflow дүрэм үйлчилнэ. */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл хуваалт; бутархай хэсгийг тэг рүү тасална.
     *
     * @throws IllegalArgumentException хуваарь тэг үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /** a нь b-ийн хэдэн хувь болохыг тооцно; b тэг үед 0.0 буцаана. */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
