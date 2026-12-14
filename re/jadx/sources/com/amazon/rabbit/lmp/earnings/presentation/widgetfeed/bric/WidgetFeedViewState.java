package com.amazon.rabbit.lmp.earnings.presentation.widgetfeed.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetFeedInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedViewState;", "", "data", "Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedViewData;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedViewData;)V", "getData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedViewData;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WidgetFeedViewState {
    private final WidgetFeedViewData data;

    public WidgetFeedViewState(WidgetFeedViewData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public static /* synthetic */ WidgetFeedViewState copy$default(WidgetFeedViewState widgetFeedViewState, WidgetFeedViewData widgetFeedViewData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            widgetFeedViewData = widgetFeedViewState.data;
        }
        return widgetFeedViewState.copy(widgetFeedViewData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WidgetFeedViewData getData() {
        return this.data;
    }

    public final WidgetFeedViewState copy(WidgetFeedViewData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new WidgetFeedViewState(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WidgetFeedViewState) && Intrinsics.areEqual(this.data, ((WidgetFeedViewState) other).data);
    }

    public final WidgetFeedViewData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "WidgetFeedViewState(data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
