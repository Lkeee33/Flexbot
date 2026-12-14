package com.amazon.rabbit.platform.registry;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionInternal.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0006H\u0016J)\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u0002H\fH\u0016¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\n\u0010\u0012\u001a\u00020\u0003H\u0096\u0080\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/platform/registry/ExtensionInternal;", "Lcom/amazon/rabbit/platform/registry/Extension;", SandboxScenarioBroadcastReceiver.EXTRA_MODULE, "", "id", "configuration", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getConfiguration", "create", "R", ExifInterface.GPS_DIRECTION_TRUE, "property", "data", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getId", "getContributor", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExtensionInternal implements Extension {
    public static final int $stable = 8;
    private final JsonObject configuration;
    private final String id;
    private final String module;

    public ExtensionInternal(String module, String id, JsonObject configuration) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.module = module;
        this.id = id;
        this.configuration = configuration;
    }

    @Override // com.amazon.rabbit.platform.registry.Extension
    public /* bridge */ <R> R create(String str) {
        return (R) super.create(str);
    }

    @Override // com.amazon.rabbit.platform.registry.Extension
    public <R, T> R create(String property, T data) {
        String asString;
        R r2;
        Intrinsics.checkNotNullParameter(property, "property");
        JsonPrimitive asJsonPrimitive = this.configuration.getAsJsonPrimitive(property);
        if (asJsonPrimitive != null && (asString = asJsonPrimitive.getAsString()) != null) {
            R r3 = (R) Class.forName(asString).newInstance();
            Extension.Factory factory = r3 instanceof Extension.Factory ? (Extension.Factory) r3 : null;
            return (factory == null || (r2 = (R) factory.create(this.configuration, data)) == null) ? r3 : r2;
        }
        throw new IllegalArgumentException(this + " configuration missing " + property);
    }

    @Override // com.amazon.rabbit.platform.registry.Extension
    public JsonObject getConfiguration() {
        return this.configuration;
    }

    @Override // com.amazon.rabbit.platform.registry.Contribution
    /* JADX INFO: renamed from: getContributor, reason: from getter */
    public String getModule() {
        return this.module;
    }

    @Override // com.amazon.rabbit.platform.registry.Contribution
    public String getId() {
        return this.id;
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("Extension: (", this.module, " : ", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
