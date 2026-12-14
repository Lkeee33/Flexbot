package com.amazon.camel.droid.fragmentation.model;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes23.dex */
public class PayloadHeader {
    private Integer messageByteLength;
    private Preamble preamble;

    public static class PayloadHeaderBuilder {
        private Integer messageByteLength;
        private Preamble preamble;

        public PayloadHeader build() {
            return new PayloadHeader(this.preamble, this.messageByteLength);
        }

        public PayloadHeaderBuilder messageByteLength(Integer num) {
            this.messageByteLength = num;
            return this;
        }

        public PayloadHeaderBuilder preamble(Preamble preamble) {
            if (preamble == null) {
                throw new NullPointerException("preamble is marked non-null but is null");
            }
            this.preamble = preamble;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PayloadHeader.PayloadHeaderBuilder(preamble=");
            sb.append(this.preamble);
            sb.append(", messageByteLength=");
            return Transition$$ExternalSyntheticLambda2.m(sb, this.messageByteLength, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public PayloadHeader(Preamble preamble, Integer num) {
        if (preamble == null) {
            throw new NullPointerException("preamble is marked non-null but is null");
        }
        this.preamble = preamble;
        this.messageByteLength = num;
    }

    public static PayloadHeaderBuilder builder() {
        return new PayloadHeaderBuilder();
    }

    public Integer getMessageByteLength() {
        return this.messageByteLength;
    }

    public Preamble getPreamble() {
        return this.preamble;
    }

    public void setMessageByteLength(Integer num) {
        this.messageByteLength = num;
    }

    public void setPreamble(Preamble preamble) {
        if (preamble == null) {
            throw new NullPointerException("preamble is marked non-null but is null");
        }
        this.preamble = preamble;
    }
}
