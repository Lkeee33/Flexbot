package aws.smithy.kotlin.runtime.serde;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkSerializable.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SdkSerializableLambda<T> implements SdkSerializable {
    public final T input;
    public final Function2<Serializer, T, Unit> serializeFn;

    /* JADX WARN: Multi-variable type inference failed */
    public SdkSerializableLambda(T t2, Function2<? super Serializer, ? super T, Unit> serializeFn) {
        Intrinsics.checkNotNullParameter(serializeFn, "serializeFn");
        this.input = t2;
        this.serializeFn = serializeFn;
    }

    public static SdkSerializableLambda copy$default(SdkSerializableLambda sdkSerializableLambda, Object obj, Function2 serializeFn, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = sdkSerializableLambda.input;
        }
        if ((i2 & 2) != 0) {
            serializeFn = sdkSerializableLambda.serializeFn;
        }
        sdkSerializableLambda.getClass();
        Intrinsics.checkNotNullParameter(serializeFn, "serializeFn");
        return new SdkSerializableLambda(obj, serializeFn);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkSerializableLambda)) {
            return false;
        }
        SdkSerializableLambda sdkSerializableLambda = (SdkSerializableLambda) obj;
        return Intrinsics.areEqual(this.input, sdkSerializableLambda.input) && Intrinsics.areEqual(this.serializeFn, sdkSerializableLambda.serializeFn);
    }

    public final int hashCode() {
        T t2 = this.input;
        return this.serializeFn.hashCode() + ((t2 == null ? 0 : t2.hashCode()) * 31);
    }

    @Override // aws.smithy.kotlin.runtime.serde.SdkSerializable
    public final void serialize(Serializer serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.serializeFn.invoke(serializer, this.input);
    }

    public final String toString() {
        return "SdkSerializableLambda(input=" + this.input + ", serializeFn=" + this.serializeFn + ')';
    }
}
