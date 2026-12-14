package com.amazon.flex.scheduling.unified;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.offer.OfferTabs;
import com.amazon.flex.scheduling.mvi.ViewState;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnifiedSchedulingViewState.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/UnifiedSchedulingViewState;", "Lcom/amazon/flex/scheduling/mvi/ViewState;", "DisplayTabs", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnifiedSchedulingViewState extends ViewState {

    /* JADX INFO: compiled from: UnifiedSchedulingViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/unified/UnifiedSchedulingViewState$DisplayTabs;", "Lcom/amazon/flex/scheduling/unified/UnifiedSchedulingViewState;", "tabs", "", "Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "<init>", "(Ljava/util/List;)V", "getTabs", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayTabs implements UnifiedSchedulingViewState {
        public static final int $stable = 8;
        private final List<OfferTabs> tabs;

        /* JADX WARN: Multi-variable type inference failed */
        public DisplayTabs(List<? extends OfferTabs> tabs) {
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            this.tabs = tabs;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayTabs copy$default(DisplayTabs displayTabs, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = displayTabs.tabs;
            }
            return displayTabs.copy(list);
        }

        public final List<OfferTabs> component1() {
            return this.tabs;
        }

        public final DisplayTabs copy(List<? extends OfferTabs> tabs) {
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            return new DisplayTabs(tabs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayTabs) && Intrinsics.areEqual(this.tabs, ((DisplayTabs) other).tabs);
        }

        public final List<OfferTabs> getTabs() {
            return this.tabs;
        }

        public int hashCode() {
            return this.tabs.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("DisplayTabs(tabs=", CrashDetailKeys.CLOSED_PARENTHESIS, this.tabs);
        }
    }
}
