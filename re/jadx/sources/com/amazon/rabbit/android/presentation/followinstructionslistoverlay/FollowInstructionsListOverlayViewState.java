package com.amazon.rabbit.android.presentation.followinstructionslistoverlay;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowInstructionsListOverlayInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayViewState;", "", "<init>", "()V", "instructionsListOverlayResources", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayContract;", "getInstructionsListOverlayResources", "()Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayContract;", "Idle", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayViewState$Idle;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FollowInstructionsListOverlayViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: FollowInstructionsListOverlayInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayViewState$Idle;", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayViewState;", "instructionsListOverlayResources", "Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayContract;)V", "getInstructionsListOverlayResources", "()Lcom/amazon/rabbit/android/presentation/followinstructionslistoverlay/FollowInstructionsListOverlayContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends FollowInstructionsListOverlayViewState {
        public static final int $stable = 8;
        private final FollowInstructionsListOverlayContract instructionsListOverlayResources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Idle(FollowInstructionsListOverlayContract instructionsListOverlayResources) {
            super(null);
            Intrinsics.checkNotNullParameter(instructionsListOverlayResources, "instructionsListOverlayResources");
            this.instructionsListOverlayResources = instructionsListOverlayResources;
        }

        public static /* synthetic */ Idle copy$default(Idle idle, FollowInstructionsListOverlayContract followInstructionsListOverlayContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                followInstructionsListOverlayContract = idle.instructionsListOverlayResources;
            }
            return idle.copy(followInstructionsListOverlayContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FollowInstructionsListOverlayContract getInstructionsListOverlayResources() {
            return this.instructionsListOverlayResources;
        }

        public final Idle copy(FollowInstructionsListOverlayContract instructionsListOverlayResources) {
            Intrinsics.checkNotNullParameter(instructionsListOverlayResources, "instructionsListOverlayResources");
            return new Idle(instructionsListOverlayResources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Idle) && Intrinsics.areEqual(this.instructionsListOverlayResources, ((Idle) other).instructionsListOverlayResources);
        }

        @Override // com.amazon.rabbit.android.presentation.followinstructionslistoverlay.FollowInstructionsListOverlayViewState
        public FollowInstructionsListOverlayContract getInstructionsListOverlayResources() {
            return this.instructionsListOverlayResources;
        }

        public int hashCode() {
            return this.instructionsListOverlayResources.hashCode();
        }

        public String toString() {
            return "Idle(instructionsListOverlayResources=" + this.instructionsListOverlayResources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private FollowInstructionsListOverlayViewState() {
    }

    public /* synthetic */ FollowInstructionsListOverlayViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract FollowInstructionsListOverlayContract getInstructionsListOverlayResources();
}
