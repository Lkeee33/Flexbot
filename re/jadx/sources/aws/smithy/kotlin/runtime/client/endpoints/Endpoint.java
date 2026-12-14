package aws.smithy.kotlin.runtime.client.endpoints;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.collections.ValuesMap;
import aws.smithy.kotlin.runtime.net.url.Url;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Endpoint.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Endpoint {
    public final Attributes attributes;
    public final ValuesMap<String> headers;
    public final Url uri;

    public Endpoint() {
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Endpoint(Url uri) {
        this(uri, null, AttributesKt.emptyAttributes());
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public Endpoint(Url uri, ValuesMap<String> valuesMap, Attributes attributes) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.uri = uri;
        this.headers = valuesMap;
        this.attributes = attributes;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Endpoint(String uri) {
        this(Url.Companion.parse$default(Url.Companion, uri, null, 2, null));
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public static Endpoint copy$default(Endpoint endpoint, Url uri, ValuesMap valuesMap, Attributes attributes, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uri = endpoint.uri;
        }
        if ((i2 & 2) != 0) {
            valuesMap = endpoint.headers;
        }
        if ((i2 & 4) != 0) {
            attributes = endpoint.attributes;
        }
        endpoint.getClass();
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return new Endpoint(uri, valuesMap, attributes);
    }

    public static /* synthetic */ void getAttributes$annotations() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Endpoint)) {
            return false;
        }
        Endpoint endpoint = (Endpoint) obj;
        return Intrinsics.areEqual(this.uri, endpoint.uri) && Intrinsics.areEqual(this.headers, endpoint.headers) && Intrinsics.areEqual(this.attributes, endpoint.attributes);
    }

    public final int hashCode() {
        int iHashCode = this.uri.hashCode() * 31;
        ValuesMap<String> valuesMap = this.headers;
        return this.attributes.hashCode() + ((iHashCode + (valuesMap != null ? valuesMap.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Endpoint(uri=" + this.uri + ", headers=" + this.headers + ", attributes=" + this.attributes + ')';
    }
}
