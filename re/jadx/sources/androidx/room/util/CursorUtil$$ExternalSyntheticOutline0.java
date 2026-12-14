package androidx.room.util;

import com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqSdkWrapperImpl;
import com.iloq.sdk.plus.api.logging.SdkLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class CursorUtil$$ExternalSyntheticOutline0 implements SdkLogger {
    public static String m(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, str2);
        return str3 + str4;
    }

    @Override // com.iloq.sdk.plus.api.logging.SdkLogger
    public boolean isLoggingEnabled() {
        return IloqSdkWrapperImpl.getSdk$lambda$0$0();
    }
}
