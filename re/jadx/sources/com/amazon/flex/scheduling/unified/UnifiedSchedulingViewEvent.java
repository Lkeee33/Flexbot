package com.amazon.flex.scheduling.unified;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnifiedSchedulingViewEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/UnifiedSchedulingViewEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "GetScreenTabs", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnifiedSchedulingViewEvent extends ViewEvent {

    /* JADX INFO: compiled from: UnifiedSchedulingViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/unified/UnifiedSchedulingViewEvent$GetScreenTabs;", "Lcom/amazon/flex/scheduling/unified/UnifiedSchedulingViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetScreenTabs implements UnifiedSchedulingViewEvent {
        public static final int $stable = 0;
        public static final GetScreenTabs INSTANCE = new GetScreenTabs();

        private GetScreenTabs() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GetScreenTabs);
        }

        public int hashCode() {
            return -241097761;
        }

        public String toString() {
            return "GetScreenTabs";
        }
    }
}
