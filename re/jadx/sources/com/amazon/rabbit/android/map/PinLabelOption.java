package com.amazon.rabbit.android.map;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MapModels.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/map/PinLabelOption;", "", "xOffset", "", "yOffset", ViewProps.FONT_SIZE, "<init>", "(Ljava/lang/String;IFFF)V", "getXOffset", "()F", "getYOffset", "getFontSize", "FOCUS", "FOCUS_THREE_DIGIT", "IDLE", "IDLE_THREE_DIGIT", "FOCUS_REVAMP", "FOCUS_THREE_DIGIT_REVAMP", "IDLE_REVAMP", "IDLE_THREE_DIGIT_REVAMP", "FOCUS_MLS", "FOCUS_THREE_DIGIT_MLS", "IDLE_MLS", "IDLE_THREE_DIGIT_MLS", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PinLabelOption {
    FOCUS(0.0f, -1.7f, 20.0f),
    FOCUS_THREE_DIGIT(0.0f, -1.7f, 20.0f),
    IDLE(0.02f, -1.5f, 18.0f),
    IDLE_THREE_DIGIT(0.02f, -1.5f, 16.0f),
    FOCUS_REVAMP(0.0f, -1.0f, 20.0f),
    FOCUS_THREE_DIGIT_REVAMP(0.0f, -1.1f, 20.0f),
    IDLE_REVAMP(0.02f, -1.0f, 18.0f),
    IDLE_THREE_DIGIT_REVAMP(0.02f, -1.2f, 16.0f),
    FOCUS_MLS(0.55f, -1.2f, 18.0f),
    FOCUS_THREE_DIGIT_MLS(0.75f, -1.35f, 16.0f),
    IDLE_MLS(0.55f, -1.2f, 16.0f),
    IDLE_THREE_DIGIT_MLS(0.75f, -1.35f, 14.0f);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final float fontSize;
    private final float xOffset;
    private final float yOffset;

    PinLabelOption(float f2, float f3, float f4) {
        this.xOffset = f2;
        this.yOffset = f3;
        this.fontSize = f4;
    }

    public static EnumEntries<PinLabelOption> getEntries() {
        return $ENTRIES;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final float getXOffset() {
        return this.xOffset;
    }

    public final float getYOffset() {
        return this.yOffset;
    }
}
