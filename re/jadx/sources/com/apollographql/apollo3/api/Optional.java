package com.apollographql.apollo3.api;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Optional.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u0005*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0006\u0005\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apollographql/apollo3/api/Optional;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "<init>", "()V", "Companion", "Absent", "Present", "Lcom/apollographql/apollo3/api/Optional$Absent;", "Lcom/apollographql/apollo3/api/Optional$Present;", "apollo-api"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Optional<V> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: Optional.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apollographql/apollo3/api/Optional$Absent;", "Lcom/apollographql/apollo3/api/Optional;", "", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Absent extends Optional {
        public static final Absent INSTANCE = new Absent();

        private Absent() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Optional.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apollographql/apollo3/api/Optional$Companion;", "", "<init>", "()V", "apollo-api"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: Optional.kt */
    public static final class Present<V> extends Optional<V> {
        public final V value;

        public Present(V v2) {
            super(0);
            this.value = v2;
        }

        public static Present copy$default(Present present, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = present.value;
            }
            present.getClass();
            return new Present(obj);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Present) && Intrinsics.areEqual(this.value, ((Present) obj).value);
        }

        public final int hashCode() {
            V v2 = this.value;
            if (v2 == null) {
                return 0;
            }
            return v2.hashCode();
        }

        public final String toString() {
            return MinervaWrapper$$ExternalSyntheticLambda4.m(new StringBuilder("Present(value="), this.value, ')');
        }
    }

    private Optional() {
    }

    public /* synthetic */ Optional(int i2) {
        this();
    }

    @JvmStatic
    public static final <V> Optional<V> absent() {
        INSTANCE.getClass();
        return Absent.INSTANCE;
    }

    @JvmStatic
    public static final <V> Optional<V> present(V v2) {
        INSTANCE.getClass();
        return new Present(v2);
    }

    @JvmStatic
    public static final <V> Optional<V> presentIfNotNull(V v2) {
        INSTANCE.getClass();
        return v2 == null ? Absent.INSTANCE : new Present(v2);
    }
}
