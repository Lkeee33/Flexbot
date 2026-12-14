package com.scandit.datacapture.core.internal.sdk.capture;

import android.content.res.AssetManager;
import com.scandit.datacapture.core.internal.module.utils.k;
import java.io.InputStream;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class AssetResourceLoader extends NativeResourceLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f6980a;

    public AssetResourceLoader(AssetManager assets) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.f6980a = assets;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.capture.NativeResourceLoader
    public final byte[] load(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        try {
            InputStream inputStreamOpen = this.f6980a.open(identifier);
            try {
                Intrinsics.checkNotNull(inputStreamOpen);
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                CloseableKt.closeFinally(inputStreamOpen, null);
                return bytes;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            k.a("Failed to load assets `" + identifier + "`.");
            return new byte[0];
        }
    }
}
