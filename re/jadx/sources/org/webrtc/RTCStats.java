package org.webrtc;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes21.dex */
public class RTCStats {
    private final String id;
    private final Map<String, Object> members;
    private final long timestampUs;
    private final String type;

    public RTCStats(long j2, String str, String str2, Map<String, Object> map) {
        this.timestampUs = j2;
        this.type = str;
        this.id = str2;
        this.members = map;
    }

    private static void appendValue(StringBuilder sb, Object obj) {
        if (!(obj instanceof Object[])) {
            if (!(obj instanceof String)) {
                sb.append(obj);
                return;
            }
            sb.append('\"');
            sb.append(obj);
            sb.append('\"');
            return;
        }
        Object[] objArr = (Object[]) obj;
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        for (int i2 = 0; i2 < objArr.length; i2++) {
            if (i2 != 0) {
                sb.append(", ");
            }
            appendValue(sb, objArr[i2]);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
    }

    @CalledByNative
    public static RTCStats create(long j2, String str, String str2, Map map) {
        return new RTCStats(j2, str, str2, map);
    }

    public String getId() {
        return this.id;
    }

    public Map<String, Object> getMembers() {
        return this.members;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("{ timestampUs: ");
        sbM.append(this.timestampUs);
        sbM.append(", type: ");
        sbM.append(this.type);
        sbM.append(", id: ");
        sbM.append(this.id);
        for (Map.Entry<String, Object> entry : this.members.entrySet()) {
            sbM.append(", ");
            sbM.append(entry.getKey());
            sbM.append(": ");
            appendValue(sbM, entry.getValue());
        }
        sbM.append(" }");
        return sbM.toString();
    }
}
