package com.amazon.lastmile.mobile.network.notifications;

import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.network.stream.id.StreamId;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent;", "", "WindowUpdate", "StreamDataUpdate", "AckDataAvailable", "Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$AckDataAvailable;", "Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$StreamDataUpdate;", "Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$WindowUpdate;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UpdateEvent {

    /* JADX INFO: compiled from: UpdateEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$AckDataAvailable;", "Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent;", "remoteIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "<init>", "(Ljava/util/UUID;)V", "getRemoteIdentifier", "()Ljava/util/UUID;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AckDataAvailable implements UpdateEvent {
        private final UUID remoteIdentifier;

        public AckDataAvailable(UUID remoteIdentifier) {
            Intrinsics.checkNotNullParameter(remoteIdentifier, "remoteIdentifier");
            this.remoteIdentifier = remoteIdentifier;
        }

        public static /* synthetic */ AckDataAvailable copy$default(AckDataAvailable ackDataAvailable, UUID uuid, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uuid = ackDataAvailable.remoteIdentifier;
            }
            return ackDataAvailable.copy(uuid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UUID getRemoteIdentifier() {
            return this.remoteIdentifier;
        }

        public final AckDataAvailable copy(UUID remoteIdentifier) {
            Intrinsics.checkNotNullParameter(remoteIdentifier, "remoteIdentifier");
            return new AckDataAvailable(remoteIdentifier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AckDataAvailable) && Intrinsics.areEqual(this.remoteIdentifier, ((AckDataAvailable) other).remoteIdentifier);
        }

        public final UUID getRemoteIdentifier() {
            return this.remoteIdentifier;
        }

        public int hashCode() {
            return this.remoteIdentifier.hashCode();
        }

        public String toString() {
            return EnforcementMetadata$$ExternalSyntheticOutline0.m("AckDataAvailable(remoteIdentifier=", CrashDetailKeys.CLOSED_PARENTHESIS, this.remoteIdentifier);
        }
    }

    /* JADX INFO: compiled from: UpdateEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$StreamDataUpdate;", "Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent;", "streamId", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStreamId-w1h-PGE", "()I", "I", "component1", "component1-w1h-PGE", "copy", "copy-vvzx6Xs", "(I)Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$StreamDataUpdate;", "equals", "", "other", "", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StreamDataUpdate implements UpdateEvent {
        private final int streamId;

        private StreamDataUpdate(int i2) {
            this.streamId = i2;
        }

        public /* synthetic */ StreamDataUpdate(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs$default, reason: not valid java name */
        public static /* synthetic */ StreamDataUpdate m13534copyvvzx6Xs$default(StreamDataUpdate streamDataUpdate, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = streamDataUpdate.streamId;
            }
            return streamDataUpdate.m13536copyvvzx6Xs(i2);
        }

        /* JADX INFO: renamed from: component1-w1h-PGE, reason: not valid java name and from getter */
        public final int getStreamId() {
            return this.streamId;
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs, reason: not valid java name */
        public final StreamDataUpdate m13536copyvvzx6Xs(int streamId) {
            return new StreamDataUpdate(streamId, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StreamDataUpdate) && StreamId.m13549equalsimpl0(this.streamId, ((StreamDataUpdate) other).streamId);
        }

        /* JADX INFO: renamed from: getStreamId-w1h-PGE, reason: not valid java name */
        public final int m13537getStreamIdw1hPGE() {
            return this.streamId;
        }

        public int hashCode() {
            return StreamId.m13550hashCodeimpl(this.streamId);
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StreamDataUpdate(streamId=", StreamId.m13551toStringimpl(this.streamId), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: UpdateEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$WindowUpdate;", "Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent;", "streamId", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStreamId-w1h-PGE", "()I", "I", "component1", "component1-w1h-PGE", "copy", "copy-vvzx6Xs", "(I)Lcom/amazon/lastmile/mobile/network/notifications/UpdateEvent$WindowUpdate;", "equals", "", "other", "", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WindowUpdate implements UpdateEvent {
        private final int streamId;

        private WindowUpdate(int i2) {
            this.streamId = i2;
        }

        public /* synthetic */ WindowUpdate(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs$default, reason: not valid java name */
        public static /* synthetic */ WindowUpdate m13538copyvvzx6Xs$default(WindowUpdate windowUpdate, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = windowUpdate.streamId;
            }
            return windowUpdate.m13540copyvvzx6Xs(i2);
        }

        /* JADX INFO: renamed from: component1-w1h-PGE, reason: not valid java name and from getter */
        public final int getStreamId() {
            return this.streamId;
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs, reason: not valid java name */
        public final WindowUpdate m13540copyvvzx6Xs(int streamId) {
            return new WindowUpdate(streamId, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WindowUpdate) && StreamId.m13549equalsimpl0(this.streamId, ((WindowUpdate) other).streamId);
        }

        /* JADX INFO: renamed from: getStreamId-w1h-PGE, reason: not valid java name */
        public final int m13541getStreamIdw1hPGE() {
            return this.streamId;
        }

        public int hashCode() {
            return StreamId.m13550hashCodeimpl(this.streamId);
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("WindowUpdate(streamId=", StreamId.m13551toStringimpl(this.streamId), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
