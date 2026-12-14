package com.amazon.rabbit.lmp.earnings.presentation.widgetfeed.bric;

import com.amazon.rabbit.lmp.earnings.metrics.WidgetFeedAction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WidgetFeedInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/RefreshAction;", "", "<init>", "(Ljava/lang/String;I)V", "TAP", "SWIPE_REFRESH", "toMetricAction", "Lcom/amazon/rabbit/lmp/earnings/metrics/WidgetFeedAction;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RefreshAction {
    TAP,
    SWIPE_REFRESH;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: WidgetFeedInteractor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RefreshAction.values().length];
            try {
                iArr[RefreshAction.TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RefreshAction.SWIPE_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<RefreshAction> getEntries() {
        return $ENTRIES;
    }

    public final WidgetFeedAction toMetricAction() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return WidgetFeedAction.TAP;
        }
        if (i2 == 2) {
            return WidgetFeedAction.SWIPE_REFRESH;
        }
        throw new NoWhenBranchMatchedException();
    }
}
