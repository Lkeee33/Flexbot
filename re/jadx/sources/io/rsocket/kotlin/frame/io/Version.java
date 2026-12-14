package io.rsocket.kotlin.frame.io;

import kotlin.Metadata;

/* JADX INFO: compiled from: Version.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Version {
    public static final Companion Companion = new Companion(0);
    private static final Version Current = new Version(1, 0);
    public final int major;
    public final int minor;

    /* JADX INFO: compiled from: Version.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/rsocket/kotlin/frame/io/Version$Companion;", "", "<init>", "()V", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Version(int i2, int i3) {
        this.major = i2;
        this.minor = i3;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Version) && getIntValue() == ((Version) obj).getIntValue();
    }

    public final int getIntValue() {
        return (this.minor & 65535) | (this.major << 16);
    }

    public final int hashCode() {
        return getIntValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.major);
        sb.append('.');
        sb.append(this.minor);
        return sb.toString();
    }
}
