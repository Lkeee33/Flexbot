package com.amazon.accesspointdxcore.modules.odin.recommender.impl;

import com.amazon.accesspointdxcore.modules.odin.exceptions.RecordNotFoundException;
import com.amazon.accesspointdxcore.modules.odin.model.Package;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.OverrideSlotType;
import com.amazon.accesspointdxcore.modules.odin.recommender.model.internal.ConsolidationStatus;
import com.amazon.accesspointdxcore.modules.odin.slotmanager.SlotManager;
import com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class OverrideSlotDimensionDecider {
    private final LoggerUtil log;
    private final SlotManager slotManager;

    /* JADX INFO: renamed from: com.amazon.accesspointdxcore.modules.odin.recommender.impl.OverrideSlotDimensionDecider$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$OverrideSlotType;
        static final /* synthetic */ int[] $SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$internal$ConsolidationStatus;

        static {
            int[] iArr = new int[OverrideSlotType.values().length];
            $SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$OverrideSlotType = iArr;
            try {
                iArr[OverrideSlotType.LargerSlot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$OverrideSlotType[OverrideSlotType.OtherMatchingSlot.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ConsolidationStatus.values().length];
            $SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$internal$ConsolidationStatus = iArr2;
            try {
                iArr2[ConsolidationStatus.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$internal$ConsolidationStatus[ConsolidationStatus.FutureConsolidation.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$internal$ConsolidationStatus[ConsolidationStatus.ExistingConsolidation.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Inject
    public OverrideSlotDimensionDecider(SlotManager slotManager, LoggerUtil loggerUtil) {
        if (slotManager == null) {
            throw new NullPointerException("slotManager is marked non-null but is null");
        }
        if (loggerUtil == null) {
            throw new NullPointerException("log is marked non-null but is null");
        }
        this.slotManager = slotManager;
        this.log = loggerUtil;
    }

    private Long getDimIdForExistingConsolidationCase(Package r2, OverrideSlotType overrideSlotType) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$OverrideSlotType[overrideSlotType.ordinal()];
        if (i2 != 1 && i2 != 2) {
            throw new UnsupportedOperationException("Override slot type " + overrideSlotType + " is not supported.");
        }
        return r2.getSlotPreference().getDimensionId();
    }

    private Long getDimIdForFutureConsolidationCase(Package r3, OverrideSlotType overrideSlotType) throws RecordNotFoundException {
        Long dimensionId = this.slotManager.getSlotById(r3.getSlotId()).getDimensionId();
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$OverrideSlotType[overrideSlotType.ordinal()];
        if (i2 == 1) {
            return Long.valueOf(dimensionId.longValue() + 1);
        }
        if (i2 == 2) {
            return r3.getSlotPreference().getDimensionId();
        }
        throw new UnsupportedOperationException("Override slot type " + overrideSlotType + " is not supported.");
    }

    private Long getDimIdForNonConsolidationCase(Package r3, OverrideSlotType overrideSlotType) throws RecordNotFoundException {
        Long dimensionId = this.slotManager.getSlotById(r3.getSlotId()).getDimensionId();
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$OverrideSlotType[overrideSlotType.ordinal()];
        if (i2 == 1) {
            return Long.valueOf(dimensionId.longValue() + 1);
        }
        if (i2 == 2) {
            return dimensionId;
        }
        throw new UnsupportedOperationException("Override slot type " + overrideSlotType + " is not supported.");
    }

    public Long decideMinRequiredSlotDimId(Package r3, ConsolidationStatus consolidationStatus, OverrideSlotType overrideSlotType) throws RecordNotFoundException {
        Long dimIdForNonConsolidationCase;
        if (r3 == null) {
            throw new NullPointerException("pkg is marked non-null but is null");
        }
        if (consolidationStatus == null) {
            throw new NullPointerException("consolidationStatus is marked non-null but is null");
        }
        if (overrideSlotType == null) {
            throw new NullPointerException("overrideSlotType is marked non-null but is null");
        }
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$accesspointdxcore$modules$odin$recommender$model$internal$ConsolidationStatus[consolidationStatus.ordinal()];
        if (i2 == 1) {
            dimIdForNonConsolidationCase = getDimIdForNonConsolidationCase(r3, overrideSlotType);
        } else if (i2 == 2) {
            dimIdForNonConsolidationCase = getDimIdForFutureConsolidationCase(r3, overrideSlotType);
        } else {
            if (i2 != 3) {
                throw new UnsupportedOperationException("Consolidation status " + consolidationStatus + " is not supported.");
            }
            dimIdForNonConsolidationCase = getDimIdForExistingConsolidationCase(r3, overrideSlotType);
        }
        this.log.info("Min required slot dimension ID for package " + r3.getScannableId() + " with consolidation status " + consolidationStatus + " is " + dimIdForNonConsolidationCase);
        return dimIdForNonConsolidationCase;
    }
}
