package com.amazon.flex.scheduling.vegas.presentation.views;

import com.amazon.meridian.text.MeridianText;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VegasViewsResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0014j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/views/MeridianTypographyStyle;", "", "<init>", "(Ljava/lang/String;I)V", "B100", "B200", "B300", "B400", "B500", "D50", "D100", "D200", "D300", "H100", "H200", "H300", "H400", "H500", "H600", "getValue", "Lcom/amazon/meridian/text/MeridianText$Type;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MeridianTypographyStyle {
    B100,
    B200,
    B300,
    B400,
    B500,
    D50,
    D100,
    D200,
    D300,
    H100,
    H200,
    H300,
    H400,
    H500,
    H600;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<MeridianTypographyStyle> getEntries() {
        return $ENTRIES;
    }

    public final MeridianText.Type getValue() {
        return MeridianText.Type.valueOf(name());
    }
}
