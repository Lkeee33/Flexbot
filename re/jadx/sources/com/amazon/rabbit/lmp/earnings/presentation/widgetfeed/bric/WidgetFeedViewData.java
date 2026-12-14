package com.amazon.rabbit.lmp.earnings.presentation.widgetfeed.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.WidgetsConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetFeedInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedViewData;", "", "isLoading", "", "widgetsConfig", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;", "widgetData", "Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetData;", "cause", "", "<init>", "(ZLcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetData;Ljava/lang/Throwable;)V", "()Z", "setLoading", "(Z)V", "getWidgetsConfig", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;", "setWidgetsConfig", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/config/WidgetsConfig;)V", "getWidgetData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetData;", "getCause", "()Ljava/lang/Throwable;", "setCause", "(Ljava/lang/Throwable;)V", "updateLoadingAndCause", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WidgetFeedViewData {
    private Throwable cause;
    private boolean isLoading;
    private final WidgetData widgetData;
    private WidgetsConfig widgetsConfig;

    public WidgetFeedViewData() {
        this(false, null, null, null, 15, null);
    }

    public WidgetFeedViewData(boolean z2, WidgetsConfig widgetsConfig, WidgetData widgetData, Throwable th) {
        Intrinsics.checkNotNullParameter(widgetData, "widgetData");
        this.isLoading = z2;
        this.widgetsConfig = widgetsConfig;
        this.widgetData = widgetData;
        this.cause = th;
    }

    public /* synthetic */ WidgetFeedViewData(boolean z2, WidgetsConfig widgetsConfig, WidgetData widgetData, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, (i2 & 2) != 0 ? null : widgetsConfig, (i2 & 4) != 0 ? new WidgetData(null, null, null, 7, null) : widgetData, (i2 & 8) != 0 ? null : th);
    }

    public static /* synthetic */ WidgetFeedViewData copy$default(WidgetFeedViewData widgetFeedViewData, boolean z2, WidgetsConfig widgetsConfig, WidgetData widgetData, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = widgetFeedViewData.isLoading;
        }
        if ((i2 & 2) != 0) {
            widgetsConfig = widgetFeedViewData.widgetsConfig;
        }
        if ((i2 & 4) != 0) {
            widgetData = widgetFeedViewData.widgetData;
        }
        if ((i2 & 8) != 0) {
            th = widgetFeedViewData.cause;
        }
        return widgetFeedViewData.copy(z2, widgetsConfig, widgetData, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetsConfig getWidgetsConfig() {
        return this.widgetsConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WidgetData getWidgetData() {
        return this.widgetData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Throwable getCause() {
        return this.cause;
    }

    public final WidgetFeedViewData copy(boolean isLoading, WidgetsConfig widgetsConfig, WidgetData widgetData, Throwable cause) {
        Intrinsics.checkNotNullParameter(widgetData, "widgetData");
        return new WidgetFeedViewData(isLoading, widgetsConfig, widgetData, cause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetFeedViewData)) {
            return false;
        }
        WidgetFeedViewData widgetFeedViewData = (WidgetFeedViewData) other;
        return this.isLoading == widgetFeedViewData.isLoading && Intrinsics.areEqual(this.widgetsConfig, widgetFeedViewData.widgetsConfig) && Intrinsics.areEqual(this.widgetData, widgetFeedViewData.widgetData) && Intrinsics.areEqual(this.cause, widgetFeedViewData.cause);
    }

    public final Throwable getCause() {
        return this.cause;
    }

    public final WidgetData getWidgetData() {
        return this.widgetData;
    }

    public final WidgetsConfig getWidgetsConfig() {
        return this.widgetsConfig;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        WidgetsConfig widgetsConfig = this.widgetsConfig;
        int iHashCode2 = (this.widgetData.hashCode() + ((iHashCode + (widgetsConfig == null ? 0 : widgetsConfig.hashCode())) * 31)) * 31;
        Throwable th = this.cause;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final void setCause(Throwable th) {
        this.cause = th;
    }

    public final void setLoading(boolean z2) {
        this.isLoading = z2;
    }

    public final void setWidgetsConfig(WidgetsConfig widgetsConfig) {
        this.widgetsConfig = widgetsConfig;
    }

    public String toString() {
        return "WidgetFeedViewData(isLoading=" + this.isLoading + ", widgetsConfig=" + this.widgetsConfig + ", widgetData=" + this.widgetData + ", cause=" + this.cause + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    public final void updateLoadingAndCause(boolean isLoading, Throwable cause) {
        this.isLoading = isLoading;
        this.cause = cause;
    }
}
