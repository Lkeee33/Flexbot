package com.google.firebase.encoders.proto;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes14.dex */
public final class AtProtobuf {
    public final Protobuf.IntEncoding intEncoding = Protobuf.IntEncoding.DEFAULT;
    public int tag;

    public static final class ProtobufImpl implements Protobuf {
        public final Protobuf.IntEncoding intEncoding;
        public final int tag;

        public ProtobufImpl(int i2, Protobuf.IntEncoding intEncoding) {
            this.tag = i2;
            this.intEncoding = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public final Class<? extends Annotation> annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            ProtobufImpl protobufImpl = (ProtobufImpl) ((Protobuf) obj);
            return this.tag == protobufImpl.tag && this.intEncoding.equals(protobufImpl.intEncoding);
        }

        @Override // java.lang.annotation.Annotation
        public final int hashCode() {
            return (14552422 ^ this.tag) + (this.intEncoding.hashCode() ^ 2041407134);
        }

        @Override // java.lang.annotation.Annotation
        public final String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.tag + "intEncoding=" + this.intEncoding + ')';
        }
    }

    public static AtProtobuf builder() {
        return new AtProtobuf();
    }
}
