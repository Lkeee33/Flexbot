package com.amazon.lastmile.mobile.network.notifications;

import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.network.stream.id.StreamId;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Notification.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/Notification;", "", "StreamHasDataNotification", "WindowUpdateNotification", "AcknowledgedNotification", "Lcom/amazon/lastmile/mobile/network/notifications/Notification$AcknowledgedNotification;", "Lcom/amazon/lastmile/mobile/network/notifications/Notification$StreamHasDataNotification;", "Lcom/amazon/lastmile/mobile/network/notifications/Notification$WindowUpdateNotification;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Notification {

    /* JADX INFO: compiled from: Notification.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/Notification$AcknowledgedNotification;", "Lcom/amazon/lastmile/mobile/network/notifications/Notification;", "remoteIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "<init>", "(Ljava/util/UUID;)V", "getRemoteIdentifier", "()Ljava/util/UUID;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AcknowledgedNotification implements Notification {
        private final UUID remoteIdentifier;

        public AcknowledgedNotification(UUID remoteIdentifier) {
            Intrinsics.checkNotNullParameter(remoteIdentifier, "remoteIdentifier");
            this.remoteIdentifier = remoteIdentifier;
        }

        public static /* synthetic */ AcknowledgedNotification copy$default(AcknowledgedNotification acknowledgedNotification, UUID uuid, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uuid = acknowledgedNotification.remoteIdentifier;
            }
            return acknowledgedNotification.copy(uuid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UUID getRemoteIdentifier() {
            return this.remoteIdentifier;
        }

        public final AcknowledgedNotification copy(UUID remoteIdentifier) {
            Intrinsics.checkNotNullParameter(remoteIdentifier, "remoteIdentifier");
            return new AcknowledgedNotification(remoteIdentifier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AcknowledgedNotification) && Intrinsics.areEqual(this.remoteIdentifier, ((AcknowledgedNotification) other).remoteIdentifier);
        }

        public final UUID getRemoteIdentifier() {
            return this.remoteIdentifier;
        }

        public int hashCode() {
            return this.remoteIdentifier.hashCode();
        }

        public String toString() {
            return EnforcementMetadata$$ExternalSyntheticOutline0.m("AcknowledgedNotification(remoteIdentifier=", CrashDetailKeys.CLOSED_PARENTHESIS, this.remoteIdentifier);
        }
    }

    /* JADX INFO: compiled from: Notification.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/Notification$StreamHasDataNotification;", "Lcom/amazon/lastmile/mobile/network/notifications/Notification;", "streamId", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStreamId-w1h-PGE", "()I", "I", "component1", "component1-w1h-PGE", "copy", "copy-vvzx6Xs", "(I)Lcom/amazon/lastmile/mobile/network/notifications/Notification$StreamHasDataNotification;", "equals", "", "other", "", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StreamHasDataNotification implements Notification {
        private final int streamId;

        private StreamHasDataNotification(int i2) {
            this.streamId = i2;
        }

        public /* synthetic */ StreamHasDataNotification(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs$default, reason: not valid java name */
        public static /* synthetic */ StreamHasDataNotification m13526copyvvzx6Xs$default(StreamHasDataNotification streamHasDataNotification, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = streamHasDataNotification.streamId;
            }
            return streamHasDataNotification.m13528copyvvzx6Xs(i2);
        }

        /* JADX INFO: renamed from: component1-w1h-PGE, reason: not valid java name and from getter */
        public final int getStreamId() {
            return this.streamId;
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs, reason: not valid java name */
        public final StreamHasDataNotification m13528copyvvzx6Xs(int streamId) {
            return new StreamHasDataNotification(streamId, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StreamHasDataNotification) && StreamId.m13549equalsimpl0(this.streamId, ((StreamHasDataNotification) other).streamId);
        }

        /* JADX INFO: renamed from: getStreamId-w1h-PGE, reason: not valid java name */
        public final int m13529getStreamIdw1hPGE() {
            return this.streamId;
        }

        public int hashCode() {
            return StreamId.m13550hashCodeimpl(this.streamId);
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StreamHasDataNotification(streamId=", StreamId.m13551toStringimpl(this.streamId), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Notification.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/mobile/network/notifications/Notification$WindowUpdateNotification;", "Lcom/amazon/lastmile/mobile/network/notifications/Notification;", "streamId", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "<init>", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStreamId-w1h-PGE", "()I", "I", "component1", "component1-w1h-PGE", "copy", "copy-vvzx6Xs", "(I)Lcom/amazon/lastmile/mobile/network/notifications/Notification$WindowUpdateNotification;", "equals", "", "other", "", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WindowUpdateNotification implements Notification {
        private final int streamId;

        private WindowUpdateNotification(int i2) {
            this.streamId = i2;
        }

        public /* synthetic */ WindowUpdateNotification(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs$default, reason: not valid java name */
        public static /* synthetic */ WindowUpdateNotification m13530copyvvzx6Xs$default(WindowUpdateNotification windowUpdateNotification, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = windowUpdateNotification.streamId;
            }
            return windowUpdateNotification.m13532copyvvzx6Xs(i2);
        }

        /* JADX INFO: renamed from: component1-w1h-PGE, reason: not valid java name and from getter */
        public final int getStreamId() {
            return this.streamId;
        }

        /* JADX INFO: renamed from: copy-vvzx6Xs, reason: not valid java name */
        public final WindowUpdateNotification m13532copyvvzx6Xs(int streamId) {
            return new WindowUpdateNotification(streamId, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WindowUpdateNotification) && StreamId.m13549equalsimpl0(this.streamId, ((WindowUpdateNotification) other).streamId);
        }

        /* JADX INFO: renamed from: getStreamId-w1h-PGE, reason: not valid java name */
        public final int m13533getStreamIdw1hPGE() {
            return this.streamId;
        }

        public int hashCode() {
            return StreamId.m13550hashCodeimpl(this.streamId);
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("WindowUpdateNotification(streamId=", StreamId.m13551toStringimpl(this.streamId), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
