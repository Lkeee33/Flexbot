package net.minidev.json.writer;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minidev.asm.BeansAccess;
import net.minidev.json.JSONArray;
import net.minidev.json.JSONAware;
import net.minidev.json.JSONAwareEx;
import net.minidev.json.JSONObject;
import net.minidev.json.JSONUtil;

/* JADX INFO: loaded from: classes20.dex */
public class JsonReader {
    public final DefaultMapper DEFAULT;
    public final DefaultMapperOrdered DEFAULT_ORDERED;
    public final ConcurrentHashMap<Type, JsonReaderI<?>> cache;

    public JsonReader() {
        ConcurrentHashMap<Type, JsonReaderI<?>> concurrentHashMap = new ConcurrentHashMap<>(100);
        this.cache = concurrentHashMap;
        concurrentHashMap.put(Date.class, BeansMapper.MAPPER_DATE);
        concurrentHashMap.put(int[].class, ArraysMapper.MAPPER_PRIM_INT);
        concurrentHashMap.put(Integer[].class, ArraysMapper.MAPPER_INT);
        concurrentHashMap.put(short[].class, ArraysMapper.MAPPER_PRIM_INT);
        concurrentHashMap.put(Short[].class, ArraysMapper.MAPPER_INT);
        concurrentHashMap.put(long[].class, ArraysMapper.MAPPER_PRIM_LONG);
        concurrentHashMap.put(Long[].class, ArraysMapper.MAPPER_LONG);
        concurrentHashMap.put(byte[].class, ArraysMapper.MAPPER_PRIM_BYTE);
        concurrentHashMap.put(Byte[].class, ArraysMapper.MAPPER_BYTE);
        concurrentHashMap.put(char[].class, ArraysMapper.MAPPER_PRIM_CHAR);
        concurrentHashMap.put(Character[].class, ArraysMapper.MAPPER_CHAR);
        concurrentHashMap.put(float[].class, ArraysMapper.MAPPER_PRIM_FLOAT);
        concurrentHashMap.put(Float[].class, ArraysMapper.MAPPER_FLOAT);
        concurrentHashMap.put(double[].class, ArraysMapper.MAPPER_PRIM_DOUBLE);
        concurrentHashMap.put(Double[].class, ArraysMapper.MAPPER_DOUBLE);
        concurrentHashMap.put(boolean[].class, ArraysMapper.MAPPER_PRIM_BOOL);
        concurrentHashMap.put(Boolean[].class, ArraysMapper.MAPPER_BOOL);
        DefaultMapper defaultMapper = new DefaultMapper(this);
        this.DEFAULT = defaultMapper;
        this.DEFAULT_ORDERED = new DefaultMapperOrdered(this);
        concurrentHashMap.put(JSONAwareEx.class, defaultMapper);
        concurrentHashMap.put(JSONAware.class, defaultMapper);
        concurrentHashMap.put(JSONArray.class, defaultMapper);
        concurrentHashMap.put(JSONObject.class, defaultMapper);
    }

