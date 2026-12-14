package com.amazon.flex.scheduling.vegas.presentation.views;

import com.amazon.flex.scheduling.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VegasViewsResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/views/VegasLabelImage;", "", "<init>", "(Ljava/lang/String;I)V", "win", "nowin", "requestToken_20", "ic_flash", "getVegasImageResources", "Lcom/amazon/flex/scheduling/vegas/presentation/views/VegasImageResource;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VegasLabelImage {
    win,
    nowin,
    requestToken_20,
    ic_flash;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: VegasViewsResourceManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VegasLabelImage.values().length];
            try {
                iArr[VegasLabelImage.win.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VegasLabelImage.nowin.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VegasLabelImage.requestToken_20.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VegasLabelImage.ic_flash.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<VegasLabelImage> getEntries() {
        return $ENTRIES;
    }

    public final VegasImageResource getVegasImageResources() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return new VegasImageResource(R.drawable.meridian_check_knockout, Integer.valueOf(VegasColorResource.green_palette_500.getColorResId()));
        }
        if (i2 == 2) {
            return new VegasImageResource(R.drawable.meridian_close_knockout, Integer.valueOf(VegasColorResource.red_palette_400.getColorResId()));
        }
        if (i2 == 3) {
            return new VegasImageResource(R.drawable.requested_offer_icon, null, 2, null);
        }
        if (i2 == 4) {
            return new VegasImageResource(R.drawable.ic_flash, null, 2, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
