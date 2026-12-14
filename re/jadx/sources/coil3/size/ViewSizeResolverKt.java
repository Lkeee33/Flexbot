package coil3.size;

import android.view.View;

/* JADX INFO: compiled from: ViewSizeResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ViewSizeResolverKt {
    public static final <T extends View> ViewSizeResolver<T> ViewSizeResolver(T t2) {
        return ViewSizeResolver$default(t2, false, 2, null);
    }

    public static final <T extends View> ViewSizeResolver<T> ViewSizeResolver(T t2, boolean z2) {
        return new RealViewSizeResolver(t2, z2);
    }

    public static /* synthetic */ ViewSizeResolver ViewSizeResolver$default(View view, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        return ViewSizeResolver(view, z2);
    }
}
