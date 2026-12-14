package com.amazon.rabbit.localrushretail.business.util;

import android.content.Context;
import com.amazon.rabbit.android.shared.util.Formats;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelUtils.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/util/DateProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getTimeFormat", "", "getDayOfWeek", "", "getMinuteOfDay", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DateProvider {
    private final Context context;

    public DateProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public int getDayOfWeek() {
        return Calendar.getInstance().get(7);
    }

    public int getMinuteOfDay() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    public String getTimeFormat() {
        String timeFormat = Formats.getTimeFormat(this.context);
        Intrinsics.checkNotNullExpressionValue(timeFormat, "getTimeFormat(...)");
        return timeFormat;
    }
}
