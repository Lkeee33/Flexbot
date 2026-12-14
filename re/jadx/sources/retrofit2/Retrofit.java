package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes21.dex */
public final class Retrofit {
    public final HttpUrl baseUrl;
    public final List<CallAdapter.Factory> callAdapterFactories;
    public final okhttp3.Call.Factory callFactory;
    public final Executor callbackExecutor;
    public final List<Converter.Factory> converterFactories;
    public final int defaultCallAdapterFactoriesSize;
    public final int defaultConverterFactoriesSize;
    public final ConcurrentHashMap<Method, Object> serviceMethodCache = new ConcurrentHashMap<>();

    public static final class Builder {
        public HttpUrl baseUrl;
        public okhttp3.Call.Factory callFactory;
        public Executor callbackExecutor;
        public final ArrayList converterFactories = new ArrayList();
        public final ArrayList callAdapterFactories = new ArrayList();

        public Builder() {
        }

        public Builder(Retrofit retrofit) {
            okhttp3.Call.Factory factory = retrofit.callFactory;
            List<CallAdapter.Factory> list = retrofit.callAdapterFactories;
            this.callFactory = factory;
            this.baseUrl = retrofit.baseUrl;
            List<Converter.Factory> list2 = retrofit.converterFactories;
            int size = list2.size() - retrofit.defaultConverterFactoriesSize;
            for (int i2 = 1; i2 < size; i2++) {
                this.converterFactories.add(list2.get(i2));
            }
            int size2 = list.size() - retrofit.defaultCallAdapterFactoriesSize;
            for (int i3 = 0; i3 < size2; i3++) {
                this.callAdapterFactories.add(list.get(i3));
            }
            this.callbackExecutor = retrofit.callbackExecutor;
        }

        public final void baseUrl(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            HttpUrl httpUrl = HttpUrl.get(str);
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            ArrayList arrayList = httpUrl.pathSegments;
            if ("".equals(arrayList.get(arrayList.size() - 1))) {
                this.baseUrl = httpUrl;
            } else {
                throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
            }
        }

        public final Retrofit build() {
            if (this.baseUrl == null) {
                throw new IllegalStateException("Base URL required.");
            }
            okhttp3.Call.Factory okHttpClient = this.callFactory;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            okhttp3.Call.Factory factory = okHttpClient;
            Executor executor = this.callbackExecutor;
            if (executor == null) {
                executor = Platform.callbackExecutor;
            }
            Executor executor2 = executor;
            BuiltInFactories builtInFactories = Platform.builtInFactories;
            ArrayList arrayList = new ArrayList(this.callAdapterFactories);
            List<? extends CallAdapter.Factory> listCreateDefaultCallAdapterFactories = builtInFactories.createDefaultCallAdapterFactories(executor2);
            arrayList.addAll(listCreateDefaultCallAdapterFactories);
            List<? extends Converter.Factory> listCreateDefaultConverterFactories = builtInFactories.createDefaultConverterFactories();
            int size = listCreateDefaultConverterFactories.size();
            ArrayList arrayList2 = this.converterFactories;
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + 1 + size);
            arrayList3.add(new BuiltInConverters());
            arrayList3.addAll(arrayList2);
            arrayList3.addAll(listCreateDefaultConverterFactories);
            return new Retrofit(factory, this.baseUrl, Collections.unmodifiableList(arrayList3), size, Collections.unmodifiableList(arrayList), listCreateDefaultCallAdapterFactories.size(), executor2);
        }
    }

    public Retrofit(okhttp3.Call.Factory factory, HttpUrl httpUrl, List list, int i2, List list2, int i3, Executor executor) {
        this.callFactory = factory;
        this.baseUrl = httpUrl;
        this.converterFactories = list;
        this.defaultConverterFactoriesSize = i2;
        this.callAdapterFactories = list2;
        this.defaultCallAdapterFactoriesSize = i3;
        this.callbackExecutor = executor;
    }

    public final CallAdapter<?, ?> callAdapter(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<CallAdapter.Factory> list = this.callAdapterFactories;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i2 = iIndexOf; i2 < size; i2++) {
            CallAdapter<?, ?> callAdapter = list.get(i2).get(type, annotationArr);
            if (callAdapter != null) {
                return callAdapter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> T create(final Class<T> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<T> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: retrofit2.Retrofit.1
            public final Object[] emptyArgs = new Object[0];

            /* JADX WARN: Code duplicated, block: B:49:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:54:0x0065 A[SYNTHETIC] */
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                ServiceMethod annotations;
                Object obj2;
                Class<?> cls3 = cls;
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (objArr == null) {
                    objArr = this.emptyArgs;
                }
                Reflection reflection = Platform.reflection;
                if (reflection.isDefaultMethod(method)) {
                    return reflection.invokeDefaultMethod(method, cls3, obj, objArr);
                }
                Retrofit retrofit = Retrofit.this;
                while (true) {
                    Object objPutIfAbsent = retrofit.serviceMethodCache.get(method);
                    if (!(objPutIfAbsent instanceof ServiceMethod)) {
                        if (objPutIfAbsent != null) {
                            synchronized (objPutIfAbsent) {
                                obj2 = retrofit.serviceMethodCache.get(method);
                                if (obj2 == null) {
                                    annotations = (ServiceMethod) obj2;
                                    break;
                                }
                            }
                        } else {
                            Object obj3 = new Object();
                            synchronized (obj3) {
                                try {
                                    objPutIfAbsent = retrofit.serviceMethodCache.putIfAbsent(method, obj3);
                                    if (objPutIfAbsent != null) {
                                        synchronized (objPutIfAbsent) {
                                            try {
                                                obj2 = retrofit.serviceMethodCache.get(method);
                                                if (obj2 == null) {
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        annotations = (ServiceMethod) obj2;
                                        break;
                                    }
                                    try {
                                        annotations = ServiceMethod.parseAnnotations(retrofit, cls3, method);
                                        retrofit.serviceMethodCache.put(method, annotations);
                                        break;
                                    } catch (Throwable th2) {
                                        retrofit.serviceMethodCache.remove(method);
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                    } else {
                        annotations = (ServiceMethod) objPutIfAbsent;
                        break;
                    }
                }
                return annotations.invoke(obj, objArr);
            }
        });
    }

    public final <T> Converter<T, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List<Converter.Factory> list = this.converterFactories;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i2 = iIndexOf; i2 < size; i2++) {
            Converter<T, RequestBody> converter = (Converter<T, RequestBody>) list.get(i2).requestBodyConverter(type, annotationArr, annotationArr2, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> Converter<ResponseBody, T> responseBodyConverter(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<Converter.Factory> list = this.converterFactories;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i2 = iIndexOf; i2 < size; i2++) {
            Converter<ResponseBody, T> converter = (Converter<ResponseBody, T>) list.get(i2).responseBodyConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> Converter<T, String> stringConverter(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List<Converter.Factory> list = this.converterFactories;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Converter<T, String> converter = (Converter<T, String>) list.get(i2).stringConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        return BuiltInConverters.ToStringConverter.INSTANCE;
    }
}
