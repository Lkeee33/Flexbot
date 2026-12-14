package io.rsocket.kotlin.frame;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import io.rsocket.kotlin.frame.io.FlagsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FrameType.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0080\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000ej\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lio/rsocket/kotlin/frame/FrameType;", "", "", "encodedType", "flags", "<init>", "(Ljava/lang/String;III)V", "I", "getEncodedType", "()I", "", "hasInitialRequest", "Z", "getHasInitialRequest", "()Z", "isRequestType", "isFragmentable", "canHaveMetadata", "getCanHaveMetadata", "canHaveData", "getCanHaveData", "Companion", "Reserved", "Setup", "Lease", "KeepAlive", "MetadataPush", "RequestFnF", "RequestResponse", "RequestStream", "RequestChannel", "RequestN", "Cancel", "Payload", "Error", "Resume", "ResumeOk", "Extension", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum FrameType {
    Reserved(0, 0, 2, null),
    Setup(1, 24),
    Lease(2, 8),
    KeepAlive(3, 16),
    MetadataPush(12, 8),
    RequestFnF(5, 30),
    RequestResponse(4, 30),
    RequestStream(6, 31),
    RequestChannel(7, 31),
    RequestN(8, 0, 2, null),
    Cancel(9, 0, 2, null),
    Payload(10, 28),
    Error(11, 16),
    Resume(13, 0, 2, null),
    ResumeOk(14, 0, 2, null),
    Extension(63, 24);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final FrameType[] encodedTypes;
    private final boolean canHaveData;
    private final boolean canHaveMetadata;
    private final int encodedType;
    private final boolean hasInitialRequest;
    private final boolean isFragmentable;
    private final boolean isRequestType;

    /* JADX INFO: compiled from: FrameType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/rsocket/kotlin/frame/FrameType$Companion;", "", "<init>", "()V", "", "Lio/rsocket/kotlin/frame/FrameType;", "encodedTypes", "[Lio/rsocket/kotlin/frame/FrameType;", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        int i2 = 0;
        INSTANCE = new Companion(i2);
        FrameType[] frameTypeArrValues = values();
        ArrayList arrayList = new ArrayList(frameTypeArrValues.length);
        int length = frameTypeArrValues.length;
        for (int iM = 0; iM < length; iM = DefaultGainProvider$$ExternalSyntheticLambda3.m(frameTypeArrValues[iM].encodedType, arrayList, iM, 1)) {
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList);
        encodedTypes = new FrameType[(num != null ? num.intValue() : 0) + 1];
        FrameType[] frameTypeArrValues2 = values();
        int length2 = frameTypeArrValues2.length;
        while (i2 < length2) {
            FrameType frameType = frameTypeArrValues2[i2];
            encodedTypes[frameType.encodedType] = frameType;
            i2++;
        }
    }

    FrameType(int i2, int i3) {
        this.encodedType = i2;
        this.hasInitialRequest = FlagsKt.check(i3, 1);
        this.isRequestType = FlagsKt.check(i3, 2);
        this.isFragmentable = FlagsKt.check(i3, 4);
        this.canHaveMetadata = FlagsKt.check(i3, 8);
        this.canHaveData = FlagsKt.check(i3, 16);
    }

    /* synthetic */ FrameType(int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i4 & 2) != 0 ? 0 : i3);
    }

    public final boolean getCanHaveData() {
        return this.canHaveData;
    }

    public final boolean getCanHaveMetadata() {
        return this.canHaveMetadata;
    }

    public final int getEncodedType() {
        return this.encodedType;
    }

    public final boolean getHasInitialRequest() {
        return this.hasInitialRequest;
    }

    /* JADX INFO: renamed from: isFragmentable, reason: from getter */
    public final boolean getIsFragmentable() {
        return this.isFragmentable;
    }

    /* JADX INFO: renamed from: isRequestType, reason: from getter */
    public final boolean getIsRequestType() {
        return this.isRequestType;
    }
}
