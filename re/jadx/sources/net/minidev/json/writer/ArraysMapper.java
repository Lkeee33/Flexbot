package net.minidev.json.writer;

import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes20.dex */
public class ArraysMapper<T> extends JsonReaderI<T> {
    public static JsonReaderI<int[]> MAPPER_PRIM_INT = new AnonymousClass1(null);
    public static JsonReaderI<Integer[]> MAPPER_INT = new AnonymousClass2(null);
    public static JsonReaderI<short[]> MAPPER_PRIM_SHORT = new AnonymousClass3(null);
    public static JsonReaderI<Short[]> MAPPER_SHORT = new AnonymousClass4(null);
    public static JsonReaderI<byte[]> MAPPER_PRIM_BYTE = new AnonymousClass5(null);
    public static JsonReaderI<Byte[]> MAPPER_BYTE = new AnonymousClass6(null);
    public static JsonReaderI<char[]> MAPPER_PRIM_CHAR = new AnonymousClass7(null);
    public static JsonReaderI<Character[]> MAPPER_CHAR = new AnonymousClass8(null);
    public static JsonReaderI<long[]> MAPPER_PRIM_LONG = new AnonymousClass9(null);
    public static JsonReaderI<Long[]> MAPPER_LONG = new AnonymousClass10(null);
    public static JsonReaderI<float[]> MAPPER_PRIM_FLOAT = new AnonymousClass11(null);
    public static JsonReaderI<Float[]> MAPPER_FLOAT = new AnonymousClass12(null);
    public static JsonReaderI<double[]> MAPPER_PRIM_DOUBLE = new AnonymousClass13(null);
    public static JsonReaderI<Double[]> MAPPER_DOUBLE = new AnonymousClass14(null);
    public static JsonReaderI<boolean[]> MAPPER_PRIM_BOOL = new AnonymousClass15(null);
    public static JsonReaderI<Boolean[]> MAPPER_BOOL = new AnonymousClass16(null);

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$1, reason: invalid class name */
    public class AnonymousClass1 extends ArraysMapper<int[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            int[] iArr = new int[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                iArr[i2] = ((Number) it.next()).intValue();
                i2++;
            }
            return iArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$10, reason: invalid class name */
    public class AnonymousClass10 extends ArraysMapper<Long[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Long[] lArr = new Long[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        lArr[i2] = (Long) obj2;
                    } else {
                        lArr[i2] = Long.valueOf(((Number) obj2).longValue());
                    }
                    i2++;
                }
            }
            return lArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$11, reason: invalid class name */
    public class AnonymousClass11 extends ArraysMapper<float[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            float[] fArr = new float[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                fArr[i2] = ((Number) it.next()).floatValue();
                i2++;
            }
            return fArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$12, reason: invalid class name */
    public class AnonymousClass12 extends ArraysMapper<Float[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Float[] fArr = new Float[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        fArr[i2] = (Float) obj2;
                    } else {
                        fArr[i2] = Float.valueOf(((Number) obj2).floatValue());
                    }
                    i2++;
                }
            }
            return fArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$13, reason: invalid class name */
    public class AnonymousClass13 extends ArraysMapper<double[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            double[] dArr = new double[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                dArr[i2] = ((Number) it.next()).doubleValue();
                i2++;
            }
            return dArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$14, reason: invalid class name */
    public class AnonymousClass14 extends ArraysMapper<Double[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Double[] dArr = new Double[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Double) {
                        dArr[i2] = (Double) obj2;
                    } else {
                        dArr[i2] = Double.valueOf(((Number) obj2).doubleValue());
                    }
                    i2++;
                }
            }
            return dArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$15, reason: invalid class name */
    public class AnonymousClass15 extends ArraysMapper<boolean[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            boolean[] zArr = new boolean[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                zArr[i2] = ((Boolean) it.next()).booleanValue();
                i2++;
            }
            return zArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$16, reason: invalid class name */
    public class AnonymousClass16 extends ArraysMapper<Boolean[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Boolean[] boolArr = new Boolean[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Boolean) {
                        boolArr[i2] = (Boolean) obj2;
                    } else {
                        if (!(obj2 instanceof Number)) {
                            throw new RuntimeException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(obj2, "can not convert ", " toBoolean"));
                        }
                        boolArr[i2] = Boolean.valueOf(((Number) obj2).intValue() != 0);
                    }
                    i2++;
                }
            }
            return boolArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$2, reason: invalid class name */
    public class AnonymousClass2 extends ArraysMapper<Integer[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Integer[] numArr = new Integer[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Integer) {
                        numArr[i2] = (Integer) obj2;
                    } else {
                        numArr[i2] = Integer.valueOf(((Number) obj2).intValue());
                    }
                    i2++;
                }
            }
            return numArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$3, reason: invalid class name */
    public class AnonymousClass3 extends ArraysMapper<short[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            short[] sArr = new short[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                sArr[i2] = ((Number) it.next()).shortValue();
                i2++;
            }
            return sArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$4, reason: invalid class name */
    public class AnonymousClass4 extends ArraysMapper<Short[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Short[] shArr = new Short[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Short) {
                        shArr[i2] = (Short) obj2;
                    } else {
                        shArr[i2] = Short.valueOf(((Number) obj2).shortValue());
                    }
                    i2++;
                }
            }
            return shArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$5, reason: invalid class name */
    public class AnonymousClass5 extends ArraysMapper<byte[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            byte[] bArr = new byte[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                bArr[i2] = ((Number) it.next()).byteValue();
                i2++;
            }
            return bArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$6, reason: invalid class name */
    public class AnonymousClass6 extends ArraysMapper<Byte[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Byte[] bArr = new Byte[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Byte) {
                        bArr[i2] = (Byte) obj2;
                    } else {
                        bArr[i2] = Byte.valueOf(((Number) obj2).byteValue());
                    }
                    i2++;
                }
            }
            return bArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$7, reason: invalid class name */
    public class AnonymousClass7 extends ArraysMapper<char[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            char[] cArr = new char[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                cArr[i2] = it.next().toString().charAt(0);
                i2++;
            }
            return cArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$8, reason: invalid class name */
    public class AnonymousClass8 extends ArraysMapper<Character[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            Character[] chArr = new Character[list.size()];
            int i2 = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    chArr[i2] = Character.valueOf(obj2.toString().charAt(0));
                    i2++;
                }
            }
            return chArr;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.ArraysMapper$9, reason: invalid class name */
    public class AnonymousClass9 extends ArraysMapper<long[]> {
        @Override // net.minidev.json.writer.JsonReaderI
        public final Object convert(Object obj) {
            List list = (List) obj;
            long[] jArr = new long[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                jArr[i2] = ((Number) it.next()).intValue();
                i2++;
            }
            return jArr;
        }
    }

    public static class GenericMapper<T> extends ArraysMapper<T> {
        public final Class<?> componentType;
        public JsonReaderI<?> subMapper;

        public GenericMapper(JsonReader jsonReader, Class<T> cls) {
            super(jsonReader);
            this.componentType = cls.getComponentType();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object[]] */
        @Override // net.minidev.json.writer.JsonReaderI
        public final T convert(Object obj) {
            List list = (List) obj;
            ?? r3 = (T) ((Object[]) Array.newInstance(this.componentType, list.size()));
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                r3[i2] = it.next();
                i2++;
            }
            return r3;
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final JsonReaderI<?> startArray(String str) {
            if (this.subMapper == null) {
                this.subMapper = this.base.getMapper((Class) this.componentType);
            }
            return this.subMapper;
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final JsonReaderI<?> startObject(String str) {
            if (this.subMapper == null) {
                this.subMapper = this.base.getMapper((Class) this.componentType);
            }
            return this.subMapper;
        }
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final void addValue(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }

    @Override // net.minidev.json.writer.JsonReaderI
    public final Object createArray() {
        return new ArrayList();
    }
}
