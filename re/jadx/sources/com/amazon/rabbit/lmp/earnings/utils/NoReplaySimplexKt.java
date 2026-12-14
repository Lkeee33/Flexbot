package com.amazon.rabbit.lmp.earnings.utils;

import com.amazon.simplex.Simplex;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoReplaySimplex.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a@\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00010\u0007\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0005\"\u0004\b\u0002\u0010\u0001*\u0014\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00010\t**\b\u0000\u0010\u0000\u001a\u0004\b\u0000\u0010\u0001\"\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002**\b\u0000\u0010\u0004\u001a\u0004\b\u0000\u0010\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\n"}, d2 = {"CommandObserver", "C", "Lkotlin/Function1;", "", "Render", "VS", "toNoReplaySimplex", "Lcom/amazon/rabbit/lmp/earnings/utils/NoReplaySimplex;", "E", "Lcom/amazon/simplex/Simplex;", "LMPEarningsViewAndroidLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NoReplaySimplexKt {
    public static final <E, VS, C> NoReplaySimplex<E, VS, C> toNoReplaySimplex(Simplex<? super E, ? extends VS, ? extends C> simplex) {
        Intrinsics.checkNotNullParameter(simplex, "<this>");
        return new NoReplaySimplex<>(simplex);
    }
}
