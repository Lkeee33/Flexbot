package com.amazon.rabbit.pickup.pickupsummary;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.view.Toolbar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryCommand;", "", "<init>", "()V", "Complete", "AddHelpMenuOptions", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryCommand$AddHelpMenuOptions;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryCommand$Complete;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PickupSummaryCommand {

    /* JADX INFO: compiled from: PickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryCommand$AddHelpMenuOptions;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryCommand;", "menuOptions", "", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "<init>", "(Ljava/util/List;)V", "getMenuOptions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddHelpMenuOptions extends PickupSummaryCommand {
        private final List<Toolbar.HelpOption> menuOptions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddHelpMenuOptions(List<Toolbar.HelpOption> menuOptions) {
            super(null);
            Intrinsics.checkNotNullParameter(menuOptions, "menuOptions");
            this.menuOptions = menuOptions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AddHelpMenuOptions copy$default(AddHelpMenuOptions addHelpMenuOptions, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = addHelpMenuOptions.menuOptions;
            }
            return addHelpMenuOptions.copy(list);
        }

        public final List<Toolbar.HelpOption> component1() {
            return this.menuOptions;
        }

        public final AddHelpMenuOptions copy(List<Toolbar.HelpOption> menuOptions) {
            Intrinsics.checkNotNullParameter(menuOptions, "menuOptions");
            return new AddHelpMenuOptions(menuOptions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddHelpMenuOptions) && Intrinsics.areEqual(this.menuOptions, ((AddHelpMenuOptions) other).menuOptions);
        }

        public final List<Toolbar.HelpOption> getMenuOptions() {
            return this.menuOptions;
        }

        public int hashCode() {
            return this.menuOptions.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("AddHelpMenuOptions(menuOptions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.menuOptions);
        }
    }

    /* JADX INFO: compiled from: PickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryCommand$Complete;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryCommand;", "result", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryResult;", "<init>", "(Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryResult;)V", "getResult", "()Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends PickupSummaryCommand {
        private final PickupSummaryResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(PickupSummaryResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, PickupSummaryResult pickupSummaryResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pickupSummaryResult = complete.result;
            }
            return complete.copy(pickupSummaryResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PickupSummaryResult getResult() {
            return this.result;
        }

        public final Complete copy(PickupSummaryResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.result == ((Complete) other).result;
        }

        public final PickupSummaryResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PickupSummaryCommand() {
    }

    public /* synthetic */ PickupSummaryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
