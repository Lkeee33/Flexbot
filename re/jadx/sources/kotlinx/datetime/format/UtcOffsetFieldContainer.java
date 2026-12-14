package kotlinx.datetime.format;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface UtcOffsetFieldContainer {
    Integer getMinutesOfHour();

    Integer getSecondsOfMinute();

    Integer getTotalHoursAbs();

    Boolean isNegative();

    void setMinutesOfHour(Integer num);

    void setNegative(Boolean bool);

    void setSecondsOfMinute(Integer num);

    void setTotalHoursAbs(Integer num);
}
