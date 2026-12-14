package com.amazon.maps.engagement.model.places;

import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHours.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/maps/engagement/model/places/WeekdayUtility;", "", "<init>", "()V", "CALENDAR_INDEX_OFFSET", "", "calendarToDayOfWeek", "", "Lcom/amazon/maps/engagement/model/places/DayOfWeek;", "[Lcom/amazon/maps/engagement/model/places/DayOfWeek;", "getCurrentWeekday", "isCurrentWeekday", "", "dayOfWeek", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WeekdayUtility {
    private static final int CALENDAR_INDEX_OFFSET = 1;
    public static final WeekdayUtility INSTANCE = new WeekdayUtility();
    private static final DayOfWeek[] calendarToDayOfWeek = {DayOfWeek.SUN, DayOfWeek.MON, DayOfWeek.TUE, DayOfWeek.WED, DayOfWeek.THU, DayOfWeek.FRI, DayOfWeek.SAT};

    private WeekdayUtility() {
    }

    public final DayOfWeek getCurrentWeekday() {
        return calendarToDayOfWeek[Calendar.getInstance().get(7) - 1];
    }

    public final boolean isCurrentWeekday(DayOfWeek dayOfWeek) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        return getCurrentWeekday() == dayOfWeek;
    }
}
