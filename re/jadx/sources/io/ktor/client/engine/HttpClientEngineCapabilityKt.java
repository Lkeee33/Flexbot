package io.ktor.client.engine;

import io.ktor.client.plugins.HttpTimeout;
import io.ktor.util.AttributeKey;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* JADX INFO: compiled from: HttpClientEngineCapability.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HttpClientEngineCapabilityKt {
    private static final AttributeKey<Map<HttpClientEngineCapability<?>, Object>> ENGINE_CAPABILITIES_KEY = new AttributeKey<>("EngineCapabilities");
    private static final Set<HttpTimeout.Plugin> DEFAULT_CAPABILITIES = SetsKt__SetsJVMKt.setOf(HttpTimeout.Plugin);

    public static final Set<HttpTimeout.Plugin> getDEFAULT_CAPABILITIES() {
        return DEFAULT_CAPABILITIES;
    }

    public static final AttributeKey<Map<HttpClientEngineCapability<?>, Object>> getENGINE_CAPABILITIES_KEY() {
        return ENGINE_CAPABILITIES_KEY;
    }
}
