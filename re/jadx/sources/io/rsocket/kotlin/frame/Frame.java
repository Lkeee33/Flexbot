package io.rsocket.kotlin.frame;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.rsocket.kotlin.frame.io.DumpKt;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Frame.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lio/rsocket/kotlin/frame/Frame;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "<init>", "()V", "Lio/rsocket/kotlin/frame/CancelFrame;", "Lio/rsocket/kotlin/frame/ErrorFrame;", "Lio/rsocket/kotlin/frame/ExtensionFrame;", "Lio/rsocket/kotlin/frame/KeepAliveFrame;", "Lio/rsocket/kotlin/frame/LeaseFrame;", "Lio/rsocket/kotlin/frame/MetadataPushFrame;", "Lio/rsocket/kotlin/frame/RequestFrame;", "Lio/rsocket/kotlin/frame/RequestNFrame;", "Lio/rsocket/kotlin/frame/ResumeFrame;", "Lio/rsocket/kotlin/frame/ResumeOkFrame;", "Lio/rsocket/kotlin/frame/SetupFrame;", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class Frame implements Closeable {
    private Frame() {
    }

    public /* synthetic */ Frame(int i2) {
        this();
    }

    public static void appendFlag(char c2, StringBuilder sb, boolean z2) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        sb.append(c2);
        sb.append(z2 ? 1 : 0);
    }

    public abstract void appendFlags(StringBuilder sb);

    public abstract void appendSelf(StringBuilder sb);

    public final String dump$rsocket_core(long j2) {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("\n");
        sbM.append(getType());
        sbM.append(" frame -> Stream Id: ");
        sbM.append(getStreamId());
        sbM.append(" Length: ");
        sbM.append(j2);
        sbM.append("\nFlags: 0b");
        sbM.append(DumpKt.toBinaryString(getFlags()));
        sbM.append(" (");
        Intrinsics.checkNotNullExpressionValue(sbM, "");
        appendFlags(sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        appendSelf(sbM);
        String string = sbM.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public abstract int getFlags();

    public abstract int getStreamId();

    public abstract FrameType getType();

    public abstract void writeSelf(BytePacketBuilder bytePacketBuilder);
}
