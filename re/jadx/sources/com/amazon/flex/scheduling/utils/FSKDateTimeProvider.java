package com.amazon.flex.scheduling.utils;

import com.amazon.flex.scheduling.R;
import com.amazon.rabbit.android.data.commonModels.TimeOfDay;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: FSKDateTimeProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0007H&J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0007H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider;", "", "getSystemTime", "", "formattingZone", "Ljava/time/ZoneId;", "getFormattedDate", "", "epochMilli", "timeFormat", "Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider$FSKTimeFormat;", Workflow.CALENDAR, "Ljava/util/Calendar;", "dateTime", "Lorg/joda/time/DateTime;", InquiryField.DateField.TYPE, "Ljava/util/Date;", "timeOfDay", "Lcom/amazon/rabbit/android/data/commonModels/TimeOfDay;", "getNumberPostfixString", InquiryField.FloatField.TYPE2, "", "numberFormat", "Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider$FSKNumberFormat;", "getDateTimeAtStartOfDay", "localDate", "Ljava/time/LocalDate;", "getLocalDate", "zoneId", "FSKTimeFormat", "FSKNumberFormat", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FSKDateTimeProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MILLIS_IN_SECONDS = 1000;

    /* JADX INFO: compiled from: FSKDateTimeProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider$Companion;", "", "<init>", "()V", "MILLIS_IN_SECONDS", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MILLIS_IN_SECONDS = 1000;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FSKDateTimeProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static ZoneId formattingZone(FSKDateTimeProvider fSKDateTimeProvider) {
            return FSKDateTimeProvider.super.formattingZone();
        }
    }

    /* JADX INFO: compiled from: FSKDateTimeProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider$FSKNumberFormat;", "", "resourceId", "", "<init>", "(Ljava/lang/String;II)V", "getResourceId", "()I", "MIN_POSTFIX", "HR_POSTFIX", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FSKNumberFormat {
        MIN_POSTFIX(R.string.offers_minutes_abbreviated),
        HR_POSTFIX(R.string.offers_hours_abbreviated);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int resourceId;

        FSKNumberFormat(int i2) {
            this.resourceId = i2;
        }

        public static EnumEntries<FSKNumberFormat> getEntries() {
            return $ENTRIES;
        }

        public final int getResourceId() {
            return this.resourceId;
        }
    }

    /* JADX INFO: compiled from: FSKDateTimeProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/utils/FSKDateTimeProvider$FSKTimeFormat;", "", "<init>", "(Ljava/lang/String;I)V", "SHORT_TIME", "FULL_TIME", "FULL_TIME_WITH_DAY", "DATE_WITH_DAY", "STANDARD_DATE", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FSKTimeFormat {
        SHORT_TIME,
        FULL_TIME,
        FULL_TIME_WITH_DAY,
        DATE_WITH_DAY,
        STANDARD_DATE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<FSKTimeFormat> getEntries() {
            return $ENTRIES;
        }
    }

    default ZoneId formattingZone() {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        return zoneIdSystemDefault;
    }

    DateTime getDateTimeAtStartOfDay(LocalDate localDate);

    String getFormattedDate(long epochMilli, FSKTimeFormat timeFormat);

    String getFormattedDate(TimeOfDay timeOfDay, FSKTimeFormat timeFormat);

    String getFormattedDate(Calendar calendar, FSKTimeFormat timeFormat);

    String getFormattedDate(Date date, FSKTimeFormat timeFormat);

    String getFormattedDate(DateTime dateTime, FSKTimeFormat timeFormat);

    LocalDate getLocalDate(long epochMilli, String zoneId);

    LocalDate getLocalDate(DateTime date, String zoneId);

    String getNumberPostfixString(int number, FSKNumberFormat numberFormat);

    long getSystemTime();
}
