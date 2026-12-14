package com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model;

import android.content.Context;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.offers.utils.FlexTimeUtils;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferredSchedulingTimeRange.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/options/preferredscheduling/viewlayer/model/PreferredSchedulingTimeRange;", "", "<init>", "(Ljava/lang/String;I)V", TakePhotoTaskHandlerContractKt.DEFAULT, "EARLY_MORNING", "MORNING", "AFTERNOON", "EVENING", "LATE_EVENING", "getString", "", "context", "Landroid/content/Context;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PreferredSchedulingTimeRange {
    DEFAULT { // from class: com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange.DEFAULT
        @Override // com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange
        public String getString(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(R.string.preferred_scheduling_datetime_timeRange_default_value);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    },
    EARLY_MORNING { // from class: com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange.EARLY_MORNING
        @Override // com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange
        public String getString(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return FlexTimeUtils.createTimeRangeString(4, 8, context);
        }
    },
    MORNING { // from class: com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange.MORNING
        @Override // com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange
        public String getString(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return FlexTimeUtils.createTimeRangeString(8, 12, context);
        }
    },
    AFTERNOON { // from class: com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange.AFTERNOON
        @Override // com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange
        public String getString(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return FlexTimeUtils.createTimeRangeString(12, 16, context);
        }
    },
    EVENING { // from class: com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange.EVENING
        @Override // com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange
        public String getString(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return FlexTimeUtils.createTimeRangeString(16, 20, context);
        }
    },
    LATE_EVENING { // from class: com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange.LATE_EVENING
        @Override // com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.model.PreferredSchedulingTimeRange
        public String getString(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return FlexTimeUtils.createTimeRangeString(20, 24, context);
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ PreferredSchedulingTimeRange(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<PreferredSchedulingTimeRange> getEntries() {
        return $ENTRIES;
    }

    public abstract String getString(Context context);
}
