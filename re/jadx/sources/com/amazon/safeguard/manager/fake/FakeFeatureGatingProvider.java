package com.amazon.safeguard.manager.fake;

import com.amazon.safeguard.manager.api.FeatureGatingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FakeFeatureGatingProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001Bó\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016J\b\u0010)\u001a\u00020\u0003H\u0016J\b\u0010*\u001a\u00020\u0003H\u0016J\b\u0010+\u001a\u00020,H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u001b\u0010\u001aR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001cR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u001c\"\u0004\b\u001f\u0010\u001eR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001c\"\u0004\b \u0010\u001eR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001c\"\u0004\b!\u0010\u001eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u001c\"\u0004\b\"\u0010\u001eR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u001c\"\u0004\b#\u0010\u001eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010$R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010$R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010$R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010$R\u001e\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018¨\u0006-"}, d2 = {"Lcom/amazon/safeguard/manager/fake/FakeFeatureGatingProvider;", "Lcom/amazon/safeguard/manager/api/FeatureGatingProvider;", "atStopEnabled", "", "ppsEnabled", "slidingDoorEnabled", "atStopTedEnabled", "isKMPSECSEnabledStub", "isFtuxEnabledStub", "isSpeedLimitUIEnabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isBackguardEnabled", "isEVASpeedingEnabled", "isEVAEnabled", "isRampGuardrailEnabled", "isSpeedLimitOverrideEnabled", "isSpeedingUIEnabled", "isHardTurnEnabled", "Lkotlinx/coroutines/flow/StateFlow;", "isUTurnEnabled", "isRollingStopEnabled", "isRoadsideParkingEnabled", "<init>", "(ZZZZZZLkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;)V", "()Z", "setKMPSECSEnabledStub", "(Z)V", "setFtuxEnabledStub", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "setBackguardEnabled", "(Lkotlinx/coroutines/flow/MutableStateFlow;)V", "setEVASpeedingEnabled", "setEVAEnabled", "setRampGuardrailEnabled", "setSpeedLimitOverrideEnabled", "setSpeedingUIEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "refreshFeatureFlagsCalled", "getRefreshFeatureFlagsCalled", "atStopTedpEnabled", "isKMPSECSEnabled", "isFtuxEnabled", "refreshFeatureFlags", "", "safeguard-manager-testing.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FakeFeatureGatingProvider implements FeatureGatingProvider {
    private final boolean atStopEnabled;
    private final boolean atStopTedEnabled;
    private MutableStateFlow<Boolean> isBackguardEnabled;
    private MutableStateFlow<Boolean> isEVAEnabled;
    private MutableStateFlow<Boolean> isEVASpeedingEnabled;
    private boolean isFtuxEnabledStub;
    private final StateFlow<Boolean> isHardTurnEnabled;
    private boolean isKMPSECSEnabledStub;
    private MutableStateFlow<Boolean> isRampGuardrailEnabled;
    private final StateFlow<Boolean> isRoadsideParkingEnabled;
    private final StateFlow<Boolean> isRollingStopEnabled;
    private MutableStateFlow<Boolean> isSpeedLimitOverrideEnabled;
    private final MutableStateFlow<Boolean> isSpeedLimitUIEnabled;
    private MutableStateFlow<Boolean> isSpeedingUIEnabled;
    private final StateFlow<Boolean> isUTurnEnabled;
    private final boolean ppsEnabled;
    private boolean refreshFeatureFlagsCalled;
    private final boolean slidingDoorEnabled;

    public FakeFeatureGatingProvider() {
        this(false, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public FakeFeatureGatingProvider(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, MutableStateFlow<Boolean> isSpeedLimitUIEnabled, MutableStateFlow<Boolean> isBackguardEnabled, MutableStateFlow<Boolean> isEVASpeedingEnabled, MutableStateFlow<Boolean> isEVAEnabled, MutableStateFlow<Boolean> isRampGuardrailEnabled, MutableStateFlow<Boolean> isSpeedLimitOverrideEnabled, MutableStateFlow<Boolean> isSpeedingUIEnabled, StateFlow<Boolean> isHardTurnEnabled, StateFlow<Boolean> isUTurnEnabled, StateFlow<Boolean> isRollingStopEnabled, StateFlow<Boolean> isRoadsideParkingEnabled) {
        Intrinsics.checkNotNullParameter(isSpeedLimitUIEnabled, "isSpeedLimitUIEnabled");
        Intrinsics.checkNotNullParameter(isBackguardEnabled, "isBackguardEnabled");
        Intrinsics.checkNotNullParameter(isEVASpeedingEnabled, "isEVASpeedingEnabled");
        Intrinsics.checkNotNullParameter(isEVAEnabled, "isEVAEnabled");
        Intrinsics.checkNotNullParameter(isRampGuardrailEnabled, "isRampGuardrailEnabled");
        Intrinsics.checkNotNullParameter(isSpeedLimitOverrideEnabled, "isSpeedLimitOverrideEnabled");
        Intrinsics.checkNotNullParameter(isSpeedingUIEnabled, "isSpeedingUIEnabled");
        Intrinsics.checkNotNullParameter(isHardTurnEnabled, "isHardTurnEnabled");
        Intrinsics.checkNotNullParameter(isUTurnEnabled, "isUTurnEnabled");
        Intrinsics.checkNotNullParameter(isRollingStopEnabled, "isRollingStopEnabled");
        Intrinsics.checkNotNullParameter(isRoadsideParkingEnabled, "isRoadsideParkingEnabled");
        this.atStopEnabled = z2;
        this.ppsEnabled = z3;
        this.slidingDoorEnabled = z4;
        this.atStopTedEnabled = z5;
        this.isKMPSECSEnabledStub = z6;
        this.isFtuxEnabledStub = z7;
        this.isSpeedLimitUIEnabled = isSpeedLimitUIEnabled;
        this.isBackguardEnabled = isBackguardEnabled;
        this.isEVASpeedingEnabled = isEVASpeedingEnabled;
        this.isEVAEnabled = isEVAEnabled;
        this.isRampGuardrailEnabled = isRampGuardrailEnabled;
        this.isSpeedLimitOverrideEnabled = isSpeedLimitOverrideEnabled;
        this.isSpeedingUIEnabled = isSpeedingUIEnabled;
        this.isHardTurnEnabled = isHardTurnEnabled;
        this.isUTurnEnabled = isUTurnEnabled;
        this.isRollingStopEnabled = isRollingStopEnabled;
        this.isRoadsideParkingEnabled = isRoadsideParkingEnabled;
    }

    public /* synthetic */ FakeFeatureGatingProvider(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3, MutableStateFlow mutableStateFlow4, MutableStateFlow mutableStateFlow5, MutableStateFlow mutableStateFlow6, MutableStateFlow mutableStateFlow7, StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, StateFlow stateFlow4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z3, (i2 & 4) != 0 ? false : z4, (i2 & 8) != 0 ? false : z5, (i2 & 16) != 0 ? false : z6, (i2 & 32) == 0 ? z7 : false, (i2 & 64) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : mutableStateFlow, (i2 & 128) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : mutableStateFlow2, (i2 & 256) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : mutableStateFlow3, (i2 & 512) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : mutableStateFlow4, (i2 & 1024) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : mutableStateFlow5, (i2 & 2048) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : mutableStateFlow6, (i2 & 4096) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : mutableStateFlow7, (i2 & 8192) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : stateFlow, (i2 & 16384) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : stateFlow2, (i2 & 32768) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : stateFlow3, (i2 & 65536) != 0 ? StateFlowKt.MutableStateFlow(Boolean.FALSE) : stateFlow4);
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    /* JADX INFO: renamed from: atStopEnabled, reason: from getter */
    public boolean getAtStopEnabled() {
        return this.atStopEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    /* JADX INFO: renamed from: atStopTedpEnabled, reason: from getter */
    public boolean getAtStopTedEnabled() {
        return this.atStopTedEnabled;
    }

    public final boolean getRefreshFeatureFlagsCalled() {
        return this.refreshFeatureFlagsCalled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public MutableStateFlow<Boolean> isBackguardEnabled() {
        return this.isBackguardEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public /* bridge */ StateFlow<Boolean> isEVAAtStopEnabled() {
        return super.isEVAAtStopEnabled();
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public MutableStateFlow<Boolean> isEVAEnabled() {
        return this.isEVAEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public MutableStateFlow<Boolean> isEVASpeedingEnabled() {
        return this.isEVASpeedingEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    /* JADX INFO: renamed from: isFtuxEnabled, reason: from getter */
    public boolean getIsFtuxEnabledStub() {
        return this.isFtuxEnabledStub;
    }

    public final boolean isFtuxEnabledStub() {
        return this.isFtuxEnabledStub;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public StateFlow<Boolean> isHardTurnEnabled() {
        return this.isHardTurnEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    /* JADX INFO: renamed from: isKMPSECSEnabled, reason: from getter */
    public boolean getIsKMPSECSEnabledStub() {
        return this.isKMPSECSEnabledStub;
    }

    public final boolean isKMPSECSEnabledStub() {
        return this.isKMPSECSEnabledStub;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public MutableStateFlow<Boolean> isRampGuardrailEnabled() {
        return this.isRampGuardrailEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public StateFlow<Boolean> isRoadsideParkingEnabled() {
        return this.isRoadsideParkingEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public StateFlow<Boolean> isRollingStopEnabled() {
        return this.isRollingStopEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public MutableStateFlow<Boolean> isSpeedLimitOverrideEnabled() {
        return this.isSpeedLimitOverrideEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public MutableStateFlow<Boolean> isSpeedLimitUIEnabled() {
        return this.isSpeedLimitUIEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public MutableStateFlow<Boolean> isSpeedingUIEnabled() {
        return this.isSpeedingUIEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public StateFlow<Boolean> isUTurnEnabled() {
        return this.isUTurnEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    /* JADX INFO: renamed from: ppsEnabled, reason: from getter */
    public boolean getPpsEnabled() {
        return this.ppsEnabled;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    public void refreshFeatureFlags() {
        this.refreshFeatureFlagsCalled = true;
    }

    public void setBackguardEnabled(MutableStateFlow<Boolean> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.isBackguardEnabled = mutableStateFlow;
    }

    public void setEVAEnabled(MutableStateFlow<Boolean> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.isEVAEnabled = mutableStateFlow;
    }

    public void setEVASpeedingEnabled(MutableStateFlow<Boolean> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.isEVASpeedingEnabled = mutableStateFlow;
    }

    public final void setFtuxEnabledStub(boolean z2) {
        this.isFtuxEnabledStub = z2;
    }

    public final void setKMPSECSEnabledStub(boolean z2) {
        this.isKMPSECSEnabledStub = z2;
    }

    public void setRampGuardrailEnabled(MutableStateFlow<Boolean> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.isRampGuardrailEnabled = mutableStateFlow;
    }

    public void setSpeedLimitOverrideEnabled(MutableStateFlow<Boolean> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.isSpeedLimitOverrideEnabled = mutableStateFlow;
    }

    public void setSpeedingUIEnabled(MutableStateFlow<Boolean> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.isSpeedingUIEnabled = mutableStateFlow;
    }

    @Override // com.amazon.safeguard.manager.api.FeatureGatingProvider
    /* JADX INFO: renamed from: slidingDoorEnabled, reason: from getter */
    public boolean getSlidingDoorEnabled() {
        return this.slidingDoorEnabled;
    }
}
