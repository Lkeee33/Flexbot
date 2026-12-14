package coil3.network;

import a.F$$ExternalSyntheticOutline1;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/network/NetworkResponse;", "", "coil-network-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkResponse {
    public final NetworkResponseBody body;
    public final int code;
    public final Object delegate;
    public final NetworkHeaders headers;
    public final long requestMillis;
    public final long responseMillis;

    public NetworkResponse() {
        this(0, 0L, 0L, null, 63);
    }

    public /* synthetic */ NetworkResponse(int i2, long j2, long j3, NetworkHeaders networkHeaders, int i3) {
        this((i3 & 1) != 0 ? 200 : i2, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) != 0 ? 0L : j3, (i3 & 8) != 0 ? NetworkHeaders.EMPTY : networkHeaders, null, null);
    }

    public NetworkResponse(int i2, long j2, long j3, NetworkHeaders networkHeaders, NetworkResponseBody networkResponseBody, Object obj) {
        this.code = i2;
        this.requestMillis = j2;
        this.responseMillis = j3;
        this.headers = networkHeaders;
        this.body = networkResponseBody;
        this.delegate = obj;
    }

    public static NetworkResponse copy$default(NetworkResponse networkResponse, int i2, long j2, long j3, NetworkHeaders networkHeaders, NetworkResponseBody networkResponseBody, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            i2 = networkResponse.code;
        }
        if ((i3 & 2) != 0) {
            j2 = networkResponse.requestMillis;
        }
        if ((i3 & 4) != 0) {
            j3 = networkResponse.responseMillis;
        }
        if ((i3 & 8) != 0) {
            networkHeaders = networkResponse.headers;
        }
        if ((i3 & 16) != 0) {
            networkResponseBody = networkResponse.body;
        }
        if ((i3 & 32) != 0) {
            obj = networkResponse.delegate;
        }
        Object obj3 = obj;
        networkResponse.getClass();
        long j4 = j3;
        return new NetworkResponse(i2, j2, j4, networkHeaders, networkResponseBody, obj3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkResponse)) {
            return false;
        }
        NetworkResponse networkResponse = (NetworkResponse) obj;
        return this.code == networkResponse.code && this.requestMillis == networkResponse.requestMillis && this.responseMillis == networkResponse.responseMillis && Intrinsics.areEqual(this.headers, networkResponse.headers) && Intrinsics.areEqual(this.body, networkResponse.body) && Intrinsics.areEqual(this.delegate, networkResponse.delegate);
    }

    public final int hashCode() {
        int iM = DoubleList$$ExternalSyntheticOutline0.m(this.headers.data, F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(this.code * 31, 31, this.requestMillis), 31, this.responseMillis), 31);
        NetworkResponseBody networkResponseBody = this.body;
        int iHashCode = (iM + (networkResponseBody == null ? 0 : networkResponseBody.hashCode())) * 31;
        Object obj = this.delegate;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse(code=");
        sb.append(this.code);
        sb.append(", requestMillis=");
        sb.append(this.requestMillis);
        sb.append(", responseMillis=");
        sb.append(this.responseMillis);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", delegate=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.delegate, ')');
    }
}
