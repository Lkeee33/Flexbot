package com.amazon.rabbit.lux.coroutine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LuxScopeType.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/lux/coroutine/LuxScopeType;", "", "parallelism", "", "title", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getParallelism", "()I", "getTitle", "()Ljava/lang/String;", "PUBLISHER", "SINGULAR", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LuxScopeType {
    PUBLISHER(4, "Lux Publisher"),
    SINGULAR(1, "Lux Singular");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int parallelism;
    private final String title;

    LuxScopeType(int i2, String str) {
        this.parallelism = i2;
        this.title = str;
    }

    public static EnumEntries<LuxScopeType> getEntries() {
        return $ENTRIES;
    }

    public final int getParallelism() {
        return this.parallelism;
    }

    public final String getTitle() {
        return this.title;
    }
}
