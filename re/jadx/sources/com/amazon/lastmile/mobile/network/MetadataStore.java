package com.amazon.lastmile.mobile.network;

import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetadataStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\"\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J$\u0010\t\u001a\u00020\n2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H&J(\u0010\t\u001a\u00020\n2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bH&J\u001c\u0010\r\u001a\u00020\n2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0014\u0010\r\u001a\u00020\n2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/MetadataStore;", "", "get", "", "endpointIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "key", "", "put", "", "value", "values", "remove", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MetadataStore {
    String get(UUID endpointIdentifier, String key);

    Map<String, String> get(UUID endpointIdentifier);

    void put(UUID endpointIdentifier, String key, String value);

    void put(UUID endpointIdentifier, Map<String, String> values);

    void remove(UUID endpointIdentifier);

    void remove(UUID endpointIdentifier, String key);
}
