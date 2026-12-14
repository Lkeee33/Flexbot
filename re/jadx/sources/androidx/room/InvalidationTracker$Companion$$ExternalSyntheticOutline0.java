package androidx.room;

import com.amazon.rabbit.android.log.RLog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class InvalidationTracker$Companion$$ExternalSyntheticOutline0 {
    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, str2);
        Intrinsics.checkNotNullParameter(str3, str4);
        return new StringBuilder(str5);
    }

    public static void m(String str, String str2, Throwable th, boolean z2) {
        RLog.i(str2, str + z2, th);
    }
}
