package com.amazon.lastmile.mobile.http.config;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MutableTypedMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a?\u0010\u0000\u001a\u00020\u000122\u0010\u0002\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\"\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"MutableTypedMap", "Lcom/amazon/lastmile/mobile/http/config/MutableTypedMap;", "entries", "", "Lkotlin/Pair;", "Lcom/amazon/lastmile/mobile/http/config/TypedKey;", "", "([Lkotlin/Pair;)Lcom/amazon/lastmile/mobile/http/config/MutableTypedMap;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MutableTypedMapKt {
    public static final MutableTypedMap MutableTypedMap(Pair<? extends TypedKey<?>, ? extends Object>... entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new MutableTypedMapInternal(MapsKt__MapsKt.mutableMapOf((Pair[]) Arrays.copyOf(entries, entries.length)));
    }
}
