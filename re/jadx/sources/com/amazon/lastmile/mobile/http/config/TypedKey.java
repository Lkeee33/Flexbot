package com.amazon.lastmile.mobile.http.config;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: TypedKey.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0006HÂ\u0003J#\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/lastmile/mobile/http/config/TypedKey;", ExifInterface.GPS_DIRECTION_TRUE, "", "name", "", "type", "Lkotlin/reflect/KType;", "<init>", "(Ljava/lang/String;Lkotlin/reflect/KType;)V", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TypedKey<T> {
    private final String name;
    private final KType type;

    public TypedKey(String name, KType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.name = name;
        this.type = type;
        if (name.length() <= 0) {
            throw new IllegalArgumentException("Name can't be empty");
        }
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final KType getType() {
        return this.type;
    }

    public static /* synthetic */ TypedKey copy$default(TypedKey typedKey, String str, KType kType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = typedKey.name;
        }
        if ((i2 & 2) != 0) {
            kType = typedKey.type;
        }
        return typedKey.copy(str, kType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final TypedKey<T> copy(String name, KType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new TypedKey<>(name, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypedKey)) {
            return false;
        }
        TypedKey typedKey = (TypedKey) other;
        return Intrinsics.areEqual(this.name, typedKey.name) && Intrinsics.areEqual(this.type, typedKey.type);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "TypedKey(name=" + this.name + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
