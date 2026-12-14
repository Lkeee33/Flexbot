package com.amazon.geostudio.sdk;

import com.amazon.geostudio.sdk.auth.AuthProvider;
import com.amazon.geostudio.sdk.renderer.GeoStudioRendererConfig;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoStudioConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB\u001d\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/geostudio/sdk/GeoStudioConfig;", "", "rendererConfig", "Lcom/amazon/geostudio/sdk/renderer/GeoStudioRendererConfig;", "authProvider", "Lcom/amazon/geostudio/sdk/auth/AuthProvider;", "<init>", "(Lcom/amazon/geostudio/sdk/renderer/GeoStudioRendererConfig;Lcom/amazon/geostudio/sdk/auth/AuthProvider;)V", "getRendererConfig", "()Lcom/amazon/geostudio/sdk/renderer/GeoStudioRendererConfig;", "getAuthProvider", "()Lcom/amazon/geostudio/sdk/auth/AuthProvider;", "Builder", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoStudioConfig {
    private final AuthProvider authProvider;
    private final GeoStudioRendererConfig rendererConfig;

    /* JADX INFO: compiled from: GeoStudioConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/geostudio/sdk/GeoStudioConfig$Builder;", "", "<init>", "()V", "rendererConfig", "Lcom/amazon/geostudio/sdk/renderer/GeoStudioRendererConfig;", "authProvider", "Lcom/amazon/geostudio/sdk/auth/AuthProvider;", "config", "provider", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/geostudio/sdk/GeoStudioConfig;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private AuthProvider authProvider;
        private GeoStudioRendererConfig rendererConfig;

        public final Builder authProvider(AuthProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.authProvider = provider;
            return this;
        }

        public final GeoStudioConfig build() {
            return new GeoStudioConfig(this.rendererConfig, this.authProvider, null);
        }

        public final Builder rendererConfig(GeoStudioRendererConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.rendererConfig = config;
            return this;
        }
    }

    private GeoStudioConfig(GeoStudioRendererConfig geoStudioRendererConfig, AuthProvider authProvider) {
        this.rendererConfig = geoStudioRendererConfig;
        this.authProvider = authProvider;
    }

    public /* synthetic */ GeoStudioConfig(GeoStudioRendererConfig geoStudioRendererConfig, AuthProvider authProvider, DefaultConstructorMarker defaultConstructorMarker) {
        this(geoStudioRendererConfig, authProvider);
    }

    public final AuthProvider getAuthProvider() {
        return this.authProvider;
    }

    public final GeoStudioRendererConfig getRendererConfig() {
        return this.rendererConfig;
    }
}
