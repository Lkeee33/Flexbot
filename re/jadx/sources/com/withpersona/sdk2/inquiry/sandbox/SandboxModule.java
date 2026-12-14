package com.withpersona.sdk2.inquiry.sandbox;

import com.squareup.workflow1.ui.ViewFactory;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import dagger.multibindings.IntoSet;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okio.Buffer;
import org.json.JSONObject;

/* JADX INFO: compiled from: SandboxModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sandbox/SandboxModule;", "", "<init>", "()V", "interceptor", "Lokhttp3/Interceptor;", "flags", "Lcom/withpersona/sdk2/inquiry/sandbox/SandboxFlags;", "Companion", "sandbox_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module
public final class SandboxModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: SandboxModule.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H\u0007¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sandbox/SandboxModule$Companion;", "", "<init>", "()V", "provideViewBindings", "", "Lcom/squareup/workflow1/ui/ViewFactory;", "sandbox_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Module
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Provides
        @JvmStatic
        @ElementsIntoSet
        public final Set<ViewFactory<?>> provideViewBindings() {
            return SetsKt__SetsJVMKt.setOf(SandboxScreenRunner.Companion);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response interceptor$lambda$4(SandboxFlags sandboxFlags, Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        RequestBody requestBody = request.body;
        String str = request.method;
        HttpUrl httpUrl = request.url;
        if ((!Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) httpUrl.pathSegments), "transition") && !Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) httpUrl.pathSegments), "government-id-classification")) || requestBody == null || !sandboxFlags.isSandboxModeEnabled) {
            return chain.proceed(request);
        }
        SandboxFlags.Companion companion = SandboxFlags.INSTANCE;
        SandboxFlags.ForcedStatus forcedStatus = sandboxFlags.debugForcedStatus;
        companion.getClass();
        String value = SandboxFlags.Companion.toKey(forcedStatus);
        MediaType mediaTypeContentType = requestBody.contentType();
        String str2 = mediaTypeContentType != null ? mediaTypeContentType.subtype : null;
        if (Intrinsics.areEqual(str2, "form-data")) {
            MultipartBody multipartBody = (MultipartBody) requestBody;
            MultipartBody.Builder builder = new MultipartBody.Builder(0);
            builder.setType(multipartBody.type);
            Iterator<T> it = multipartBody.parts.iterator();
            while (it.hasNext()) {
                builder.addPart((MultipartBody.Part) it.next());
            }
            Intrinsics.checkNotNullParameter("meta[workflowInitialVariables][debugForcedStatus]", "name");
            Intrinsics.checkNotNullParameter(value, "value");
            MultipartBody.Part.Companion.getClass();
            builder.addPart(MultipartBody.Part.Companion.createFormData("meta[workflowInitialVariables][debugForcedStatus]", value));
            MultipartBody multipartBodyBuild = builder.build();
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.method(str, multipartBodyBuild);
            return chain.proceed(builderNewBuilder.build());
        }
        if (!Intrinsics.areEqual(str2, "json")) {
            return chain.proceed(request);
        }
        Buffer buffer = new Buffer();
        requestBody.writeTo(buffer);
        JSONObject jSONObject = new JSONObject(buffer.readUtf8());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("meta");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("workflowInitialVariables", new JSONObject().put("debugForcedStatus", value));
        jSONObject.put("meta", jSONObjectOptJSONObject);
        RequestBody.Companion companion2 = RequestBody.INSTANCE;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        MediaType mediaTypeContentType2 = requestBody.contentType();
        companion2.getClass();
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2Create = RequestBody.Companion.create(string, mediaTypeContentType2);
        Request.Builder builderNewBuilder2 = request.newBuilder();
        builderNewBuilder2.method(str, requestBody$Companion$toRequestBody$2Create);
        return chain.proceed(builderNewBuilder2.build());
    }

    @Provides
    @JvmStatic
    @ElementsIntoSet
    public static final Set<ViewFactory<?>> provideViewBindings() {
        return INSTANCE.provideViewBindings();
    }

    @Provides
    @IntoSet
    public final Interceptor interceptor(final SandboxFlags flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        return new Interceptor() { // from class: com.withpersona.sdk2.inquiry.sandbox.SandboxModule$$ExternalSyntheticLambda0
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return SandboxModule.interceptor$lambda$4(flags, chain);
            }
        };
    }
}
