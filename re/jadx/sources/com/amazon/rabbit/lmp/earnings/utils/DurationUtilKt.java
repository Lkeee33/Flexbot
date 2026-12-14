package com.amazon.rabbit.lmp.earnings.utils;

import android.content.Context;
import com.amazon.rabbit.lmp.earnings.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.Duration;

/* JADX INFO: compiled from: DurationUtil.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"getDurationInHours", "", "Lorg/joda/time/Duration;", "context", "Landroid/content/Context;", "LMPEarningsViewAndroidLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DurationUtilKt {
    public static final String getDurationInHours(Duration duration, Context context) {
        Intrinsics.checkNotNullParameter(duration, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        int standardHours = (int) duration.getStandardHours();
        String quantityString = context.getResources().getQuantityString(R.plurals.duration_in_hours, standardHours, Integer.valueOf(standardHours));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }
}
