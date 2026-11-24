public final class Balance {
    private final long summa;
    private final Currency cur;

    public Balance(long summa, Currency curr) {
        if (summa < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }
        if (curr == null) {
            throw new IllegalArgumentException("Валюта не может быть null");
        }
        this.summa = summa;
        this.cur = curr;
    }

    public Balance add(Balance other) {
        if (other == null) {
            throw new IllegalArgumentException("Баланс не может быть null");
        }
        Balance converted = other.convertTo(this.cur);
        long newSum = Math.addExact(this.summa, converted.summa);
        return new Balance(newSum, this.cur);
    }

    public Balance subtract(Balance other) {
        if (other == null) {
            throw new IllegalArgumentException("Баланс не может быть null");
        }
        Balance converted = other.convertTo(this.cur);
        if (converted.summa > this.summa) {
            throw new IllegalArgumentException("Недостаточно средств");
        }
        long newSum = Math.subtractExact(this.summa, converted.summa);
        return new Balance(newSum, this.cur);
    }

    public Balance convertTo(Currency target) {
        if (target == null) {
            throw new IllegalArgumentException("Валюта не может быть null");
        }
        if (target == this.cur) {
            return this;
        }
        long result = Math.multiplyExact(this.summa, this.cur.getPriceInRublesKopecks())
                / target.getPriceInRublesKopecks();
        return new Balance(result, target);
    }

    public long getSumma() {
        return summa;
    }

    public Currency getCur() {
        return cur;
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", summa / 100.0, cur.getSymbol());
    }
}