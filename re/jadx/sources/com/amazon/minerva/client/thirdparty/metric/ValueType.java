package com.amazon.minerva.client.thirdparty.metric;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import java.util.Objects;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'STRING' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes26.dex */
public abstract class ValueType {
    private static final /* synthetic */ ValueType[] $VALUES;
    public static final ValueType AGGREGATED_FLOAT;
    public static final ValueType AGGREGATED_INTEGER;
    public static final ValueType BOOLEAN;
    public static final ValueType FLOAT;
    public static final ValueType INTEGER;
    public static final ValueType STRING;
    public static final ValueType SYMBOL;
    public static final ValueType TIMESTAMP;
    private final Class<?> clazz;

    static {
        ValueType valueType = new ValueType("BOOLEAN", 0, Boolean.class) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.1
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                return 1;
            }

            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                return Boolean.toString(((Boolean) t2).booleanValue());
            }
        };
        BOOLEAN = valueType;
        ValueType valueType2 = new ValueType("INTEGER", 1, Long.class) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.2
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                return 8;
            }

            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                return Long.toString(((Long) t2).longValue());
            }
        };
        INTEGER = valueType2;
        ValueType valueType3 = new ValueType("FLOAT", 2, Double.class) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.3
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                return 8;
            }

            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                return Double.toString(((Double) t2).doubleValue());
            }
        };
        FLOAT = valueType3;
        ValueType valueType4 = new ValueType(CognitoServiceConstants.CHLG_RESP_TIMESTAMP, 3, Timestamp.class) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.4
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                return 8;
            }

            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                Timestamp timestamp = (Timestamp) t2;
                return timestamp.getEpochMillis() + "_" + timestamp.getTimeZoneOffset();
            }
        };
        TIMESTAMP = valueType4;
        Class<String> cls = String.class;
        ValueType valueType5 = new ValueType("STRING", 4, cls) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((String) t2).length();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((String) t2).isEmpty();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                return (String) t2;
            }
        };
        STRING = valueType5;
        ValueType valueType6 = new ValueType("SYMBOL", 5, cls) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((String) t2).length();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((String) t2).isEmpty();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                return (String) t2;
            }
        };
        SYMBOL = valueType6;
        ValueType valueType7 = new ValueType("AGGREGATED_INTEGER", 6, AggregatedLong.class) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((AggregatedLong) t2).getSizeInBytes();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((AggregatedLong) t2).isEmpty();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((AggregatedLong) t2).toString();
            }
        };
        AGGREGATED_INTEGER = valueType7;
        ValueType valueType8 = new ValueType("AGGREGATED_FLOAT", 7, AggregatedDouble.class) { // from class: com.amazon.minerva.client.thirdparty.metric.ValueType.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> int getSizeInBytes(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((AggregatedDouble) t2).getSizeInBytes();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> boolean isEmpty(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((AggregatedDouble) t2).isEmpty();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.amazon.minerva.client.thirdparty.metric.ValueType
            public <T> String toString(T t2) {
                Objects.requireNonNull(t2, "value can not be null.");
                return ((AggregatedDouble) t2).toString();
            }
        };
        AGGREGATED_FLOAT = valueType8;
        $VALUES = new ValueType[]{valueType, valueType2, valueType3, valueType4, valueType5, valueType6, valueType7, valueType8};
    }

    private ValueType(String str, int i2, Class cls) {
        super(str, i2);
        this.clazz = cls;
    }

    public static ValueType fromInt(int i2) {
        if (i2 < 0 || i2 > values().length) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "invalid index: "));
        }
        return values()[i2];
    }

    public static ValueType valueOf(String str) {
        return (ValueType) Enum.valueOf(ValueType.class, str);
    }

    public static ValueType[] values() {
        return (ValueType[]) $VALUES.clone();
    }

    public Class<?> getCompatibleClass() {
        return this.clazz;
    }

    public abstract <T> int getSizeInBytes(T t2);

    public abstract <T> boolean isEmpty(T t2);

    public <T> TypedValue<T> of(T t2) {
        return new TypedValue<>(this, t2);
    }

    public abstract <T> String toString(T t2);
}
