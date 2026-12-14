package com.amazon.rabbit.android.onroad.presentation.wayfinding.substoppin;

import com.amazon.rabbit.android.onroad.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SubstopPinFactory.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/substoppin/SubstopPinState;", "", "drawableRes", "", "revampDrawableRes", "<init>", "(Ljava/lang/String;III)V", "getDrawableRes", "()I", "getRevampDrawableRes", "COMPLETED", "CURRENT_PENDING", "DESELECTED", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SubstopPinState {
    COMPLETED(R.drawable.location_pin_current_completed, R.drawable.substop_pin_current),
    CURRENT_PENDING(R.drawable.location_pin_current, R.drawable.substop_pin_current),
    DESELECTED(R.drawable.location_pin_deselected, R.drawable.substop_pin_upcoming);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int drawableRes;
    private final int revampDrawableRes;

    SubstopPinState(int i2, int i3) {
        this.drawableRes = i2;
        this.revampDrawableRes = i3;
    }

    public static EnumEntries<SubstopPinState> getEntries() {
        return $ENTRIES;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final int getRevampDrawableRes() {
        return this.revampDrawableRes;
    }
}
