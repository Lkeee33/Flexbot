package com.amazon.rabbit.android.presentation.checkin.partner.helpertree;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRowEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/helpertree/HelperRowEvent;", "", "<init>", "()V", "RemoveHelperButtonClickedEvent", "Lcom/amazon/rabbit/android/presentation/checkin/partner/helpertree/HelperRowEvent$RemoveHelperButtonClickedEvent;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class HelperRowEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: HelperRowEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/helpertree/HelperRowEvent$RemoveHelperButtonClickedEvent;", "Lcom/amazon/rabbit/android/presentation/checkin/partner/helpertree/HelperRowEvent;", "helperSessionId", "", "<init>", "(Ljava/lang/String;)V", "getHelperSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RemoveHelperButtonClickedEvent extends HelperRowEvent {
        public static final int $stable = 0;
        private final String helperSessionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoveHelperButtonClickedEvent(String helperSessionId) {
            super(null);
            Intrinsics.checkNotNullParameter(helperSessionId, "helperSessionId");
            this.helperSessionId = helperSessionId;
        }

        public static /* synthetic */ RemoveHelperButtonClickedEvent copy$default(RemoveHelperButtonClickedEvent removeHelperButtonClickedEvent, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = removeHelperButtonClickedEvent.helperSessionId;
            }
            return removeHelperButtonClickedEvent.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHelperSessionId() {
            return this.helperSessionId;
        }

        public final RemoveHelperButtonClickedEvent copy(String helperSessionId) {
            Intrinsics.checkNotNullParameter(helperSessionId, "helperSessionId");
            return new RemoveHelperButtonClickedEvent(helperSessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RemoveHelperButtonClickedEvent) && Intrinsics.areEqual(this.helperSessionId, ((RemoveHelperButtonClickedEvent) other).helperSessionId);
        }

        public final String getHelperSessionId() {
            return this.helperSessionId;
        }

        public int hashCode() {
            return this.helperSessionId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RemoveHelperButtonClickedEvent(helperSessionId=", this.helperSessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private HelperRowEvent() {
    }

    public /* synthetic */ HelperRowEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
