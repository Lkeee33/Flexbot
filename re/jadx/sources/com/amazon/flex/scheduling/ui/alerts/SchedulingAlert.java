package com.amazon.flex.scheduling.ui.alerts;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingAlert.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ@\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/amazon/flex/scheduling/ui/alerts/SchedulingAlert;", "", "titleResourceId", "", "messageResourceId", "messagePayload", "", "", "callToActionText", "<init>", "(Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;)V", "getTitleResourceId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessageResourceId", "()I", "getMessagePayload", "()Ljava/util/List;", "getCallToActionText", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;)Lcom/amazon/flex/scheduling/ui/alerts/SchedulingAlert;", "equals", "", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SchedulingAlert {
    public static final int $stable = 8;
    private final Integer callToActionText;
    private final List<String> messagePayload;
    private final int messageResourceId;
    private final Integer titleResourceId;

    public SchedulingAlert(Integer num, int i2, List<String> messagePayload, Integer num2) {
        Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
        this.titleResourceId = num;
        this.messageResourceId = i2;
        this.messagePayload = messagePayload;
        this.callToActionText = num2;
    }

    public /* synthetic */ SchedulingAlert(Integer num, int i2, List list, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, i2, (i3 & 4) != 0 ? new ArrayList() : list, (i3 & 8) != 0 ? null : num2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SchedulingAlert copy$default(SchedulingAlert schedulingAlert, Integer num, int i2, List list, Integer num2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = schedulingAlert.titleResourceId;
        }
        if ((i3 & 2) != 0) {
            i2 = schedulingAlert.messageResourceId;
        }
        if ((i3 & 4) != 0) {
            list = schedulingAlert.messagePayload;
        }
        if ((i3 & 8) != 0) {
            num2 = schedulingAlert.callToActionText;
        }
        return schedulingAlert.copy(num, i2, list, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getTitleResourceId() {
        return this.titleResourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMessageResourceId() {
        return this.messageResourceId;
    }

    public final List<String> component3() {
        return this.messagePayload;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getCallToActionText() {
        return this.callToActionText;
    }

    public final SchedulingAlert copy(Integer titleResourceId, int messageResourceId, List<String> messagePayload, Integer callToActionText) {
        Intrinsics.checkNotNullParameter(messagePayload, "messagePayload");
        return new SchedulingAlert(titleResourceId, messageResourceId, messagePayload, callToActionText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchedulingAlert)) {
            return false;
        }
        SchedulingAlert schedulingAlert = (SchedulingAlert) other;
        return Intrinsics.areEqual(this.titleResourceId, schedulingAlert.titleResourceId) && this.messageResourceId == schedulingAlert.messageResourceId && Intrinsics.areEqual(this.messagePayload, schedulingAlert.messagePayload) && Intrinsics.areEqual(this.callToActionText, schedulingAlert.callToActionText);
    }

    public final Integer getCallToActionText() {
        return this.callToActionText;
    }

    public final List<String> getMessagePayload() {
        return this.messagePayload;
    }

    public final int getMessageResourceId() {
        return this.messageResourceId;
    }

    public final Integer getTitleResourceId() {
        return this.titleResourceId;
    }

    public int hashCode() {
        Integer num = this.titleResourceId;
        int iM = B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.messageResourceId, (num == null ? 0 : num.hashCode()) * 31, 31), 31, this.messagePayload);
        Integer num2 = this.callToActionText;
        return iM + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "SchedulingAlert(titleResourceId=" + this.titleResourceId + ", messageResourceId=" + this.messageResourceId + ", messagePayload=" + this.messagePayload + ", callToActionText=" + this.callToActionText + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
