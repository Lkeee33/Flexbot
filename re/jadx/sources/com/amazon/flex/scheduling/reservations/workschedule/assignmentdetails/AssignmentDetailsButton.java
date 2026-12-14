package com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssignmentDetailsButtonConfiguration.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsButton;", "", "buttonTextId", "", "buttonClickEvent", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "<init>", "(ILcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;)V", "getButtonTextId", "()I", "getButtonClickEvent", "()Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsEvent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AssignmentDetailsButton {
    public static final int $stable = 0;
    private final AssignmentDetailsEvent buttonClickEvent;
    private final int buttonTextId;

    public AssignmentDetailsButton(int i2, AssignmentDetailsEvent buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        this.buttonTextId = i2;
        this.buttonClickEvent = buttonClickEvent;
    }

    public static /* synthetic */ AssignmentDetailsButton copy$default(AssignmentDetailsButton assignmentDetailsButton, int i2, AssignmentDetailsEvent assignmentDetailsEvent, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = assignmentDetailsButton.buttonTextId;
        }
        if ((i3 & 2) != 0) {
            assignmentDetailsEvent = assignmentDetailsButton.buttonClickEvent;
        }
        return assignmentDetailsButton.copy(i2, assignmentDetailsEvent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getButtonTextId() {
        return this.buttonTextId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AssignmentDetailsEvent getButtonClickEvent() {
        return this.buttonClickEvent;
    }

    public final AssignmentDetailsButton copy(int buttonTextId, AssignmentDetailsEvent buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        return new AssignmentDetailsButton(buttonTextId, buttonClickEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssignmentDetailsButton)) {
            return false;
        }
        AssignmentDetailsButton assignmentDetailsButton = (AssignmentDetailsButton) other;
        return this.buttonTextId == assignmentDetailsButton.buttonTextId && Intrinsics.areEqual(this.buttonClickEvent, assignmentDetailsButton.buttonClickEvent);
    }

    public final AssignmentDetailsEvent getButtonClickEvent() {
        return this.buttonClickEvent;
    }

    public final int getButtonTextId() {
        return this.buttonTextId;
    }

    public int hashCode() {
        return this.buttonClickEvent.hashCode() + (Integer.hashCode(this.buttonTextId) * 31);
    }

    public String toString() {
        return "AssignmentDetailsButton(buttonTextId=" + this.buttonTextId + ", buttonClickEvent=" + this.buttonClickEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