    public final <T> JsonReaderI<T> getMapper(final Class<T> cls) {
        BeansMapper.Bean bean;
        ConcurrentHashMap<Type, JsonReaderI<?>> concurrentHashMap = this.cache;
        DefaultMapperCollection defaultMapperCollection = (JsonReaderI) concurrentHashMap.get(cls);
        if (defaultMapperCollection != null) {
            return defaultMapperCollection;
        }
        if (cls != null) {
            if (Map.class.isAssignableFrom(cls) || List.class.isAssignableFrom(cls)) {
                defaultMapperCollection = new DefaultMapperCollection(this, cls);
            }
            if (defaultMapperCollection != null) {
                concurrentHashMap.put(cls, (JsonReaderI<?>) defaultMapperCollection);
                return defaultMapperCollection;
            }
        }
        if (cls.isArray()) {
            bean = new ArraysMapper.GenericMapper(this, cls);
        } else if (List.class.isAssignableFrom(cls)) {
            bean = new JsonReaderI<T>(this, cls) { // from class: net.minidev.json.writer.CollectionMapper$ListClass
                public final BeansAccess<?> ba;
                public final Class<?> instance;

                {
                    super(this);
                    if (cls.isInterface()) {
                        this.instance = JSONArray.class;
                    } else {
                        this.instance = cls;
                    }
                    this.ba = BeansAccess.get(this.instance, JSONUtil.JSON_SMART_FIELD_FILTER);
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final void addValue(Object obj, Object obj2) {
                    ((List) obj).add(obj2);
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Object createArray() {
                    return this.ba.newInstance();
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startArray(String str) {
                    return this.base.DEFAULT;
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startObject(String str) {
                    return this.base.DEFAULT;
                }
            };
        } else {
            bean = Map.class.isAssignableFrom(cls) ? new JsonReaderI<T>(this, cls) { // from class: net.minidev.json.writer.CollectionMapper$MapClass
                public final BeansAccess<?> ba;
                public final Class<?> instance;
                public final Class<?> type;

                {
                    super(this);
                    this.type = cls;
                    if (cls.isInterface()) {
                        this.instance = JSONObject.class;
                    } else {
                        this.instance = cls;
                    }
                    this.ba = BeansAccess.get(this.instance, JSONUtil.JSON_SMART_FIELD_FILTER);
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Object createObject() {
                    return this.ba.newInstance();
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Type getType(String str) {
                    return this.type;
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Object getValue(Object obj, String str) {
                    return ((Map) obj).get(str);
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final void setValue(Object obj, Object obj2, String str) {
                    ((Map) obj).put(str, obj2);
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startArray(String str) {
                    return this.base.DEFAULT;
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startObject(String str) {
                    return this.base.DEFAULT;
                }
            } : new BeansMapper.Bean(this, cls);
        }
        concurrentHashMap.putIfAbsent(cls, (JsonReaderI<?>) bean);
        return bean;
    }

    public final <T> JsonReaderI<T> getMapper(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return getMapper((Class) type);
        }
        final ParameterizedType parameterizedType = (ParameterizedType) type;
        ConcurrentHashMap<Type, JsonReaderI<?>> concurrentHashMap = this.cache;
        JsonReaderI<T> jsonReaderI = (JsonReaderI) concurrentHashMap.get(parameterizedType);
        if (jsonReaderI != null) {
            return jsonReaderI;
        }
        Class cls = (Class) parameterizedType.getRawType();
        if (List.class.isAssignableFrom(cls)) {
            jsonReaderI = new JsonReaderI<T>(this, parameterizedType) { // from class: net.minidev.json.writer.CollectionMapper$ListType
                public final BeansAccess<?> ba;
                public final Class<?> instance;
                public JsonReaderI<?> subMapper;
                public final ParameterizedType type;
                public final Class<?> valueClass;
                public final Type valueType;

                {
                    super(this);
                    this.type = parameterizedType;
                    Class<?> cls2 = (Class) parameterizedType.getRawType();
                    if (cls2.isInterface()) {
                        this.instance = JSONArray.class;
                    } else {
                        this.instance = cls2;
                    }
                    this.ba = BeansAccess.get(this.instance, JSONUtil.JSON_SMART_FIELD_FILTER);
                    Type type2 = parameterizedType.getActualTypeArguments()[0];
                    this.valueType = type2;
                    if (type2 instanceof Class) {
                        this.valueClass = (Class) type2;
                    } else {
                        this.valueClass = (Class) ((ParameterizedType) type2).getRawType();
                    }
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final void addValue(Object obj, Object obj2) {
                    ((List) obj).add(JSONUtil.convertToX(obj2, this.valueClass));
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Object createArray() {
                    return this.ba.newInstance();
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startArray(String str) {
                    if (this.subMapper == null) {
                        this.subMapper = this.base.getMapper(this.type.getActualTypeArguments()[0]);
                    }
                    return this.subMapper;
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startObject(String str) {
                    if (this.subMapper == null) {
                        this.subMapper = this.base.getMapper(this.type.getActualTypeArguments()[0]);
                    }
                    return this.subMapper;
                }
            };
        } else if (Map.class.isAssignableFrom(cls)) {
            jsonReaderI = new JsonReaderI<T>(this, parameterizedType) { // from class: net.minidev.json.writer.CollectionMapper$MapType
                public final Class<?> instance;
                public final Class<?> keyClass;
                public final Type keyType;
                public JsonReaderI<?> subMapper;
                public final ParameterizedType type;
                public final Class<?> valueClass;
                public final Type valueType;

                {
                    super(this);
                    this.type = parameterizedType;
                    Class<?> cls2 = (Class) parameterizedType.getRawType();
                    if (cls2.isInterface()) {
                        this.instance = JSONObject.class;
                    } else {
                        this.instance = cls2;
                    }
                    BeansAccess.get(this.instance, JSONUtil.JSON_SMART_FIELD_FILTER);
                    Type type2 = parameterizedType.getActualTypeArguments()[0];
                    this.keyType = type2;
                    Type type3 = parameterizedType.getActualTypeArguments()[1];
                    this.valueType = type3;
                    if (type2 instanceof Class) {
                        this.keyClass = (Class) type2;
                    } else {
                        this.keyClass = (Class) ((ParameterizedType) type2).getRawType();
                    }
                    if (type3 instanceof Class) {
                        this.valueClass = (Class) type3;
                    } else {
                        this.valueClass = (Class) ((ParameterizedType) type3).getRawType();
                    }
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Object createObject() {
                    try {
                        return this.instance.newInstance();
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                        return null;
                    } catch (InstantiationException e3) {
                        e3.printStackTrace();
                        return null;
                    }
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Type getType(String str) {
                    return this.type;
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final Object getValue(Object obj, String str) {
                    return ((Map) obj).get(JSONUtil.convertToX(str, this.keyClass));
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final void setValue(Object obj, Object obj2, String str) {
                    ((Map) obj).put(JSONUtil.convertToX(str, this.keyClass), JSONUtil.convertToX(obj2, this.valueClass));
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startArray(String str) {
                    if (this.subMapper == null) {
                        this.subMapper = this.base.getMapper(this.valueType);
                    }
                    return this.subMapper;
                }

                @Override // net.minidev.json.writer.JsonReaderI
                public final JsonReaderI<?> startObject(String str) {
                    if (this.subMapper == null) {
                        this.subMapper = this.base.getMapper(this.valueType);
                    }
                    return this.subMapper;
                }
            };
        }
        concurrentHashMap.putIfAbsent(parameterizedType, (JsonReaderI<?>) jsonReaderI);
        return jsonReaderI;
    }

    public final <T> void registerReader(Class<T> cls, JsonReaderI<T> jsonReaderI) {
        this.cache.put(cls, jsonReaderI);
    }
}
