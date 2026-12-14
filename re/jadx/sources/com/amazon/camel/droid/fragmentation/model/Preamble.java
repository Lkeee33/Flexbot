package com.amazon.camel.droid.fragmentation.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class Preamble {
    private int messageId;
    private PayloadType payloadType;

    public static class PreambleBuilder {
        private int messageId;
        private PayloadType payloadType;

        public Preamble build() {
            return new Preamble(this.messageId, this.payloadType);
        }

        public PreambleBuilder messageId(int i2) {
            this.messageId = i2;
            return this;
        }

        public PreambleBuilder payloadType(PayloadType payloadType) {
            this.payloadType = payloadType;
            return this;
        }

        public String toString() {
            return "Preamble.PreambleBuilder(messageId=" + this.messageId + ", payloadType=" + this.payloadType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public Preamble(int i2, PayloadType payloadType) {
        this.messageId = i2;
        this.payloadType = payloadType;
    }

    public static PreambleBuilder builder() {
        return new PreambleBuilder();
    }

    public int getMessageId() {
        return this.messageId;
    }

    public PayloadType getPayloadType() {
        return this.payloadType;
    }
}
