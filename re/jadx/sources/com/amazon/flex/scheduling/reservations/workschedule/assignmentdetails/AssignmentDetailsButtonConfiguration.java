package com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AssignmentDetailsButtonConfiguration.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsButtonConfiguration;", "", "canForfeit", "", "canSubstitute", "enableSubstitute", "<init>", "(ZZZ)V", "primaryButton", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsButton;", "getPrimaryButton", "()Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsButton;", "secondaryButton", "getSecondaryButton", "enablePrimaryButton", "enableSecondaryButton", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AssignmentDetailsButtonConfiguration {
    public static final int $stable = 0;
    private final boolean canForfeit;
    private final boolean canSubstitute;
    private final boolean enablePrimaryButton;
    private final boolean enableSecondaryButton;
    private final boolean enableSubstitute;
    private final AssignmentDetailsButton primaryButton;
    private final AssignmentDetailsButton secondaryButton;

    public AssignmentDetailsButtonConfiguration(boolean z2, boolean z3, boolean z4) {
        this.canForfeit = z2;
        this.canSubstitute = z3;
        this.enableSubstitute = z4;
        if (z2 && z3) {
            this.primaryButton = new AssignmentDetailsButton(R.string.calendar_detail_forfeit_time, AssignmentDetailsEvent.OnForfeitButtonPress.INSTANCE);
            this.secondaryButton = new AssignmentDetailsButton(R.string.calendar_detail_substitute_time, AssignmentDetailsEvent.OnSubstituteButtonPress.INSTANCE);
            this.enablePrimaryButton = true;
            this.enableSecondaryButton = z4;
            return;
        }
        if (z2 && !z3) {
            this.primaryButton = new AssignmentDetailsButton(R.string.calendar_detail_forfeit_time, AssignmentDetailsEvent.OnForfeitButtonPress.INSTANCE);
            this.secondaryButton = null;
            this.enablePrimaryButton = true;
            this.enableSecondaryButton = false;
            return;
        }
        if (!z3 || z2) {
            this.primaryButton = null;
            this.secondaryButton = null;
            this.enablePrimaryButton = false;
            this.enableSecondaryButton = false;
            return;
        }
        this.primaryButton = new AssignmentDetailsButton(R.string.calendar_detail_substitute_time, AssignmentDetailsEvent.OnSubstituteButtonPress.INSTANCE);
        this.secondaryButton = null;
        this.enablePrimaryButton = z4;
        this.enableSecondaryButton = false;
    }

    /* JADX INFO: renamed from: enablePrimaryButton, reason: from getter */
    public final boolean getEnablePrimaryButton() {
        return this.enablePrimaryButton;
    }

    /* JADX INFO: renamed from: enableSecondaryButton, reason: from getter */
    public final boolean getEnableSecondaryButton() {
        return this.enableSecondaryButton;
    }

    public final AssignmentDetailsButton getPrimaryButton() {
        return this.primaryButton;
    }

    public final AssignmentDetailsButton getSecondaryButton() {
        return this.secondaryButton;
    }
}
