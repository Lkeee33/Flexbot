package com.amazon.rabbit.returns.framework.util;

import android.text.format.DateFormat;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.widgetfeed.QCAggregatedDetailWidgetViewHolder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ReturnsDateFormatter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\"\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J \u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/returns/framework/util/ReturnsDateFormatter;", "", "<init>", "()V", "formatDeadlineDate", "", "deadlineMillis", "", "timeZone", "Ljava/util/TimeZone;", "locale", "Ljava/util/Locale;", "formatDeadline", "ordinalSuffix", FeedbackDaoConstants.COL_OPERATING_HOURS_DAY, "", "ordinalSuffix$RabbitReturnsFramework_Kotlin_release", "bestPattern", "skeleton", "fallback", "TEENS_RANGE_START", "TEENS_RANGE_END", "TEENS_RANGE", "Lkotlin/ranges/IntRange;", "HUNDRED", "TEN", "ONES_PLACE_FIRST", "ONES_PLACE_SECOND", "ONES_PLACE_THIRD", "FALLBACK_DATE_PATTERN", "FALLBACK_DATETIME_PATTERN", "FALLBACK_DATETIME_PATTERN_WITH_MINUTES", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnsDateFormatter {
    private static final String FALLBACK_DATETIME_PATTERN = "h a MMM d";
    private static final String FALLBACK_DATETIME_PATTERN_WITH_MINUTES = "h:mm a MMM d";
    private static final String FALLBACK_DATE_PATTERN = "MMM d";
    private static final int HUNDRED = 100;
    private static final int ONES_PLACE_FIRST = 1;
    private static final int ONES_PLACE_SECOND = 2;
    private static final int ONES_PLACE_THIRD = 3;
    private static final int TEENS_RANGE_END = 13;
    private static final int TEENS_RANGE_START = 11;
    private static final int TEN = 10;
    public static final ReturnsDateFormatter INSTANCE = new ReturnsDateFormatter();
    private static final IntRange TEENS_RANGE = new IntRange(11, 13, 1);

    private ReturnsDateFormatter() {
    }

    private final String bestPattern(Locale locale, String skeleton, String fallback) {
        try {
            String bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, skeleton);
            return bestDateTimePattern == null ? fallback : bestDateTimePattern;
        } catch (RuntimeException unused) {
            return fallback;
        }
    }

    public static /* synthetic */ String formatDeadline$default(ReturnsDateFormatter returnsDateFormatter, long j2, TimeZone timeZone, Locale locale, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
        }
        if ((i2 & 4) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return returnsDateFormatter.formatDeadline(j2, timeZone, locale);
    }

    public static /* synthetic */ String formatDeadlineDate$default(ReturnsDateFormatter returnsDateFormatter, long j2, TimeZone timeZone, Locale locale, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
        }
        if ((i2 & 4) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return returnsDateFormatter.formatDeadlineDate(j2, timeZone, locale);
    }

    public final String formatDeadline(long deadlineMillis, TimeZone timeZone, Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(deadlineMillis);
        boolean z2 = calendar.get(12) != 0;
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        if (!Intrinsics.areEqual(language, locale2.getLanguage())) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(bestPattern(locale, z2 ? "jmMMMd" : "jMMMd", z2 ? FALLBACK_DATETIME_PATTERN_WITH_MINUTES : FALLBACK_DATETIME_PATTERN), locale);
            simpleDateFormat.setTimeZone(timeZone);
            String str = simpleDateFormat.format(calendar.getTime());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        int i2 = calendar.get(5);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(z2 ? QCAggregatedDetailWidgetViewHolder.TIME_FORMAT : "h a", locale2);
        simpleDateFormat2.setTimeZone(timeZone);
        String str2 = simpleDateFormat2.format(calendar.getTime());
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("MMM", locale2);
        simpleDateFormat3.setTimeZone(timeZone);
        return str2 + " " + simpleDateFormat3.format(calendar.getTime()) + " " + i2 + ordinalSuffix$RabbitReturnsFramework_Kotlin_release(i2);
    }

    public final String formatDeadlineDate(long deadlineMillis, TimeZone timeZone, Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(deadlineMillis);
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        if (Intrinsics.areEqual(language, locale2.getLanguage())) {
            int i2 = calendar.get(5);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM", locale2);
            simpleDateFormat.setTimeZone(timeZone);
            return NativeModuleInitializer$$ExternalSyntheticLambda54.m(i2, simpleDateFormat.format(calendar.getTime()), " ", ordinalSuffix$RabbitReturnsFramework_Kotlin_release(i2));
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(bestPattern(locale, "MMMd", "MMM d"), locale);
        simpleDateFormat2.setTimeZone(timeZone);
        String str = simpleDateFormat2.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String ordinalSuffix$RabbitReturnsFramework_Kotlin_release(int day) {
        IntRange intRange = TEENS_RANGE;
        int i2 = intRange.first;
        int i3 = intRange.last;
        int i4 = day % 100;
        if (i2 <= i4 && i4 <= i3) {
            return "th";
        }
        int i5 = day % 10;
        if (i5 == 1) {
            return WeightUnit.STONES;
        }
        if (i5 != 2) {
            return i5 != 3 ? "th" : "rd";
        }
        return "nd";
    }
}
