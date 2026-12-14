package com.amazon.flex.scheduling.offers.utils;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.AbsoluteSizeSpan;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.R;
import com.amazon.rabbit.android.data.commonModels.TimeOfDay;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Minutes;

/* JADX INFO: compiled from: FlexTimeUtils.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u001b\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0007*\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0012\u0010\r\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u001a\u0010\u0010\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0012\u0010\u0011\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u001e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f\u001a\n\u0010\u0017\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0018\u001a\u00020\u0019*\u00020\u0002\u001a$\u0010\u001a\u001a\u00020\u001b*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u001e\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u001f"}, d2 = {"minutesBetweenMillis", "", "", "endTimeMillis", "toDateTime", "Lorg/joda/time/DateTime;", "timeZone", "", "formatMillisTo12hrTime", "locale", "Ljava/util/Locale;", "(Ljava/lang/Long;Ljava/util/Locale;)Ljava/lang/String;", "formatMillisTo24hrTime", "formatMillisToTime", "context", "Landroid/content/Context;", "getTimeRangeStringBetweenMillis", "getDurationString", "", "getTimeFormat", "createTimeRangeString", "fromHourOfDay", "toHourOfDay", "ensureUTC", "isTomorrow", "", "asSpannedStringCharacterSize", "Landroid/text/SpannableString;", "sizeId", "value", "getFormattedDurationText", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FlexTimeUtils {
    private static final SpannableString asSpannedStringCharacterSize(String str, Context context, int i2, int i3) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(i2)), String.valueOf(i3).length(), spannableString.length(), 0);
        return spannableString;
    }

    public static final String createTimeRangeString(int i2, int i3, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Exif$$ExternalSyntheticOutline0.m(new TimeOfDay(i2, 0).toLocalTime().toString(getTimeFormat(context)), " - ", new TimeOfDay(i3, 0).toLocalTime().toString(getTimeFormat(context)));
    }

    public static final DateTime ensureUTC(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        DateTimeZone zone = dateTime.getZone();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        if (Intrinsics.areEqual(zone, dateTimeZone)) {
            return dateTime;
        }
        DateTime dateTime2 = dateTime.toDateTime(dateTime.getZone()).toDateTime(dateTimeZone);
        Intrinsics.checkNotNull(dateTime2);
        return dateTime2;
    }

    @Deprecated
    public static final String formatMillisTo12hrTime(Long l2, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (l2 == null) {
            return "N/A";
        }
        String str = new SimpleDateFormat("h:mm aa", locale).format(new Date(l2.longValue()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Deprecated
    public static final String formatMillisTo24hrTime(Long l2, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (l2 == null) {
            return "N/A";
        }
        String str = new SimpleDateFormat("HH:mm", locale).format(new Date(l2.longValue()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String formatMillisToTime(long j2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = DateFormat.getTimeFormat(context).format(new Date(j2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final CharSequence getDurationString(int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i3 = i2 / 60;
        if (i3 > 0) {
            i2 %= 60;
        }
        int i4 = R.dimen.meridianTextFontSizeB200;
        SpannableString spannableString = new SpannableString(" ");
        SpannableString spannableString2 = new SpannableString(" ");
        if (i3 > 0) {
            String string = context.getString(R.string.offers_hours_abbreviated, Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            spannableString = asSpannedStringCharacterSize(string, context, i4, i3);
        }
        if (i2 > 0) {
            String string2 = context.getString(R.string.offers_minutes_abbreviated, Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            spannableString2 = asSpannedStringCharacterSize(string2, context, i4, i2);
        }
        if (i3 <= 0 || i2 <= 0) {
            return i3 > 0 ? spannableString : spannableString2;
        }
        CharSequence charSequenceConcat = TextUtils.concat(spannableString, " ", spannableString2);
        Intrinsics.checkNotNullExpressionValue(charSequenceConcat, "concat(...)");
        return charSequenceConcat;
    }

    public static final CharSequence getFormattedDurationText(int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        String quantityString = i3 > 0 ? context.getResources().getQuantityString(R.plurals.filter_details_hours_abbreviated, i3, Integer.valueOf(i3)) : "";
        Intrinsics.checkNotNull(quantityString);
        String string = i4 > 0 ? context.getString(R.string.offers_minutes_abbreviated, Integer.valueOf(i4)) : "";
        Intrinsics.checkNotNull(string);
        if (i3 <= 0 || i4 <= 0) {
            return i3 > 0 ? quantityString : string;
        }
        CharSequence charSequenceConcat = TextUtils.concat(quantityString, " ", string);
        Intrinsics.checkNotNullExpressionValue(charSequenceConcat, "concat(...)");
        return charSequenceConcat;
    }

    public static final String getTimeFormat(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (DateFormat.is24HourFormat(context)) {
            String string = context.getString(R.string.rabbit_time_format_24);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.rabbit_time_format_12_ampm);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static final String getTimeRangeStringBetweenMillis(long j2, long j3, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Exif$$ExternalSyntheticOutline0.m(DateFormat.getTimeFormat(context).format(new Date(j2)), " - ", DateFormat.getTimeFormat(context).format(new Date(j3)));
    }

    public static final boolean isTomorrow(long j2) {
        return j2 >= DateTime.now(DateTimeZone.UTC).plusDays(1).withTimeAtStartOfDay().getMillis();
    }

    public static final int minutesBetweenMillis(long j2, long j3) {
        return Minutes.minutesBetween(new DateTime(j2), new DateTime(j3)).getMinutes();
    }

    public static final DateTime toDateTime(long j2, String timeZone) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        return new DateTime(j2, DateTimeZone.forID(timeZone));
    }
}
