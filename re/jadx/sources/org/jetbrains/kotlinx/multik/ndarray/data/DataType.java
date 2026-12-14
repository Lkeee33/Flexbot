package org.jetbrains.kotlinx.multik.ndarray.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble;
import org.jetbrains.kotlinx.multik.ndarray.complex.ComplexFloat;

/* JADX INFO: compiled from: DataType.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0019\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/data/DataType;", "", "nativeCode", "", "itemSize", "clazz", "Lkotlin/reflect/KClass;", "", "(Ljava/lang/String;IIILkotlin/reflect/KClass;)V", "getClazz", "()Lkotlin/reflect/KClass;", "getItemSize", "()I", "getNativeCode", "isComplex", "", "isNumber", "toString", "", "ByteDataType", "ShortDataType", "IntDataType", "LongDataType", "FloatDataType", "DoubleDataType", "ComplexFloatDataType", "ComplexDoubleDataType", "Companion", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum DataType {
    ByteDataType(1, 1, Reflection.getOrCreateKotlinClass(Byte.TYPE)),
    ShortDataType(2, 2, Reflection.getOrCreateKotlinClass(Short.TYPE)),
    IntDataType(3, 4, Reflection.getOrCreateKotlinClass(Integer.TYPE)),
    LongDataType(4, 8, Reflection.getOrCreateKotlinClass(Long.TYPE)),
    FloatDataType(5, 4, Reflection.getOrCreateKotlinClass(Float.TYPE)),
    DoubleDataType(6, 8, Reflection.getOrCreateKotlinClass(Double.TYPE)),
    ComplexFloatDataType(7, 8, Reflection.getOrCreateKotlinClass(ComplexFloat.class)),
    ComplexDoubleDataType(8, 16, Reflection.getOrCreateKotlinClass(ComplexDouble.class));

    private final KClass<? extends Object> clazz;
    private final int itemSize;
    private final int nativeCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: DataType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/data/DataType$Companion;", "", "<init>", "()V", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    DataType(int i2, int i3, KClass kClass) {
        this.nativeCode = i2;
        this.itemSize = i3;
        this.clazz = kClass;
    }

    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    public final KClass<? extends Object> getClazz() {
        return this.clazz;
    }

    public final int getItemSize() {
        return this.itemSize;
    }

    public final int getNativeCode() {
        return this.nativeCode;
    }

    public final boolean isComplex() {
        return !isNumber();
    }

    public final boolean isNumber() {
        switch (this.nativeCode) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DataType(nativeCode=" + this.nativeCode + ", itemSize=" + this.itemSize + ", class=" + this.clazz + ')';
    }
}
