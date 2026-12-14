package com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model;

import android.content.Context;
import com.amazon.flex.scheduling.R;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferredSchedulingDay.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/options/preferredscheduling/viewlayer/model/PreferredSchedulingDay;", "", "dayValue", "", "<init>", "(Ljava/lang/String;II)V", "getDayValue", "()I", TakePhotoTaskHandlerContractKt.DEFAULT, "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY", "getString", "", "context", "Landroid/content/Context;", "getString$FlexScheduling_Kotlin_release", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PreferredSchedulingDay {
    DEFAULT(R.string.preferred_scheduling_datetime_day_default_value),
    MONDAY(R.string.weekday_mondays),
    TUESDAY(R.string.weekday_tuesdays),
    WEDNESDAY(R.string.weekday_wednesdays),
    THURSDAY(R.string.weekday_thursdays),
    FRIDAY(R.string.weekday_fridays),
    SATURDAY(R.string.weekday_saturdays),
    SUNDAY(R.string.weekday_sundays);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int dayValue;

    PreferredSchedulingDay(int i2) {
        this.dayValue = i2;
    }

    public static EnumEntries<PreferredSchedulingDay> getEntries() {
        return $ENTRIES;
    }

    public final int getDayValue() {
        return this.dayValue;
    }

    public final String getString$FlexScheduling_Kotlin_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(this.dayValue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
