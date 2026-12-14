package androidx.media3.common;

import android.content.Context;
import android.content.Intent;
import android.os.ProfilingManager;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.work.ListenableWorker;
import com.amazonaws.regions.Region;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Format$$ExternalSyntheticOutline0 implements CallbackToFutureAdapter.Resolver {
    public static int m(float f2, int i2, int i3) {
        return (Float.floatToIntBits(f2) + i2) * i3;
    }

    public static Intent m(Context context, String str, Context context2, Class cls) {
        Intrinsics.checkNotNullParameter(context, str);
        return new Intent(context2, (Class<?>) cls);
    }

    public static Region m(String str, String str2, ArrayList arrayList) {
        Region region = new Region(str, str2);
        arrayList.add(region);
        return region;
    }

    public static /* bridge */ /* synthetic */ Class m() {
        return ProfilingManager.class;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return ListenableWorker.lambda$getForegroundInfoAsync$0(completer);
    }
}
