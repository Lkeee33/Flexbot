package com.amazon.weblab.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WeblabData.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/weblab/util/AmazonWeblabDomain;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "PROD", "PILOT", "TEST", "Companion", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum AmazonWeblabDomain {
    PROD(0),
    PILOT(1),
    TEST(2);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    AmazonWeblabDomain(int i2) {
        this.value = i2;
    }

    public static EnumEntries<AmazonWeblabDomain> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
