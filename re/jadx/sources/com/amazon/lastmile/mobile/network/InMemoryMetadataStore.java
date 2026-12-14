package com.amazon.lastmile.mobile.network;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetadataStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\n\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000b\u001a\u00020\bH\u0016J\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\n\u0010\n\u001a\u00060\u0006j\u0002`\u0007H\u0016J$\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J(\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u00060\u0006j\u0002`\u00072\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fH\u0016J\u001c\u0010\u0011\u001a\u00020\u000e2\n\u0010\n\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0014\u0010\u0011\u001a\u00020\u000e2\n\u0010\n\u001a\u00060\u0006j\u0002`\u0007H\u0016R*\u0010\u0004\u001a\u001e\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/network/InMemoryMetadataStore;", "Lcom/amazon/lastmile/mobile/network/MetadataStore;", "<init>", "()V", "metadata", "", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "", "get", "endpointIdentifier", "key", "", "put", "", "value", "values", "remove", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InMemoryMetadataStore implements MetadataStore {
    private final Map<UUID, Map<String, String>> metadata = new LinkedHashMap();

    @Override // com.amazon.lastmile.mobile.network.MetadataStore
    public String get(UUID endpointIdentifier, String key) {
        Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> map = this.metadata.get(endpointIdentifier);
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    @Override // com.amazon.lastmile.mobile.network.MetadataStore
    public Map<String, String> get(UUID endpointIdentifier) {
        Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        Map<String, String> map = this.metadata.get(endpointIdentifier);
        if (map != null) {
            return MapsKt__MapsKt.toMap(map);
        }
        return null;
    }

    @Override // com.amazon.lastmile.mobile.network.MetadataStore
    public void put(UUID endpointIdentifier, String key, String value) {
        Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<UUID, Map<String, String>> map = this.metadata;
        Map<String, String> linkedHashMap = map.get(endpointIdentifier);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(endpointIdentifier, linkedHashMap);
        }
        linkedHashMap.put(key, value);
    }

    @Override // com.amazon.lastmile.mobile.network.MetadataStore
    public void put(UUID endpointIdentifier, Map<String, String> values) {
        Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        Intrinsics.checkNotNullParameter(values, "values");
        Map<UUID, Map<String, String>> map = this.metadata;
        Map<String, String> linkedHashMap = map.get(endpointIdentifier);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(endpointIdentifier, linkedHashMap);
        }
        linkedHashMap.putAll(values);
    }

    @Override // com.amazon.lastmile.mobile.network.MetadataStore
    public void remove(UUID endpointIdentifier) {
        Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        this.metadata.remove(endpointIdentifier);
    }

    @Override // com.amazon.lastmile.mobile.network.MetadataStore
    public void remove(UUID endpointIdentifier, String key) {
        Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> map = this.metadata.get(endpointIdentifier);
        if (map != null) {
            map.remove(key);
        }
    }
}
