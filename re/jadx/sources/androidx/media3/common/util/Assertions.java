package androidx.media3.common.util;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class Assertions {
    private Assertions() {
    }

    @Deprecated
    public static void checkArgument(boolean z2) {
        Preconditions.checkArgument(z2);
    }

    @Deprecated
    public static void checkArgument(boolean z2, Object obj) {
        Preconditions.checkArgument(z2, obj);
    }

    @Deprecated
    public static int checkIndex(int i2, int i3, int i4) {
        if (i2 < i3 || i2 >= i4) {
            throw new IndexOutOfBoundsException();
        }
        return i2;
    }

    @Deprecated
    public static void checkMainThread() {
        Preconditions.checkState(Looper.myLooper() == Looper.getMainLooper(), "Not in application's main thread");
    }

    @Deprecated
    public static String checkNotEmpty(@Nullable String str) {
        Preconditions.checkArgument(!TextUtils.isEmpty(str));
        return str;
    }

    @Deprecated
    public static String checkNotEmpty(@Nullable String str, Object obj) {
        Preconditions.checkArgument(!TextUtils.isEmpty(str), obj);
        return str;
    }

    @Deprecated
    public static <T> T checkNotNull(@Nullable T t2) {
        return (T) Preconditions.checkNotNull(t2);
    }

    @Deprecated
    public static <T> T checkNotNull(@Nullable T t2, Object obj) {
        return (T) Preconditions.checkNotNull(t2, obj);
    }

    @Deprecated
    public static void checkState(boolean z2) {
        Preconditions.checkState(z2);
    }

    @Deprecated
    public static void checkState(boolean z2, Object obj) {
        Preconditions.checkState(z2, obj);
    }

    @Deprecated
    public static <T> T checkStateNotNull(@Nullable T t2) {
        return (T) Preconditions.checkNotNull(t2);
    }

    @Deprecated
    public static <T> T checkStateNotNull(@Nullable T t2, Object obj) {
        return (T) Preconditions.checkNotNull(t2, obj);
    }
}
