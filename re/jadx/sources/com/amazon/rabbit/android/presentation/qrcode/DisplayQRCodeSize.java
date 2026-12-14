package com.amazon.rabbit.android.presentation.qrcode;

import com.amazon.rabbit.android.shared.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisplayQRCodeContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\b\u0002\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/qrcode/DisplayQRCodeSize;", "", "dimenRes", "", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getDimenRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "SMALL", "MEDIUM", "LARGE", "NATIVE", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DisplayQRCodeSize {
    SMALL(Integer.valueOf(R.dimen.image_size_small)),
    MEDIUM(Integer.valueOf(R.dimen.image_size_medium)),
    LARGE(Integer.valueOf(R.dimen.image_size_large)),
    NATIVE(null, 1, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final Integer dimenRes;

    DisplayQRCodeSize(Integer num) {
        this.dimenRes = num;
    }

    /* synthetic */ DisplayQRCodeSize(Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num);
    }

    public static EnumEntries<DisplayQRCodeSize> getEntries() {
        return $ENTRIES;
    }

    public final Integer getDimenRes() {
        return this.dimenRes;
    }
}
