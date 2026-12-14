package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.JsonPathParser;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionAspect.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fH\u0016J\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0004\u001a\u0004\u0018\u0001H\u0014\"\n\b\u0000\u0010\u0014\u0018\u0001*\u00020\u0015H\u0086\b¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0006\u001a\u0004\u0018\u0001H\u0014\"\n\b\u0000\u0010\u0014\u0018\u0001*\u00020\u0015H\u0086\b¢\u0006\u0002\u0010\u0016J%\u0010\u0004\u001a\u0004\u0018\u0001H\u0014\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001c¢\u0006\u0002\u0010\u001dJ%\u0010\u0006\u001a\u0004\u0018\u0001H\u0014\"\b\b\u0000\u0010\u0014*\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00140\u001c¢\u0006\u0002\u0010\u001dJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u001a¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/ExtensionAspect;", "Lcom/amazon/rabbit/platform/aspects/Aspect;", "resource", "", "parameters", "Lcom/google/gson/JsonObject;", "extension", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;)V", "getResource", "()Ljava/lang/String;", "getParameters", "()Lcom/google/gson/JsonObject;", "getExtension", "getStateNames", "", "getStateList", "obj", "applyToAllStates", "", ExifInterface.GPS_DIRECTION_TRUE, "", "()Ljava/lang/Object;", "cachedParams", "getCachedParams", "setCachedParams", "(Ljava/lang/Object;)V", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "cachedExtension", "getCachedExtension", "setCachedExtension", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtensionAspect extends Aspect {
    public static final int $stable = 8;
    private Object cachedExtension;
    private Object cachedParams;

    @SerializedName(alternate = {"extension"}, value = "Extension")
    private final JsonObject extension;

    @SerializedName(alternate = {"parameters"}, value = "Parameters")
    private final JsonObject parameters;

    @SerializedName(alternate = {"resource"}, value = JsonDocumentFields.RESOURCE)
    private final String resource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExtensionAspect(String resource, JsonObject jsonObject, JsonObject jsonObject2) {
        super(AspectType.Extension, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.resource = resource;
        this.parameters = jsonObject;
        this.extension = jsonObject2;
    }

    public /* synthetic */ ExtensionAspect(String str, JsonObject jsonObject, JsonObject jsonObject2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : jsonObject, (i2 & 4) != 0 ? null : jsonObject2);
    }

    public static /* synthetic */ ExtensionAspect copy$default(ExtensionAspect extensionAspect, String str, JsonObject jsonObject, JsonObject jsonObject2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = extensionAspect.resource;
        }
        if ((i2 & 2) != 0) {
            jsonObject = extensionAspect.parameters;
        }
        if ((i2 & 4) != 0) {
            jsonObject2 = extensionAspect.extension;
        }
        return extensionAspect.copy(str, jsonObject, jsonObject2);
    }

    private final List<String> getStateList(JsonObject obj) {
        Object next;
        JsonElement jsonElement;
        JsonArray asJsonArray;
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"states", "States"}).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!obj.has((String) next));
        String str = (String) next;
        if (str != null && (jsonElement = obj.get(str)) != null) {
            if (!jsonElement.isJsonArray()) {
                jsonElement = null;
            }
            if (jsonElement != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                Iterator<JsonElement> it2 = asJsonArray.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().getAsString());
                }
                return arrayList;
            }
        }
        return null;
    }

    @Override // com.amazon.rabbit.platform.aspects.Aspect
    public boolean applyToAllStates() {
        return getStateNames().isEmpty();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getExtension() {
        return this.extension;
    }

    public final ExtensionAspect copy(String resource, JsonObject parameters, JsonObject extension) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return new ExtensionAspect(resource, parameters, extension);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionAspect)) {
            return false;
        }
        ExtensionAspect extensionAspect = (ExtensionAspect) other;
        return Intrinsics.areEqual(this.resource, extensionAspect.resource) && Intrinsics.areEqual(this.parameters, extensionAspect.parameters) && Intrinsics.areEqual(this.extension, extensionAspect.extension);
    }

    public final /* synthetic */ <T> T extension() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) extension(Object.class);
    }

    public final <T> T extension(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.extension == null) {
            return null;
        }
        if (this.cachedExtension == null) {
            this.cachedExtension = JsonPathParser.INSTANCE.getGson().fromJson((JsonElement) this.extension, (Class) clazz);
        }
        T t2 = (T) this.cachedExtension;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.amazon.rabbit.platform.aspects.ExtensionAspect.extension");
        return t2;
    }

    public final Object getCachedExtension() {
        return this.cachedExtension;
    }

    public final Object getCachedParams() {
        return this.cachedParams;
    }

    public final JsonObject getExtension() {
        return this.extension;
    }

    public final JsonObject getParameters() {
        return this.parameters;
    }

    public final String getResource() {
        return this.resource;
    }

    @Override // com.amazon.rabbit.platform.aspects.Aspect
    public List<String> getStateNames() {
        List<String> stateList;
        JsonObject jsonObject = this.extension;
        return (jsonObject == null || (stateList = getStateList(jsonObject)) == null) ? CollectionsKt__CollectionsKt.emptyList() : stateList;
    }

    public int hashCode() {
        int iHashCode = this.resource.hashCode() * 31;
        JsonObject jsonObject = this.parameters;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.extension;
        return iHashCode2 + (jsonObject2 != null ? jsonObject2.hashCode() : 0);
    }

    public final /* synthetic */ <T> T parameters() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) parameters(Object.class);
    }

    public final <T> T parameters(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.parameters == null) {
            return null;
        }
        if (this.cachedParams == null) {
            this.cachedParams = JsonPathParser.INSTANCE.getGson().fromJson((JsonElement) this.parameters, (Class) clazz);
        }
        T t2 = (T) this.cachedParams;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.amazon.rabbit.platform.aspects.ExtensionAspect.parameters");
        return t2;
    }

    public final void setCachedExtension(Object obj) {
        this.cachedExtension = obj;
    }

    public final void setCachedParams(Object obj) {
        this.cachedParams = obj;
    }

    public String toString() {
        return "ExtensionAspect(resource=" + this.resource + ", parameters=" + this.parameters + ", extension=" + this.extension + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
