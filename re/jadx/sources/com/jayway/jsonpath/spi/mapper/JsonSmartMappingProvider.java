package com.jayway.jsonpath.spi.mapper;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.spi.json.JsonProvider;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.concurrent.Callable;
import net.minidev.json.JSONValue;
import net.minidev.json.writer.JsonReader;
import net.minidev.json.writer.JsonReaderI;

/* JADX INFO: loaded from: classes16.dex */
public class JsonSmartMappingProvider implements MappingProvider {
    private static JsonReader DEFAULT;
    public final AnonymousClass1 factory = new AnonymousClass1(DEFAULT);

    /* JADX INFO: renamed from: com.jayway.jsonpath.spi.mapper.JsonSmartMappingProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements Callable<JsonReader> {
        public final /* synthetic */ JsonReader val$jsonReader;

        public AnonymousClass1(JsonReader jsonReader) {
            this.val$jsonReader = jsonReader;
        }

        @Override // java.util.concurrent.Callable
        public final JsonReader call() throws Exception {
            return this.val$jsonReader;
        }
    }

    public static class BigDecimalReader extends JsonReaderI<BigDecimal> {
        public BigDecimalReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final BigDecimal convert(Object obj) {
            if (obj == null) {
                return null;
            }
            return new BigDecimal(obj.toString());
        }
    }

    public static class BigIntegerReader extends JsonReaderI<BigInteger> {
        public BigIntegerReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final BigInteger convert(Object obj) {
            if (obj == null) {
                return null;
            }
            return new BigInteger(obj.toString());
        }
    }

    public static class BooleanReader extends JsonReaderI<Boolean> {
        public BooleanReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final Boolean convert(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Boolean.class.isAssignableFrom(obj.getClass())) {
                return (Boolean) obj;
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Boolean.class.getName());
        }
    }

    public static class DateReader extends JsonReaderI<Date> {
        public DateReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final Date convert(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Date.class.isAssignableFrom(obj.getClass())) {
                return (Date) obj;
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return new Date(((Long) obj).longValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                try {
                    return DateFormat.getInstance().parse(obj.toString());
                } catch (ParseException e2) {
                    throw new MappingException(e2);
                }
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Date.class.getName());
        }
    }

    public static class DoubleReader extends JsonReaderI<Double> {
        public DoubleReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final Double convert(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return (Double) obj;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((Integer) obj).doubleValue());
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((Long) obj).doubleValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((BigDecimal) obj).doubleValue());
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(((Float) obj).doubleValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Double.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Double.class.getName());
        }
    }

    public static class FloatReader extends JsonReaderI<Float> {
        public FloatReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final Float convert(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return (Float) obj;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((Integer) obj).floatValue());
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((Long) obj).floatValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((BigDecimal) obj).floatValue());
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(((Double) obj).floatValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Float.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Float.class.getName());
        }
    }

    public static class IntegerReader extends JsonReaderI<Integer> {
        public IntegerReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final Integer convert(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return (Integer) obj;
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((Long) obj).intValue());
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((Double) obj).intValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((BigDecimal) obj).intValue());
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(((Float) obj).intValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Integer.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Integer.class.getName());
        }
    }

    public static class LongReader extends JsonReaderI<Long> {
        public LongReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final Long convert(Object obj) {
            if (obj == null) {
                return null;
            }
            if (Long.class.isAssignableFrom(obj.getClass())) {
                return (Long) obj;
            }
            if (Integer.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((Integer) obj).longValue());
            }
            if (Double.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((Double) obj).longValue());
            }
            if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((BigDecimal) obj).longValue());
            }
            if (Float.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(((Float) obj).longValue());
            }
            if (String.class.isAssignableFrom(obj.getClass())) {
                return Long.valueOf(obj.toString());
            }
            throw new MappingException("can not map a " + obj.getClass() + " to " + Long.class.getName());
        }
    }

    public static class StringReader extends JsonReaderI<String> {
        public StringReader() {
            super(null);
        }

        @Override // net.minidev.json.writer.JsonReaderI
        public final String convert(Object obj) {
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }
    }

    static {
        JsonReader jsonReader = new JsonReader();
        DEFAULT = jsonReader;
        jsonReader.registerReader(Long.class, new LongReader());
        DEFAULT.registerReader(Long.TYPE, new LongReader());
        DEFAULT.registerReader(Integer.class, new IntegerReader());
        DEFAULT.registerReader(Integer.TYPE, new IntegerReader());
        DEFAULT.registerReader(Double.class, new DoubleReader());
        DEFAULT.registerReader(Double.TYPE, new DoubleReader());
        DEFAULT.registerReader(Float.class, new FloatReader());
        DEFAULT.registerReader(Float.TYPE, new FloatReader());
        DEFAULT.registerReader(BigDecimal.class, new BigDecimalReader());
        DEFAULT.registerReader(String.class, new StringReader());
        DEFAULT.registerReader(Date.class, new DateReader());
        DEFAULT.registerReader(BigInteger.class, new BigIntegerReader());
        DEFAULT.registerReader(Boolean.TYPE, new BooleanReader());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jayway.jsonpath.spi.mapper.MappingProvider
    public final <T> T map(Object obj, Class<T> cls, Configuration configuration) {
        if (cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        try {
            JsonProvider jsonProvider = configuration.jsonProvider;
            return (jsonProvider.isMap(obj) || jsonProvider.isArray(obj)) ? (T) JSONValue.parse(jsonProvider.toJson(obj), (Class) cls) : this.factory.val$jsonReader.getMapper((Class) cls).convert(obj);
        } catch (Exception e2) {
            throw new MappingException(e2);
        }
    }
}
