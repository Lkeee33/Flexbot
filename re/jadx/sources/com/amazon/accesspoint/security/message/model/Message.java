package com.amazon.accesspoint.security.message.model;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.accesspoint.security.message.MessageType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;

/* JADX INFO: loaded from: classes22.dex */
public class Message {

    @JsonProperty("d")
    private final byte[] payload;

    @JsonProperty("c")
    private final int senderTimestampInSecondsSinceEpoch;

    @JsonProperty("a")
    private final MessageType type;

    @JsonProperty("b")
    private final int version;

    public static class MessageBuilder {
        private byte[] payload;
        private int senderTimestampInSecondsSinceEpoch;
        private MessageType type;
        private int version;

        public Message build() {
            return new Message(this.type, this.version, this.senderTimestampInSecondsSinceEpoch, this.payload);
        }

        public MessageBuilder payload(byte[] bArr) {
            this.payload = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
            return this;
        }

        @JsonProperty("c")
        public MessageBuilder senderTimestampInSecondsSinceEpoch(@JsonProperty("c") int i2) {
            this.senderTimestampInSecondsSinceEpoch = i2;
            return this;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.type);
            int i2 = this.version;
            int i3 = this.senderTimestampInSecondsSinceEpoch;
            String string = Arrays.toString(this.payload);
            StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "Message.MessageBuilder(type=", strValueOf, ", version=", ", senderTimestampInSecondsSinceEpoch=");
            sbM.append(i3);
            sbM.append(", payload=");
            sbM.append(string);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }

        @JsonProperty("a")
        public MessageBuilder type(@JsonProperty("a") MessageType messageType) {
            if (messageType == null) {
                throw new NullPointerException("type is marked non-null but is null");
            }
            this.type = messageType;
            return this;
        }

        @JsonProperty("b")
        public MessageBuilder version(@JsonProperty("b") int i2) {
            this.version = i2;
            return this;
        }
    }

    public Message(@JsonProperty("a") MessageType messageType, @JsonProperty("b") int i2, @JsonProperty("c") int i3, @JsonProperty("d") byte[] bArr) {
        if (messageType == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        if (bArr == null) {
            throw new NullPointerException("payload is marked non-null but is null");
        }
        this.type = messageType;
        this.version = i2;
        this.senderTimestampInSecondsSinceEpoch = i3;
        this.payload = bArr;
    }

    public static MessageBuilder builder() {
        return new MessageBuilder();
    }

    public byte[] getPayload() {
        byte[] bArr = this.payload;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    @JsonProperty("c")
    public int getSenderTimestampInSecondsSinceEpoch() {
        return this.senderTimestampInSecondsSinceEpoch;
    }

    @JsonProperty("a")
    public MessageType getType() {
        return this.type;
    }

    @JsonProperty("b")
    public int getVersion() {
        return this.version;
    }
}
