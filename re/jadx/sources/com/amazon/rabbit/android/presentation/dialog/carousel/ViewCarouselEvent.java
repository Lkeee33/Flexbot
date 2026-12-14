package com.amazon.rabbit.android.presentation.dialog.carousel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ViewCarouselInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselEvent;", "", "<init>", "()V", "CheckAcknowledgement", "PrimaryButtonClicked", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselEvent$CheckAcknowledgement;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselEvent$PrimaryButtonClicked;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewCarouselEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ViewCarouselInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselEvent$CheckAcknowledgement;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckAcknowledgement extends ViewCarouselEvent {
        public static final int $stable = 0;
        public static final CheckAcknowledgement INSTANCE = new CheckAcknowledgement();

        private CheckAcknowledgement() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ViewCarouselInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselEvent;", ViewProps.POSITION, "", "<init>", "(I)V", "getPosition", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked extends ViewCarouselEvent {
        public static final int $stable = 0;
        private final int position;

        public PrimaryButtonClicked(int i2) {
            super(null);
            this.position = i2;
        }

        public static /* synthetic */ PrimaryButtonClicked copy$default(PrimaryButtonClicked primaryButtonClicked, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = primaryButtonClicked.position;
            }
            return primaryButtonClicked.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public final PrimaryButtonClicked copy(int position) {
            return new PrimaryButtonClicked(position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButtonClicked) && this.position == ((PrimaryButtonClicked) other).position;
        }

        public final int getPosition() {
            return this.position;
        }

        public int hashCode() {
            return Integer.hashCode(this.position);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.position, "PrimaryButtonClicked(position=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ViewCarouselEvent() {
    }

    public /* synthetic */ ViewCarouselEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
