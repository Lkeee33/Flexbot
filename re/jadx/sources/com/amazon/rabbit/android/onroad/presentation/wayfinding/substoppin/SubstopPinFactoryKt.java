package com.amazon.rabbit.android.onroad.presentation.wayfinding.substoppin;

import com.amazon.rabbit.lasthundredyards.models.Geocode;
import com.amazon.rabbit.lasthundredyards.models.SubstopState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: SubstopPinFactory.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a*\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\n"}, d2 = {"generateSubstopPin", "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/substoppin/SubstopPin;", "substopId", "", "state", "Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;", "geocode", "Lcom/amazon/rabbit/lasthundredyards/models/Geocode;", "index", "", "RabbitAndroidOnRoad_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SubstopPinFactoryKt {

    /* JADX INFO: compiled from: SubstopPinFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubstopState.values().length];
            try {
                iArr[SubstopState.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubstopState.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubstopState.REATTEMPTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubstopState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubstopPin generateSubstopPin(String str, SubstopState substopState, Geocode geocode, int i2) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[substopState.ordinal()];
        if (i3 == 1) {
            return new SubstopPin(str, geocode.getLatitude(), geocode.getLongitude(), i2, SubstopPinState.COMPLETED);
        }
        if (i3 == 2 || i3 == 3) {
            return new SubstopPin(str, geocode.getLatitude(), geocode.getLongitude(), i2, null, 16, null);
        }
        if (i3 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
