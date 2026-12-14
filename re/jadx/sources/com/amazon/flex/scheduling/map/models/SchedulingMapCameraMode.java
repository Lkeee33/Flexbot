package com.amazon.flex.scheduling.map.models;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingMapCameraMode.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;", "", "FitToContent", "FollowUser", "Free", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode$FitToContent;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode$FollowUser;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode$Free;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMapCameraMode {

    /* JADX INFO: compiled from: SchedulingMapCameraMode.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode$FitToContent;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FitToContent implements SchedulingMapCameraMode {
        public static final int $stable = 0;
        public static final FitToContent INSTANCE = new FitToContent();

        private FitToContent() {
        }
    }

    /* JADX INFO: compiled from: SchedulingMapCameraMode.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode$FollowUser;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;", "fitRequest", "", "<init>", "(I)V", "getFitRequest", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FollowUser implements SchedulingMapCameraMode {
        public static final int $stable = 0;
        private final int fitRequest;

        public FollowUser(int i2) {
            this.fitRequest = i2;
        }

        public static /* synthetic */ FollowUser copy$default(FollowUser followUser, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = followUser.fitRequest;
            }
            return followUser.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFitRequest() {
            return this.fitRequest;
        }

        public final FollowUser copy(int fitRequest) {
            return new FollowUser(fitRequest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FollowUser) && this.fitRequest == ((FollowUser) other).fitRequest;
        }

        public final int getFitRequest() {
            return this.fitRequest;
        }

        public int hashCode() {
            return Integer.hashCode(this.fitRequest);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.fitRequest, "FollowUser(fitRequest=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SchedulingMapCameraMode.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode$Free;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Free implements SchedulingMapCameraMode {
        public static final int $stable = 0;
        public static final Free INSTANCE = new Free();

        private Free() {
        }
    }
}
