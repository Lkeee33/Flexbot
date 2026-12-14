package com.amazon.lastmile.mobile.cache;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.platform.metrics.StateEventScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.io.Source;

/* JADX INFO: compiled from: AssetService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001+J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\nH&J\u001c\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00120\u000f2\u0006\u0010\u0013\u001a\u00020\nH&J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\u0013\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u001b\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ.\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 H¦@¢\u0006\u0002\u0010!J.\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\bH¦@¢\u0006\u0002\u0010#J.\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010$\u001a\u00020\rH¦@¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020'2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0018J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020*H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/cache/AssetService;", "", "state", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/lastmile/mobile/cache/AssetService$State;", "getState", "()Lkotlinx/coroutines/flow/SharedFlow;", "getSourceOrNull", "Lkotlinx/io/Source;", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByteArrayOrNull", "", "getAssetAsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/mobile/cache/Asset;", "getAssetsByGroupAsFlow", "", "groupId", "getAssetOrNull", "getAssetsByGroup", "getAssetsByGroupAndMetadata", "metadata", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAsset", "", "deleteAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAssetsByGroup", "addAsset", ExtendedNewsfeedRow.PRIORITY, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "source", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/io/Source;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAssetMetadata", "", "start", "scope", "Lkotlinx/coroutines/CoroutineScope;", StateEventScope.eventScopeName, "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AssetService {

    /* JADX INFO: compiled from: AssetService.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lastmile/mobile/cache/AssetService$State;", "", "sizeInBytes", "", "atCapacity", "", "<init>", "(JZ)V", "getSizeInBytes", "()J", "getAtCapacity", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class State {
        private final boolean atCapacity;
        private final long sizeInBytes;

        public State(long j2, boolean z2) {
            this.sizeInBytes = j2;
            this.atCapacity = z2;
        }

        public static /* synthetic */ State copy$default(State state, long j2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = state.sizeInBytes;
            }
            if ((i2 & 2) != 0) {
                z2 = state.atCapacity;
            }
            return state.copy(j2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSizeInBytes() {
            return this.sizeInBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAtCapacity() {
            return this.atCapacity;
        }

        public final State copy(long sizeInBytes, boolean atCapacity) {
            return new State(sizeInBytes, atCapacity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.sizeInBytes == state.sizeInBytes && this.atCapacity == state.atCapacity;
        }

        public final boolean getAtCapacity() {
            return this.atCapacity;
        }

        public final long getSizeInBytes() {
            return this.sizeInBytes;
        }

        public int hashCode() {
            return Boolean.hashCode(this.atCapacity) + (Long.hashCode(this.sizeInBytes) * 31);
        }

        public String toString() {
            return "State(sizeInBytes=" + this.sizeInBytes + ", atCapacity=" + this.atCapacity + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    Object addAsset(String str, String str2, String str3, int i2, Continuation<? super Unit> continuation);

    Object addAsset(String str, String str2, String str3, Source source, Continuation<? super Unit> continuation);

    Object addAsset(String str, String str2, String str3, byte[] bArr, Continuation<? super Unit> continuation);

    Object deleteAll(Continuation<? super Unit> continuation);

    Object deleteAsset(String str, Continuation<? super Unit> continuation);

    Object deleteAssetsByGroup(String str, Continuation<? super Unit> continuation);

    Flow<Asset> getAssetAsFlow(String id);

    Object getAssetOrNull(String str, Continuation<? super Asset> continuation);

    Object getAssetsByGroup(String str, Continuation<? super List<Asset>> continuation);

    Object getAssetsByGroupAndMetadata(String str, String str2, Continuation<? super List<Asset>> continuation);

    Flow<List<Asset>> getAssetsByGroupAsFlow(String groupId);

    Object getByteArrayOrNull(String str, Continuation<? super byte[]> continuation);

    Object getSourceOrNull(String str, Continuation<? super Source> continuation);

    SharedFlow<State> getState();

    void start(CoroutineScope scope);

    Object updateAssetMetadata(String str, String str2, Continuation<? super Boolean> continuation);
}
