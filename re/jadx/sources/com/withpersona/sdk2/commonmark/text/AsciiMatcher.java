package com.withpersona.sdk2.commonmark.text;

import java.util.BitSet;

/* JADX INFO: loaded from: classes19.dex */
public final class AsciiMatcher {
    public final BitSet set;

    public static class Builder {
        public final BitSet set;

        public Builder(BitSet bitSet) {
            this.set = bitSet;
        }

        public final void c(char c2) {
            if (c2 > 127) {
                throw new IllegalArgumentException("Can only match ASCII characters");
            }
            this.set.set(c2);
        }

        public final void range(char c2, char c3) {
            while (c2 <= c3) {
                c(c2);
                c2 = (char) (c2 + 1);
            }
        }
    }

    public AsciiMatcher(Builder builder) {
        this.set = builder.set;
    }

    public static Builder builder() {
        return new Builder(new BitSet());
    }

    public static Builder builder(AsciiMatcher asciiMatcher) {
        return new Builder((BitSet) asciiMatcher.set.clone());
    }

    public final Builder newBuilder() {
        return new Builder((BitSet) this.set.clone());
    }
}
