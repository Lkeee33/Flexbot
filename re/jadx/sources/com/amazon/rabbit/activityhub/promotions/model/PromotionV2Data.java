package com.amazon.rabbit.activityhub.promotions.model;

import com.amazon.rabbit.activityhub.challenges.model.Challenge;
import com.amazon.rabbit.activityhub.challenges.model.Outcome;
import com.amazon.rabbit.activityhub.challenges.model.OutcomeData;
import com.amazon.rabbit.activityhub.extensions.ActivityHubDateFormat;
import com.amazon.rabbit.activityhub.extensions.StringServiceExtKt;
import com.amazon.rabbit.activityhub.objectives.ObjectiveProgress;
import com.amazon.rabbit.blockextension.taskhandlers.CompareAgainstSntpTimeTask;
import com.amazon.rabbit.lapin.stringservice.StringKeyV2;
import com.amazon.rabbit.lapin.stringservice.StringService;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PromotionV2Data.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001:\u0001+J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H&J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H&J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010&\u001a\u00020\u0014H&J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H&J\u0018\u0010(\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotions/model/PromotionV2Data;", "Lcom/amazon/rabbit/activityhub/challenges/model/Challenge;", "startDateTime", "Ljava/time/ZonedDateTime;", "getStartDateTime", "()Ljava/time/ZonedDateTime;", "endDateTime", "getEndDateTime", "outcome", "Lcom/amazon/rabbit/activityhub/challenges/model/Outcome;", "getOutcome", "()Lcom/amazon/rabbit/activityhub/challenges/model/Outcome;", "type", "Lcom/amazon/rabbit/activityhub/promotions/model/PromotionV2Type;", "getType", "()Lcom/amazon/rabbit/activityhub/promotions/model/PromotionV2Type;", "status", "Lcom/amazon/rabbit/activityhub/promotions/model/PromotionV2Status;", "now", CompareAgainstSntpTimeTask.IS_EXPIRED_OUTPUT_KEY, "", "isCompleted", "isInProgress", "isUpcoming", "inProgressPromotionEndsInDays", "", "getOutcomeImageID", "", "(Ljava/time/ZonedDateTime;)Ljava/lang/Integer;", "getCellTitle", "", "stringService", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "getCellDescription", "getHistoryDescription", "getCellProgress", "getDetailsTitle", "getDetailsDescription", "hasDetailsExtraConditions", "getDetailsExtraConditionsPoints", "getDetailsWidgetTitle", "getDetailsWidgetDescription", "shouldShowProgress", "StringKey", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PromotionV2Data extends Challenge {

    /* JADX INFO: compiled from: PromotionV2Data.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getCellDescription(PromotionV2Data promotionV2Data, StringService stringService, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(stringService, "stringService");
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.getCellDescription(stringService, now);
        }

        @Deprecated
        public static String getCellProgress(PromotionV2Data promotionV2Data, StringService stringService) {
            Intrinsics.checkNotNullParameter(stringService, "stringService");
            return PromotionV2Data.super.getCellProgress(stringService);
        }

        @Deprecated
        public static String getDetailsWidgetDescription(PromotionV2Data promotionV2Data, StringService stringService) {
            Intrinsics.checkNotNullParameter(stringService, "stringService");
            return PromotionV2Data.super.getDetailsWidgetDescription(stringService);
        }

        @Deprecated
        public static String getHistoryDescription(PromotionV2Data promotionV2Data, StringService stringService) {
            Intrinsics.checkNotNullParameter(stringService, "stringService");
            return PromotionV2Data.super.getHistoryDescription(stringService);
        }

        @Deprecated
        public static Integer getOutcomeImageID(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.getOutcomeImageID(now);
        }

        @Deprecated
        public static long inProgressPromotionEndsInDays(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.inProgressPromotionEndsInDays(now);
        }

        @Deprecated
        public static boolean isCompleted(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.isCompleted(now);
        }

        @Deprecated
        public static boolean isExpired(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.isExpired(now);
        }

        @Deprecated
        public static boolean isInProgress(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.isInProgress(now);
        }

        @Deprecated
        public static boolean isUpcoming(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.isUpcoming(now);
        }

        @Deprecated
        public static boolean shouldShowProgress(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.shouldShowProgress(now);
        }

        @Deprecated
        public static PromotionV2Status status(PromotionV2Data promotionV2Data, ZonedDateTime now) {
            Intrinsics.checkNotNullParameter(now, "now");
            return PromotionV2Data.super.status(now);
        }
    }

    /* JADX INFO: compiled from: PromotionV2Data.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotions/model/PromotionV2Data$StringKey;", "Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DESCRIPTION_STATE_ACTIVE", "DESCRIPTION_STATE_COMPLETED", "DESCRIPTION_STATE_UPCOMING", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum StringKey implements StringKeyV2 {
        DESCRIPTION_STATE_ACTIVE("PromotionV2Cell_State_Active"),
        DESCRIPTION_STATE_COMPLETED("PromotionV2Cell_State_Completed"),
        DESCRIPTION_STATE_UPCOMING("PromotionV2Cell_State_Upcoming");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        StringKey(String str) {
            this.value = str;
        }

        public static EnumEntries<StringKey> getEntries() {
            return $ENTRIES;
        }

        @Override // com.amazon.rabbit.lapin.stringservice.StringKeyV2
        public String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: PromotionV2Data.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PromotionV2Status.values().length];
            try {
                iArr[PromotionV2Status.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PromotionV2Status.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PromotionV2Status.UPCOMING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PromotionV2Status.EXPIRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    default String getCellDescription(StringService stringService, ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        Intrinsics.checkNotNullParameter(now, "now");
        int i2 = WhenMappings.$EnumSwitchMapping$0[status(now).ordinal()];
        if (i2 == 1) {
            return stringService.getString(StringKey.DESCRIPTION_STATE_COMPLETED, StringServiceExtKt.getFormattedDate(stringService, getEndDateTime(), ActivityHubDateFormat.MONTH_DAY));
        }
        if (i2 == 2) {
            return stringService.getString(StringKey.DESCRIPTION_STATE_ACTIVE, StringServiceExtKt.getFormattedDate(stringService, getEndDateTime(), ActivityHubDateFormat.MONTH_DAY));
        }
        if (i2 == 3) {
            return stringService.getString(StringKey.DESCRIPTION_STATE_UPCOMING, StringServiceExtKt.getFormattedDate(stringService, getStartDateTime(), ActivityHubDateFormat.MONTH_DAY));
        }
        if (i2 == 4) {
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }

    default String getCellProgress(StringService stringService) {
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        if (!(getOutcome() instanceof OutcomeData)) {
            return "";
        }
        Object outcome = getOutcome();
        Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.amazon.rabbit.activityhub.challenges.model.OutcomeData");
        return ((OutcomeData) outcome).outcomeString(stringService);
    }

    String getCellTitle(StringService stringService);

    String getDetailsDescription(StringService stringService);

    String getDetailsExtraConditionsPoints(StringService stringService);

    String getDetailsTitle(StringService stringService);

    default String getDetailsWidgetDescription(StringService stringService) {
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        if (!(getOutcome() instanceof OutcomeData)) {
            return "";
        }
        Object outcome = getOutcome();
        Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.amazon.rabbit.activityhub.challenges.model.OutcomeData");
        return ((OutcomeData) outcome).detailsDescriptionString(stringService);
    }

    String getDetailsWidgetTitle(StringService stringService, ZonedDateTime now);

    ZonedDateTime getEndDateTime();

    default String getHistoryDescription(StringService stringService) {
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        if (!(getOutcome() instanceof OutcomeData)) {
            return "";
        }
        Object outcome = getOutcome();
        Intrinsics.checkNotNull(outcome, "null cannot be cast to non-null type com.amazon.rabbit.activityhub.challenges.model.OutcomeData");
        return ((OutcomeData) outcome).historyString(stringService);
    }

    Outcome getOutcome();

    default Integer getOutcomeImageID(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        Object outcome = getOutcome();
        OutcomeData outcomeData = outcome instanceof OutcomeData ? (OutcomeData) outcome : null;
        if (outcomeData != null) {
            return Integer.valueOf((isInProgress(now) || isCompleted(now)) ? outcomeData.getOutcomeImageIDEnabled() : outcomeData.getOutcomeImageIDDisabled());
        }
        return null;
    }

    ZonedDateTime getStartDateTime();

    PromotionV2Type getType();

    boolean hasDetailsExtraConditions();

    default long inProgressPromotionEndsInDays(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        if (isInProgress(now)) {
            return ChronoUnit.DAYS.between(now, getEndDateTime()) + 1;
        }
        return 0L;
    }

    default boolean isCompleted(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        return status(now) == PromotionV2Status.COMPLETED;
    }

    default boolean isExpired(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        return status(now) == PromotionV2Status.EXPIRED;
    }

    default boolean isInProgress(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        return status(now) == PromotionV2Status.IN_PROGRESS;
    }

    default boolean isUpcoming(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        return status(now) == PromotionV2Status.UPCOMING;
    }

    default boolean shouldShowProgress(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        return isInProgress(now) || isCompleted(now);
    }

    default PromotionV2Status status(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        ObjectiveProgress progress = getProgress();
        if (progress != null && progress.isComplete()) {
            return PromotionV2Status.COMPLETED;
        }
        if (getStartDateTime().isAfter(now)) {
            return PromotionV2Status.UPCOMING;
        }
        return ((getStartDateTime().isBefore(now) || getStartDateTime().isEqual(now)) && getEndDateTime().isAfter(now)) ? PromotionV2Status.IN_PROGRESS : PromotionV2Status.EXPIRED;
    }
}
