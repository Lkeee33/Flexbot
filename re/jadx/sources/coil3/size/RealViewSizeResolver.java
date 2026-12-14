package coil3.size;

import android.view.View;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealViewSizeResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RealViewSizeResolver<T extends View> implements ViewSizeResolver<T> {
    public final boolean subtractPadding;
    public final T view;

    public RealViewSizeResolver(T t2, boolean z2) {
        this.view = t2;
        this.subtractPadding = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealViewSizeResolver)) {
            return false;
        }
        RealViewSizeResolver realViewSizeResolver = (RealViewSizeResolver) obj;
        return Intrinsics.areEqual(this.view, realViewSizeResolver.view) && this.subtractPadding == realViewSizeResolver.subtractPadding;
    }

    @Override // coil3.size.ViewSizeResolver
    public final boolean getSubtractPadding() {
        return this.subtractPadding;
    }

    @Override // coil3.size.ViewSizeResolver
    public final T getView() {
        return this.view;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.subtractPadding) + (this.view.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RealViewSizeResolver(view=");
        sb.append(this.view);
        sb.append(", subtractPadding=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.subtractPadding);
    }
}
