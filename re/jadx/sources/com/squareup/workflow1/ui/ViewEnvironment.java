package com.squareup.workflow1.ui;

import a.F$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewEnvironment.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/squareup/workflow1/ui/ViewEnvironment;", "", "wf1-core-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewEnvironment {
    public final Map<ViewEnvironmentKey<?>, Object> map;

    public ViewEnvironment() {
        this(0);
    }

    public /* synthetic */ ViewEnvironment(int i2) {
        this((Map<ViewEnvironmentKey<?>, ? extends Object>) MapsKt__MapsKt.emptyMap());
    }

    public ViewEnvironment(Map<ViewEnvironmentKey<?>, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.map = map;
    }

    public final boolean equals(Object obj) {
        ViewEnvironment viewEnvironment = obj instanceof ViewEnvironment ? (ViewEnvironment) obj : null;
        if (viewEnvironment == null) {
            return false;
        }
        return Intrinsics.areEqual(viewEnvironment.map, this.map);
    }

    public final Object get(ViewRegistry.Companion key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.map.get(key);
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            return obj;
        }
        key.getClass();
        return ViewRegistryKt.ViewRegistry();
    }

    public final int hashCode() {
        return this.map.hashCode();
    }

    public final String toString() {
        return F$$ExternalSyntheticOutline0.m(new StringBuilder("ViewEnvironment("), (Map) this.map, ')');
    }
}
