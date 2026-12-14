package com.amazon.safeguard.manager.api;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FeatureGatingProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/manager/api/FeatureGatingProvider;", "", "atStopEnabled", "", "ppsEnabled", "slidingDoorEnabled", "atStopTedpEnabled", "isKMPSECSEnabled", "isFtuxEnabled", "isSpeedLimitUIEnabled", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "isBackguardEnabled", "isEVASpeedingEnabled", "isEVAEnabled", "isRampGuardrailEnabled", "isSpeedLimitOverrideEnabled", "isEVAAtStopEnabled", "isSpeedingUIEnabled", "isHardTurnEnabled", "isRoadsideParkingEnabled", "isRollingStopEnabled", "isUTurnEnabled", "refreshFeatureFlags", "", "safeguard-manager-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureGatingProvider {

    /* JADX INFO: compiled from: FeatureGatingProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean atStopTedpEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.atStopTedpEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isBackguardEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isBackguardEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isEVAAtStopEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isEVAAtStopEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isEVAEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isEVAEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isEVASpeedingEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isEVASpeedingEnabled();
        }

        @Deprecated
        public static boolean isFtuxEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isFtuxEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isHardTurnEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isHardTurnEnabled();
        }

        @Deprecated
        public static boolean isKMPSECSEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isKMPSECSEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isRampGuardrailEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isRampGuardrailEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isRoadsideParkingEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isRoadsideParkingEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isRollingStopEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isRollingStopEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isSpeedLimitOverrideEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isSpeedLimitOverrideEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isSpeedLimitUIEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isSpeedLimitUIEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isSpeedingUIEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isSpeedingUIEnabled();
        }

        @Deprecated
        public static StateFlow<Boolean> isUTurnEnabled(FeatureGatingProvider featureGatingProvider) {
            return FeatureGatingProvider.super.isUTurnEnabled();
        }

        @Deprecated
        public static void refreshFeatureFlags(FeatureGatingProvider featureGatingProvider) {
            FeatureGatingProvider.super.refreshFeatureFlags();
        }
    }

    boolean atStopEnabled();

    default boolean atStopTedpEnabled() {
        return false;
    }

    default StateFlow<Boolean> isBackguardEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.TRUE);
    }

    default StateFlow<Boolean> isEVAAtStopEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.TRUE);
    }

    default StateFlow<Boolean> isEVAEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    default StateFlow<Boolean> isEVASpeedingEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.TRUE);
    }

    default boolean isFtuxEnabled() {
        return false;
    }

    default StateFlow<Boolean> isHardTurnEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    default boolean isKMPSECSEnabled() {
        return false;
    }

    default StateFlow<Boolean> isRampGuardrailEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    default StateFlow<Boolean> isRoadsideParkingEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    default StateFlow<Boolean> isRollingStopEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    default StateFlow<Boolean> isSpeedLimitOverrideEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    default StateFlow<Boolean> isSpeedLimitUIEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    default StateFlow<Boolean> isSpeedingUIEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.TRUE);
    }

    default StateFlow<Boolean> isUTurnEnabled() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    boolean ppsEnabled();

    default void refreshFeatureFlags() {
    }

    boolean slidingDoorEnabled();
}
