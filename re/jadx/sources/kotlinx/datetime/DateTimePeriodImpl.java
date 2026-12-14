package kotlinx.datetime;

/* JADX INFO: compiled from: DateTimePeriod.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DateTimePeriodImpl extends DateTimePeriod {
    public final int days;
    public final int totalMonths;
    public final long totalNanoseconds;

    public DateTimePeriodImpl(int i2, int i3, long j2) {
        super(null);
        this.totalMonths = i2;
        this.days = i3;
        this.totalNanoseconds = j2;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final int getDays() {
        return this.days;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final int getTotalMonths$kotlinx_datetime() {
        return this.totalMonths;
    }

    @Override // kotlinx.datetime.DateTimePeriod
    public final long getTotalNanoseconds$kotlinx_datetime() {
        return this.totalNanoseconds;
    }
}
