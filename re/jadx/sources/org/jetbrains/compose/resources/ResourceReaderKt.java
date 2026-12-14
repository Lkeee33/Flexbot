package org.jetbrains.compose.resources;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.amazon.lastmile.speedlimit.SpeedLimit$$ExternalSyntheticLambda0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceReader.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ResourceReaderKt {
    private static final ResourceReader DefaultResourceReader = ResourceReader_androidKt.getPlatformResourceReader();
    private static final ProvidableCompositionLocal<ResourceReader> LocalResourceReader = CompositionLocalKt.staticCompositionLocalOf(new SpeedLimit$$ExternalSyntheticLambda0(6));

    public static final ResourceReader getDefaultResourceReader() {
        return DefaultResourceReader;
    }

    public static /* synthetic */ void getDefaultResourceReader$annotations() {
    }

    public static final ProvidableCompositionLocal<ResourceReader> getLocalResourceReader() {
        return LocalResourceReader;
    }

    public static /* synthetic */ void getLocalResourceReader$annotations() {
    }

    public static final String getResourceUri(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return DefaultResourceReader.getUri(path);
    }

    public static final Object readResourceBytes(String str, Continuation<? super byte[]> continuation) {
        return DefaultResourceReader.read(str);
    }
}
