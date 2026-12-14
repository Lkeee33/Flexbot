package com.amazon.flex.scheduling.offers.replacement.presentation;

import com.amazon.flex.scheduling.shared.models.behaviors.BlockPricingBehaviorType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplacementOfferViewModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"hidesPrice", "", "Lcom/amazon/flex/scheduling/shared/models/behaviors/BlockPricingBehaviorType;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReplacementOfferViewModelKt {

    /* JADX INFO: compiled from: ReplacementOfferViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BlockPricingBehaviorType.values().length];
            try {
                iArr[BlockPricingBehaviorType.Available.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlockPricingBehaviorType.Unknown.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlockPricingBehaviorType.NotAvailable.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlockPricingBehaviorType.NotRequired.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean hidesPrice(BlockPricingBehaviorType blockPricingBehaviorType) {
        Intrinsics.checkNotNullParameter(blockPricingBehaviorType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[blockPricingBehaviorType.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return false;
        }
        if (i2 == 3 || i2 == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
