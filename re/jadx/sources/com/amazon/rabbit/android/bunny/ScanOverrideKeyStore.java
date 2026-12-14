package com.amazon.rabbit.android.bunny;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanOverrideKeyStore.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0010\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/bunny/ScanOverrideKeyStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "storeOverridePublicKey", "", "publicKey", "", "getOverridePublicKey", "clear", "Companion", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScanOverrideKeyStore {
    private static final String PUBLIC_KEY_PREFERENCE = "PublicKeyPrefs";
    private static final String SCANNED_PUBLIC_KEY = "ScannedPublicKey";
    private final Context context;
    private final SharedPreferences sharedPreferences;

    public ScanOverrideKeyStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sharedPreferences = context.getSharedPreferences(PUBLIC_KEY_PREFERENCE, 0);
    }

    public final void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getOverridePublicKey() {
        return this.sharedPreferences.getString(SCANNED_PUBLIC_KEY, null);
    }

    public final void storeOverridePublicKey(String publicKey) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.sharedPreferences, SCANNED_PUBLIC_KEY, publicKey);
    }
}
