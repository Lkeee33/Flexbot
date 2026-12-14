package com.amplifyframework.ui.liveness.media;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoCodec.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/ui/liveness/media/VideoCodec;", "", "VP8", "VP9", "H264", "Lcom/amplifyframework/ui/liveness/media/VideoCodec$H264;", "Lcom/amplifyframework/ui/liveness/media/VideoCodec$VP8;", "Lcom/amplifyframework/ui/liveness/media/VideoCodec$VP9;", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VideoCodec {

    /* JADX INFO: compiled from: VideoCodec.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amplifyframework/ui/liveness/media/VideoCodec$H264;", "Lcom/amplifyframework/ui/liveness/media/VideoCodec;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class H264 implements VideoCodec {
        public static final int $stable = 0;
        public static final H264 INSTANCE = new H264();

        private H264() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof H264);
        }

        public int hashCode() {
            return 850839337;
        }

        public String toString() {
            return "H264";
        }
    }

    /* JADX INFO: compiled from: VideoCodec.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amplifyframework/ui/liveness/media/VideoCodec$VP8;", "Lcom/amplifyframework/ui/liveness/media/VideoCodec;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VP8 implements VideoCodec {
        public static final int $stable = 0;
        public static final VP8 INSTANCE = new VP8();

        private VP8() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof VP8);
        }

        public int hashCode() {
            return -1635107171;
        }

        public String toString() {
            return "VP8";
        }
    }

    /* JADX INFO: compiled from: VideoCodec.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amplifyframework/ui/liveness/media/VideoCodec$VP9;", "Lcom/amplifyframework/ui/liveness/media/VideoCodec;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VP9 implements VideoCodec {
        public static final int $stable = 0;
        public static final VP9 INSTANCE = new VP9();

        private VP9() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof VP9);
        }

        public int hashCode() {
            return -1635107170;
        }

        public String toString() {
            return "VP9";
        }
    }
}
