package com.amazon.flex.scheduling.vegas.presentation.views;

import com.amazon.flex.scheduling.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VegasViewsResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/views/VegasColorResource;", "", "colorResId", "", "<init>", "(Ljava/lang/String;II)V", "red_palette_400", "red_palette_500", "green_palette_500", "violet_palette_100", "violet_palette_600", "getColorResourceId", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VegasColorResource {
    red_palette_400(R.color.meridianRed400),
    red_palette_500(R.color.meridianRed500),
    green_palette_500(R.color.meridianGreen500),
    violet_palette_100(R.color.meridianViolet100),
    violet_palette_600(R.color.meridianViolet600);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int colorResId;

    VegasColorResource(int i2) {
        this.colorResId = i2;
    }

    public static EnumEntries<VegasColorResource> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getColorResourceId, reason: from getter */
    public final int getColorResId() {
        return this.colorResId;
    }
}
