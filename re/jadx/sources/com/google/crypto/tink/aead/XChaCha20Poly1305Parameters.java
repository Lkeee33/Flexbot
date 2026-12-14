package com.google.crypto.tink.aead;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public final class XChaCha20Poly1305Parameters extends AeadParameters {
    public final Variant variant;

    public static final class Variant {
        public final String name;
        public static final Variant TINK = new Variant("TINK");
        public static final Variant CRUNCHY = new Variant("CRUNCHY");
        public static final Variant NO_PREFIX = new Variant("NO_PREFIX");

        public Variant(String str) {
            this.name = str;
        }

        public final String toString() {
            return this.name;
        }
    }

    public XChaCha20Poly1305Parameters(Variant variant) {
        this.variant = variant;
    }

    public static XChaCha20Poly1305Parameters create() {
        return new XChaCha20Poly1305Parameters(Variant.NO_PREFIX);
    }

    public static XChaCha20Poly1305Parameters create(Variant variant) {
        return new XChaCha20Poly1305Parameters(variant);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof XChaCha20Poly1305Parameters) && ((XChaCha20Poly1305Parameters) obj).variant == this.variant;
    }

    public final int hashCode() {
        return Objects.hashCode(this.variant);
    }

    public final String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.variant + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
