package software.amazon.awssdk.thirdparty.jackson.core;

import java.io.Serializable;

/* JADX INFO: loaded from: classes21.dex */
public final class StreamWriteConstraints implements Serializable {
    private static StreamWriteConstraints DEFAULT = new StreamWriteConstraints();
    public static final int DEFAULT_MAX_DEPTH = 1000;
    private static final long serialVersionUID = 1;

    public static final class Builder {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StreamWriteConstraints defaults() {
        return DEFAULT;
    }

    public static void overrideDefaultStreamWriteConstraints(StreamWriteConstraints streamWriteConstraints) {
        if (streamWriteConstraints == null) {
            DEFAULT = new StreamWriteConstraints();
        } else {
            DEFAULT = streamWriteConstraints;
        }
    }
}
