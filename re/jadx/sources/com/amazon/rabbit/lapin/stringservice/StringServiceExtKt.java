package com.amazon.rabbit.lapin.stringservice;

import android.icu.text.DateFormat;
import android.icu.text.ListFormatter;
import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.text.NumberFormat;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringServiceExt.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0004\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0005\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\t\u001a;\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\f\u001a\u001a\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001\u001a\u001e\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0001\u001a1\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0002\u0010\u0018\u001a\u001c\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u001c\u001a\u00020\u001b*\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001\u001a\u0014\u0010\u001c\u001a\u00020\u001b*\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001a$\u0010\u001f\u001a\u00020\u0001*\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u001a\u001a\u0010$\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0003\u001a\f\u0010&\u001a\u00020\u0004*\u00020\u0004H\u0002\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"formatDecimal", "", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", InquiryField.FloatField.TYPE2, "", "", "", "maximumFractionDigits", "minimumFractionDigits", "(Lcom/amazon/rabbit/lapin/stringservice/StringService;Ljava/lang/Number;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "formatCurrency", "currency", "(Lcom/amazon/rabbit/lapin/stringservice/StringService;Ljava/lang/Number;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "getFormattedDate", "dateTime", "Ljava/time/ZonedDateTime;", "skeleton", "DEFAULT_TIME_SKELETON", "getFormattedTime", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "Ljava/time/LocalTime;", "formatNumber", "format", "Ljava/text/NumberFormat;", "(Ljava/text/NumberFormat;Ljava/lang/Number;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "formatWithSkeleton", Workflow.CALENDAR, "Landroid/icu/util/Calendar;", "toIcuCalendar", "locale", "Ljava/util/Locale;", "formatList", "items", "", "listType", "Lcom/amazon/rabbit/lapin/stringservice/ListType;", "createListFormatterApi33", "Landroid/icu/text/ListFormatter;", "nanoToMillis", "LapinCommon-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StringServiceExtKt {
    private static final String DEFAULT_TIME_SKELETON = "hmma";

    /* JADX INFO: compiled from: StringServiceExt.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ListType.values().length];
            try {
                iArr[ListType.OR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ListType.UNITS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @RequiresApi(33)
    private static final ListFormatter createListFormatterApi33(Locale locale, ListType listType) {
        ListFormatter.Type type;
        int i2 = listType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[listType.ordinal()];
        if (i2 != 1) {
            type = i2 != 2 ? ListFormatter.Type.AND : ListFormatter.Type.UNITS;
        } else {
            type = ListFormatter.Type.OR;
        }
        ListFormatter listFormatter = ListFormatter.getInstance(locale, type, ListFormatter.Width.WIDE);
        Intrinsics.checkNotNullExpressionValue(listFormatter, "getInstance(...)");
        return listFormatter;
    }

    public static final String formatCurrency(StringService stringService, Number number, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(number, "number");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(stringService.getLocale());
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "getCurrencyInstance(...)");
        if (str != null) {
            currencyInstance.setCurrency(Currency.getInstance(str));
        }
        return formatNumber(currencyInstance, number, num, num2);
    }

    public static /* synthetic */ String formatCurrency$default(StringService stringService, Number number, Integer num, Integer num2, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) != 0) {
            str = null;
        }
        return formatCurrency(stringService, number, num, num2, str);
    }

    public static final String formatDecimal(StringService stringService, int i2) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        String str = NumberFormat.getInstance(stringService.getLocale()).format(Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String formatDecimal(StringService stringService, long j2) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        String str = NumberFormat.getInstance(stringService.getLocale()).format(j2);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String formatDecimal(StringService stringService, Number number, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(number, "number");
        NumberFormat numberFormat = NumberFormat.getInstance(stringService.getLocale());
        Intrinsics.checkNotNull(numberFormat);
        return formatNumber(numberFormat, number, num, num2);
    }

    public static /* synthetic */ String formatDecimal$default(StringService stringService, Number number, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        return formatDecimal(stringService, number, num, num2);
    }

    public static final String formatList(StringService stringService, List<String> items, ListType listType) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        String str = createListFormatterApi33(stringService.getLocale(), listType).format(items);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String formatList$default(StringService stringService, List list, ListType listType, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            listType = null;
        }
        return formatList(stringService, list, listType);
    }

    private static final String formatNumber(NumberFormat numberFormat, Number number, Integer num, Integer num2) {
        if (num != null) {
            numberFormat.setMaximumFractionDigits(num.intValue());
        }
        if (num2 != null) {
            numberFormat.setMinimumFractionDigits(num2.intValue());
        }
        String str = numberFormat.format(number);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final String formatWithSkeleton(StringService stringService, Calendar calendar, String str) {
        String str2 = DateFormat.getInstanceForSkeleton(str, stringService.getLocale()).format(calendar);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static final String getFormattedDate(StringService stringService, ZonedDateTime dateTime, String skeleton) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(skeleton, "skeleton");
        return formatWithSkeleton(stringService, toIcuCalendar(dateTime, stringService.getLocale()), skeleton);
    }

    public static final String getFormattedTime(StringService stringService, LocalTime time, String str) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(time, "time");
        Calendar icuCalendar = toIcuCalendar(time, stringService.getLocale());
        if (str == null) {
            str = DEFAULT_TIME_SKELETON;
        }
        return formatWithSkeleton(stringService, icuCalendar, str);
    }

    public static /* synthetic */ String getFormattedTime$default(StringService stringService, LocalTime localTime, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return getFormattedTime(stringService, localTime, str);
    }

    private static final int nanoToMillis(int i2) {
        return (int) TimeUnit.NANOSECONDS.toMillis(i2);
    }

    private static final Calendar toIcuCalendar(LocalTime localTime, Locale locale) {
        Calendar calendar = Calendar.getInstance(locale);
        calendar.set(11, localTime.getHour());
        calendar.set(12, localTime.getMinute());
        calendar.set(13, localTime.getSecond());
        calendar.set(14, nanoToMillis(localTime.getNano()));
        Intrinsics.checkNotNull(calendar);
        return calendar;
    }

    @VisibleForTesting
    public static final Calendar toIcuCalendar(ZonedDateTime zonedDateTime, Locale locale) {
        Intrinsics.checkNotNullParameter(zonedDateTime, "<this>");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Calendar calendar = Calendar.getInstance(locale);
        calendar.setTimeZone(TimeZone.getTimeZone(zonedDateTime.getZone().getId()));
        calendar.clear();
        calendar.set(zonedDateTime.getYear(), zonedDateTime.getMonthValue() - 1, zonedDateTime.getDayOfMonth(), zonedDateTime.getHour(), zonedDateTime.getMinute(), zonedDateTime.getSecond());
        calendar.set(14, nanoToMillis(zonedDateTime.getNano()));
        Intrinsics.checkNotNull(calendar);
        return calendar;
    }
}
