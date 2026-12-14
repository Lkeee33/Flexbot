package coil3.network;

import coil3.network.internal.DefaultCacheStrategy;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheStrategy.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface CacheStrategy {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final CacheStrategy DEFAULT = new DefaultCacheStrategy();

    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006"}, d2 = {"Lcoil3/network/CacheStrategy$Companion;", "", "<init>", "()V", TakePhotoTaskHandlerContractKt.DEFAULT, "Lcoil3/network/CacheStrategy;", "coil-network-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CacheStrategy.kt */
    public static final class ReadResult {
        public final NetworkResponse response;

        public ReadResult(NetworkResponse networkResponse) {
            this.response = networkResponse;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ReadResult) {
                return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.response, ((ReadResult) obj).response);
            }
            return false;
        }

        public final int hashCode() {
            NetworkResponse networkResponse = this.response;
            if (networkResponse != null) {
                return networkResponse.hashCode();
            }
            return 0;
        }

        public final String toString() {
            return "ReadResult(request=null, response=" + this.response + ')';
        }
    }

    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0012¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcoil3/network/CacheStrategy$WriteResult;", "", "<init>", "()V", "Companion", "coil-network-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WriteResult {
        public static final WriteResult DISABLED = new WriteResult();
        public final NetworkResponse response;

        private WriteResult() {
            this.response = null;
        }

        public WriteResult(NetworkResponse networkResponse) {
            this.response = networkResponse;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof WriteResult) {
                return Intrinsics.areEqual(this.response, ((WriteResult) obj).response);
            }
            return false;
        }

        public final int hashCode() {
            NetworkResponse networkResponse = this.response;
            if (networkResponse != null) {
                return networkResponse.hashCode();
            }
            return 0;
        }

        public final String toString() {
            return "WriteResult(response=" + this.response + ')';
        }
    }

    ReadResult read(NetworkResponse networkResponse);

    WriteResult write(NetworkResponse networkResponse, NetworkResponse networkResponse2);
}
