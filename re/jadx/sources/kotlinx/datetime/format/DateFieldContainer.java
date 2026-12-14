package kotlinx.datetime.format;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface DateFieldContainer {
    Integer getDayOfMonth();

    Integer getDayOfYear();

    Integer getIsoDayOfWeek();

    Integer getMonthNumber();

    Integer getYear();

    void setDayOfMonth(Integer num);

    void setDayOfYear(Integer num);

    void setIsoDayOfWeek(Integer num);

    void setMonthNumber(Integer num);

    void setYear(Integer num);
}
