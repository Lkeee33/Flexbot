package com.amazon.flex.scheduling.navigation;

import android.view.View;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingShellComposer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/navigation/BuiltSurface;", "", "view", "Landroid/view/View;", "provider", "Lcom/amazon/flex/scheduling/navigation/SchedulingSurfaceProvider;", "<init>", "(Landroid/view/View;Lcom/amazon/flex/scheduling/navigation/SchedulingSurfaceProvider;)V", "getView", "()Landroid/view/View;", "getProvider", "()Lcom/amazon/flex/scheduling/navigation/SchedulingSurfaceProvider;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class BuiltSurface {
    private final SchedulingSurfaceProvider provider;
    private final View view;

    public BuiltSurface(View view, SchedulingSurfaceProvider provider) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.view = view;
        this.provider = provider;
    }

    public static /* synthetic */ BuiltSurface copy$default(BuiltSurface builtSurface, View view, SchedulingSurfaceProvider schedulingSurfaceProvider, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            view = builtSurface.view;
        }
        if ((i2 & 2) != 0) {
            schedulingSurfaceProvider = builtSurface.provider;
        }
        return builtSurface.copy(view, schedulingSurfaceProvider);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SchedulingSurfaceProvider getProvider() {
        return this.provider;
    }

    public final BuiltSurface copy(View view, SchedulingSurfaceProvider provider) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BuiltSurface(view, provider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuiltSurface)) {
            return false;
        }
        BuiltSurface builtSurface = (BuiltSurface) other;
        return Intrinsics.areEqual(this.view, builtSurface.view) && Intrinsics.areEqual(this.provider, builtSurface.provider);
    }

    public final SchedulingSurfaceProvider getProvider() {
        return this.provider;
    }

    public final View getView() {
        return this.view;
    }

    public int hashCode() {
        return this.provider.hashCode() + (this.view.hashCode() * 31);
    }

    public String toString() {
        return "BuiltSurface(view=" + this.view + ", provider=" + this.provider + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
