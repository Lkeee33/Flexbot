package com.amazon.rabbit.android.onroad.presentation.unabletodeliverreasonselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDeliverReasonSelectionCommand.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionCommand;", "", "<init>", "()V", "HandleReasonSelected", "ShowReasonList", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionCommand$HandleReasonSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionCommand$ShowReasonList;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UnableToDeliverReasonSelectionCommand {

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionCommand.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionCommand$HandleReasonSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionCommand;", "option", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;)V", "getOption", "()Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HandleReasonSelected extends UnableToDeliverReasonSelectionCommand {
        private final ReasonOption option;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandleReasonSelected(ReasonOption option) {
            super(null);
            Intrinsics.checkNotNullParameter(option, "option");
            this.option = option;
        }

        public static /* synthetic */ HandleReasonSelected copy$default(HandleReasonSelected handleReasonSelected, ReasonOption reasonOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reasonOption = handleReasonSelected.option;
            }
            return handleReasonSelected.copy(reasonOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReasonOption getOption() {
            return this.option;
        }

        public final HandleReasonSelected copy(ReasonOption option) {
            Intrinsics.checkNotNullParameter(option, "option");
            return new HandleReasonSelected(option);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HandleReasonSelected) && Intrinsics.areEqual(this.option, ((HandleReasonSelected) other).option);
        }

        public final ReasonOption getOption() {
            return this.option;
        }

        public int hashCode() {
            return this.option.hashCode();
        }

        public String toString() {
            return "HandleReasonSelected(option=" + this.option + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionCommand.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionCommand$ShowReasonList;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowReasonList extends UnableToDeliverReasonSelectionCommand {
        public static final ShowReasonList INSTANCE = new ShowReasonList();

        private ShowReasonList() {
            super(null);
        }
    }

    private UnableToDeliverReasonSelectionCommand() {
    }

    public /* synthetic */ UnableToDeliverReasonSelectionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
