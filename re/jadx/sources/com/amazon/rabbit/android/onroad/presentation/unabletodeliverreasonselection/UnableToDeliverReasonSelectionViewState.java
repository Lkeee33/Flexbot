package com.amazon.rabbit.android.onroad.presentation.unabletodeliverreasonselection;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDeliverReasonSelectionViewState.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState;", "", "<init>", "()V", "Loading", "ReasonList", "ChildActive", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState$ChildActive;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState$Loading;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState$ReasonList;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UnableToDeliverReasonSelectionViewState {

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState$ChildActive;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ChildActive extends UnableToDeliverReasonSelectionViewState {
        public static final ChildActive INSTANCE = new ChildActive();

        private ChildActive() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState$Loading;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends UnableToDeliverReasonSelectionViewState {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UnableToDeliverReasonSelectionViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState$ReasonList;", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/UnableToDeliverReasonSelectionViewState;", "sections", "", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonSection;", "<init>", "(Ljava/util/List;)V", "getSections", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReasonList extends UnableToDeliverReasonSelectionViewState {
        private final List<ReasonSection> sections;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReasonList(List<ReasonSection> sections) {
            super(null);
            Intrinsics.checkNotNullParameter(sections, "sections");
            this.sections = sections;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReasonList copy$default(ReasonList reasonList, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = reasonList.sections;
            }
            return reasonList.copy(list);
        }

        public final List<ReasonSection> component1() {
            return this.sections;
        }

        public final ReasonList copy(List<ReasonSection> sections) {
            Intrinsics.checkNotNullParameter(sections, "sections");
            return new ReasonList(sections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReasonList) && Intrinsics.areEqual(this.sections, ((ReasonList) other).sections);
        }

        public final List<ReasonSection> getSections() {
            return this.sections;
        }

        public int hashCode() {
            return this.sections.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ReasonList(sections=", CrashDetailKeys.CLOSED_PARENTHESIS, this.sections);
        }
    }

    private UnableToDeliverReasonSelectionViewState() {
    }

    public /* synthetic */ UnableToDeliverReasonSelectionViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
