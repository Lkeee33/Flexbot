package com.amazon.rabbit.pickup.dasegrocery.waitforwork;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitForWorkInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand;", "", "<init>", "()V", "Complete", "ManualPickup", "EndWork", "UpdateToolbarTitle", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$Complete;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$EndWork;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$ManualPickup;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$UpdateToolbarTitle;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WaitForWorkCommand {

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$Complete;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand;", "contract", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkContract;", "<init>", "(Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkContract;)V", "getContract$RabbitPickup_Kotlin_release", "()Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkContract;", "component1", "component1$RabbitPickup_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends WaitForWorkCommand {
        private final WaitForWorkContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(WaitForWorkContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, WaitForWorkContract waitForWorkContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                waitForWorkContract = complete.contract;
            }
            return complete.copy(waitForWorkContract);
        }

        /* JADX INFO: renamed from: component1$RabbitPickup_Kotlin_release, reason: from getter */
        public final WaitForWorkContract getContract() {
            return this.contract;
        }

        public final Complete copy(WaitForWorkContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Complete(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.contract, ((Complete) other).contract);
        }

        public final WaitForWorkContract getContract$RabbitPickup_Kotlin_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Complete(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$EndWork;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EndWork extends WaitForWorkCommand {
        public static final EndWork INSTANCE = new EndWork();

        private EndWork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$ManualPickup;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ManualPickup extends WaitForWorkCommand {
        public static final ManualPickup INSTANCE = new ManualPickup();

        private ManualPickup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand$UpdateToolbarTitle;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkCommand;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateToolbarTitle extends WaitForWorkCommand {
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateToolbarTitle(String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public static /* synthetic */ UpdateToolbarTitle copy$default(UpdateToolbarTitle updateToolbarTitle, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = updateToolbarTitle.title;
            }
            return updateToolbarTitle.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final UpdateToolbarTitle copy(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new UpdateToolbarTitle(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateToolbarTitle) && Intrinsics.areEqual(this.title, ((UpdateToolbarTitle) other).title);
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UpdateToolbarTitle(title=", this.title, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private WaitForWorkCommand() {
    }

    public /* synthetic */ WaitForWorkCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
