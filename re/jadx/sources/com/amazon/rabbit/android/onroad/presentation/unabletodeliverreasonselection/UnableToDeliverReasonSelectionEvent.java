package com.amazon.rabbit.android.onroad.presentation.unabletodeliverreasonselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDeliverReasonSelectionEvent.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent;", "", "<init>", "()V", "LoadData", "ReasonSelected", "ChildAttached", "ChildDetached", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$ChildAttached;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$ChildDetached;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$LoadData;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$ReasonSelected;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UnableToDeliverReasonSelectionEvent {

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$ChildAttached;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ChildAttached extends UnableToDeliverReasonSelectionEvent {
        public static final ChildAttached INSTANCE = new ChildAttached();

        private ChildAttached() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$ChildDetached;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ChildDetached extends UnableToDeliverReasonSelectionEvent {
        public static final ChildDetached INSTANCE = new ChildDetached();

        private ChildDetached() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$LoadData;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadData extends UnableToDeliverReasonSelectionEvent {
        public static final LoadData INSTANCE = new LoadData();

        private LoadData() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent$ReasonSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionEvent;", "option", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;)V", "getOption", "()Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReasonSelected extends UnableToDeliverReasonSelectionEvent {
        private final ReasonOption option;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReasonSelected(ReasonOption option) {
            super(null);
            Intrinsics.checkNotNullParameter(option, "option");
            this.option = option;
        }

        public static /* synthetic */ ReasonSelected copy$default(ReasonSelected reasonSelected, ReasonOption reasonOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reasonOption = reasonSelected.option;
            }
            return reasonSelected.copy(reasonOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReasonOption getOption() {
            return this.option;
        }

        public final ReasonSelected copy(ReasonOption option) {
            Intrinsics.checkNotNullParameter(option, "option");
            return new ReasonSelected(option);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasonSelected) && Intrinsics.areEqual(this.option, ((ReasonSelected) other).option);
        }

        public final ReasonOption getOption() {
            return this.option;
        }

        public int hashCode() {
            return this.option.hashCode();
        }

        public String toString() {
            return "ReasonSelected(option=" + this.option + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private UnableToDeliverReasonSelectionEvent() {
    }

    public /* synthetic */ UnableToDeliverReasonSelectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
