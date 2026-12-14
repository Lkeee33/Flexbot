package com.squareup.workflow1.ui.backstack;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: BackStackScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BackStackScreen<StackedT> {
    public final List<StackedT> backStack;
    public final List<StackedT> frames;
    public final StackedT top;

    public BackStackScreen(StackedT bottom, List<? extends StackedT> rest) {
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        Intrinsics.checkNotNullParameter(rest, "rest");
        List<StackedT> listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(bottom), (Iterable) rest);
        this.frames = listPlus;
        this.top = (StackedT) CollectionsKt___CollectionsKt.last((List) listPlus);
        this.backStack = listPlus.subList(0, listPlus.size() - 1);
    }

    public final boolean equals(Object obj) {
        BackStackScreen backStackScreen = obj instanceof BackStackScreen ? (BackStackScreen) obj : null;
        return Intrinsics.areEqual(backStackScreen != null ? backStackScreen.frames : null, this.frames);
    }

    public final int hashCode() {
        return this.frames.hashCode();
    }

    public final String toString() {
        return GMSSPrivateKey$$ExternalSyntheticOutline0.m(new StringBuilder("BackStackScreen("), (List) this.frames, ')');
    }
}
