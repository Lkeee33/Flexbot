package com.amazon.camel.droid.serializers.readers.model;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class BufferedMessage {
    private List<byte[]> buffers;
    private int totalByteLength;

    public static class BufferedMessageBuilder {
        private List<byte[]> buffers;
        private int totalByteLength;

        public BufferedMessageBuilder buffers(List<byte[]> list) {
            this.buffers = list;
            return this;
        }

        public BufferedMessage build() {
            return new BufferedMessage(this.buffers, this.totalByteLength);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BufferedMessage.BufferedMessageBuilder(buffers=");
            sb.append(this.buffers);
            sb.append(", totalByteLength=");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.totalByteLength, sb);
        }

        public BufferedMessageBuilder totalByteLength(int i2) {
            this.totalByteLength = i2;
            return this;
        }
    }

    public BufferedMessage(List<byte[]> list, int i2) {
        this.buffers = list;
        this.totalByteLength = i2;
    }

    public static BufferedMessageBuilder builder() {
        return new BufferedMessageBuilder();
    }

    public List<byte[]> getBuffers() {
        return this.buffers;
    }

    public int getTotalByteLength() {
        return this.totalByteLength;
    }
}
