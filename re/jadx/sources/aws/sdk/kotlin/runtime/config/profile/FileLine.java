package aws.sdk.kotlin.runtime.config.profile;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLine.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class FileLine {
    public final String content;
    public final int lineNumber;

    public FileLine(int i2, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.lineNumber = i2;
        this.content = content;
    }

    public static FileLine copy$default(FileLine fileLine, int i2, String content, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = fileLine.lineNumber;
        }
        if ((i3 & 2) != 0) {
            content = fileLine.content;
        }
        fileLine.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return new FileLine(i2, content);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileLine)) {
            return false;
        }
        FileLine fileLine = (FileLine) obj;
        return this.lineNumber == fileLine.lineNumber && Intrinsics.areEqual(this.content, fileLine.content);
    }

    public final int hashCode() {
        return this.content.hashCode() + (Integer.hashCode(this.lineNumber) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileLine(lineNumber=");
        sb.append(this.lineNumber);
        sb.append(", content=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.content, sb);
    }
}
