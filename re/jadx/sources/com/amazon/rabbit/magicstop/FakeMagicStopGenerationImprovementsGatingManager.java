package com.amazon.rabbit.magicstop;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FakeMagicStopGenerationImprovementsGatingManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/magicstop/FakeMagicStopGenerationImprovementsGatingManager;", "Lcom/amazon/rabbit/magicstop/MagicStopGenerationImprovementsGatingManager;", "blockMagicStopCreationWithEmptyStops", "", "unblocksPeriodicSyncMagicStops", "alwaysClosesCompletedMagicStop", "clearsRetainedMagicStops", "<init>", "(ZZZZ)V", "setAlwaysClosesCompletedMagicStop", "", "enabled", "setClearsRetainedMagicStops", "setBlockMagicStopCreationWithEmptyStops", "setUnblocksPeriodicSyncMagicStops", "shouldBlockMagicStopCreationWithEmptyStops", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FakeMagicStopGenerationImprovementsGatingManager implements MagicStopGenerationImprovementsGatingManager {
    private boolean alwaysClosesCompletedMagicStop;
    private boolean blockMagicStopCreationWithEmptyStops;
    private boolean clearsRetainedMagicStops;
    private boolean unblocksPeriodicSyncMagicStops;

    public FakeMagicStopGenerationImprovementsGatingManager() {
        this(false, false, false, false, 15, null);
    }

    public FakeMagicStopGenerationImprovementsGatingManager(boolean z2, boolean z3, boolean z4, boolean z5) {
        this.blockMagicStopCreationWithEmptyStops = z2;
        this.unblocksPeriodicSyncMagicStops = z3;
        this.alwaysClosesCompletedMagicStop = z4;
        this.clearsRetainedMagicStops = z5;
    }

    public /* synthetic */ FakeMagicStopGenerationImprovementsGatingManager(boolean z2, boolean z3, boolean z4, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z3, (i2 & 4) != 0 ? false : z4, (i2 & 8) != 0 ? false : z5);
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: alwaysClosesCompletedMagicStop, reason: from getter */
    public boolean getAlwaysClosesCompletedMagicStop() {
        return this.alwaysClosesCompletedMagicStop;
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: clearsRetainedMagicStops, reason: from getter */
    public boolean getClearsRetainedMagicStops() {
        return this.clearsRetainedMagicStops;
    }

    public final void setAlwaysClosesCompletedMagicStop(boolean enabled) {
        this.alwaysClosesCompletedMagicStop = enabled;
    }

    public final void setBlockMagicStopCreationWithEmptyStops(boolean enabled) {
        this.blockMagicStopCreationWithEmptyStops = enabled;
    }

    public final void setClearsRetainedMagicStops(boolean enabled) {
        this.clearsRetainedMagicStops = enabled;
    }

    public final void setUnblocksPeriodicSyncMagicStops(boolean enabled) {
        this.unblocksPeriodicSyncMagicStops = enabled;
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: shouldBlockMagicStopCreationWithEmptyStops, reason: from getter */
    public boolean getBlockMagicStopCreationWithEmptyStops() {
        return this.blockMagicStopCreationWithEmptyStops;
    }

    @Override // com.amazon.rabbit.magicstop.MagicStopGenerationImprovementsGatingManager
    /* JADX INFO: renamed from: unblocksPeriodicSyncMagicStops, reason: from getter */
    public boolean getUnblocksPeriodicSyncMagicStops() {
        return this.unblocksPeriodicSyncMagicStops;
    }
}
