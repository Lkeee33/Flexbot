package com.amazon.rabbit.returns.business.returnsprovider;

import com.amazon.rabbit.android.shared.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ReturnablesIconType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesIconType;", "", "resource", "", "<init>", "(Ljava/lang/String;II)V", "getResource", "()I", "BOX", "ENVELOPE", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReturnablesIconType {
    BOX(R.drawable.rds_box),
    ENVELOPE(R.drawable.rds_envelope);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int resource;

    ReturnablesIconType(int i2) {
        this.resource = i2;
    }

    public static EnumEntries<ReturnablesIconType> getEntries() {
        return $ENTRIES;
    }

    public final int getResource() {
        return this.resource;
    }
}
