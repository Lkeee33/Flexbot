package com.amazon.safeguard.enforcement.config;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.Json;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;

/* JADX INFO: compiled from: SafeguardConfigDownLoaderImpl.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u00012\u00020\u0002:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\b¨\u0006\n"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/SafeguardConfigDownLoaderImpl;", "Lcom/amazon/safeguard/enforcement/config/SafeguardConfigDownloader;", "Lsoftware/amazon/app/platform/scope/Scoped;", "<init>", "()V", "downloadConfigJSON", "", "sessionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ResponseCreator", "safeguard-config-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafeguardConfigDownLoaderImpl implements SafeguardConfigDownloader, Scoped {

    /* JADX INFO: renamed from: ResponseCreator, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.amazon.safeguard.enforcement.config.SafeguardConfigDownLoaderImpl$ResponseCreator, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SafeguardConfigDownLoaderImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/SafeguardConfigDownLoaderImpl$ResponseCreator;", "", "<init>", "()V", "createFakeResponse", "Lcom/amazon/safeguard/enforcement/config/GetSafeguardConfigResponse;", "safeguard-config-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetSafeguardConfigResponse createFakeResponse() {
            return new GetSafeguardConfigResponse(DefaultSafeguardConfigKt.getDefaultConfig());
        }
    }

    @Override // com.amazon.safeguard.enforcement.config.SafeguardConfigDownloader
    public Object downloadConfigJSON(String str, Continuation<? super String> continuation) {
        Json.Companion companion = Json.INSTANCE;
        GetSafeguardConfigResponse getSafeguardConfigResponseCreateFakeResponse = INSTANCE.createFakeResponse();
        companion.getClass();
        return companion.encodeToString(GetSafeguardConfigResponse.INSTANCE.serializer(), getSafeguardConfigResponseCreateFakeResponse);
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public /* bridge */ void onEnterScope(Scope scope) {
        super.onEnterScope(scope);
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public /* bridge */ void onExitScope() {
    }
}
