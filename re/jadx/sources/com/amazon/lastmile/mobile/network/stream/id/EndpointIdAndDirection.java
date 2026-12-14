package com.amazon.lastmile.mobile.network.stream.id;

import com.amazon.lastmile.mobile.network.Direction;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamIdGenerator.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/network/stream/id/EndpointIdAndDirection;", "", "direction", "Lcom/amazon/lastmile/mobile/network/Direction;", "<init>", "(Lcom/amazon/lastmile/mobile/network/Direction;)V", "getDirection", "()Lcom/amazon/lastmile/mobile/network/Direction;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EndpointIdAndDirection {
    private final Direction direction;

    public EndpointIdAndDirection(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.direction = direction;
    }

    public static /* synthetic */ EndpointIdAndDirection copy$default(EndpointIdAndDirection endpointIdAndDirection, Direction direction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            direction = endpointIdAndDirection.direction;
        }
        return endpointIdAndDirection.copy(direction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Direction getDirection() {
        return this.direction;
    }

    public final EndpointIdAndDirection copy(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        return new EndpointIdAndDirection(direction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EndpointIdAndDirection) && this.direction == ((EndpointIdAndDirection) other).direction;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public int hashCode() {
        return this.direction.hashCode();
    }

    public String toString() {
        return "EndpointIdAndDirection(direction=" + this.direction + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
