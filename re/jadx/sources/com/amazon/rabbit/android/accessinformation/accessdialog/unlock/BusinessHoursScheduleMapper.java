package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.Day;
import com.amazon.rabbit.itinerarycontract.tr.OperationalHours;
import com.amazon.rabbit.itinerarycontract.tr.TimeOfDay;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: BusinessHoursScheduleMapper.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u0016\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0005j\u0002`\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005J\f\u0010\r\u001a\u00020\b*\u00020\fH\u0002J\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007*\u00020\u000bH\u0002¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursScheduleMapper;", "", "<init>", "()V", "map", "", "Lcom/amazon/lastmile/itinerary/models/Day;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Day;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursSchedule;", "operationalHours", "", "Lcom/amazon/rabbit/itinerarycontract/tr/OperationalHours;", "asDaySchedule", "toOpenInterval", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/OpenInterval;", "Lcom/amazon/rabbit/itinerarycontract/tr/OpenInterval;", "isOpen24Hours", "", "toMinuteOfDay", "", "Lcom/amazon/rabbit/itinerarycontract/tr/TimeOfDay;", "(Lcom/amazon/rabbit/itinerarycontract/tr/TimeOfDay;)Ljava/lang/Integer;", "asDay", "Companion", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BusinessHoursScheduleMapper {
    public static final int $stable = 0;
    private static final int DAY_ABBREVIATION_LENGTH = 3;
    private static final int MINUTES_PER_DAY = 1440;
    private static final int MINUTES_PER_HOUR = 60;

    @Inject
    public BusinessHoursScheduleMapper() {
    }

    private final Day asDay(String str) {
        Day day = null;
        if (str.length() < 3) {
            return null;
        }
        String strTake = StringsKt___StringsKt.take(str, 3);
        for (Day day2 : Day.getEntries()) {
            if (StringsKt__StringsJVMKt.startsWith(day2.name(), strTake, true)) {
                day = day2;
                break;
            }
        }
        return day;
    }

    private final BusinessDaySchedule asDaySchedule(OperationalHours operationalHours) {
        if (Intrinsics.areEqual(operationalHours.isOpen, Boolean.FALSE)) {
            return BusinessDaySchedule.ClosedAllDay.INSTANCE;
        }
        List<com.amazon.rabbit.itinerarycontract.tr.OpenInterval> list = operationalHours.openIntervalsList;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            OpenInterval openInterval = toOpenInterval((com.amazon.rabbit.itinerarycontract.tr.OpenInterval) it.next(), Intrinsics.areEqual(operationalHours.isOpen24Hours, Boolean.TRUE));
            if (openInterval != null) {
                arrayList.add(openInterval);
            }
        }
        return arrayList.isEmpty() ? BusinessDaySchedule.OpenHoursUnknown.INSTANCE : new BusinessDaySchedule.Open(arrayList);
    }

    private final Integer toMinuteOfDay(TimeOfDay timeOfDay) {
        Integer num;
        if (timeOfDay == null || (num = timeOfDay.hours) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Integer num2 = timeOfDay.minutes;
        if (num2 != null) {
            return Integer.valueOf((iIntValue * 60) + num2.intValue());
        }
        return null;
    }

    private final OpenInterval toOpenInterval(com.amazon.rabbit.itinerarycontract.tr.OpenInterval openInterval, boolean z2) {
        int iIntValue;
        if (z2) {
            return new OpenInterval(0, 1440);
        }
        Integer minuteOfDay = toMinuteOfDay(openInterval.start);
        if (minuteOfDay != null) {
            int iIntValue2 = minuteOfDay.intValue();
            Integer minuteOfDay2 = toMinuteOfDay(openInterval.end);
            if (minuteOfDay2 != null && (iIntValue = minuteOfDay2.intValue()) > iIntValue2) {
                return new OpenInterval(iIntValue2, iIntValue);
            }
        }
        return null;
    }

    public final Map<Day, BusinessDaySchedule> map(Map<String, OperationalHours> operationalHours) {
        if (operationalHours == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        Set<Map.Entry<String, OperationalHours>> setEntrySet = operationalHours.entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            OperationalHours operationalHours2 = (OperationalHours) entry.getValue();
            Day dayAsDay = asDay(str);
            Pair pair = dayAsDay == null ? null : TuplesKt.to(dayAsDay, asDaySchedule(operationalHours2));
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }
}
