package shop;

/** Half a cent and more becomes one cent: 1498.5 gives 1499, not 1498. */
class Rounding {

    static int percent(int cents, int percent) {
        return (cents * percent + 50) / 100;
    }
}
