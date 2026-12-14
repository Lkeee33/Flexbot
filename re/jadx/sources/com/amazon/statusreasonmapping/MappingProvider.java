package com.amazon.statusreasonmapping;

import com.amazon.eva.core.ConsumerImpl$$ExternalSyntheticLambda3;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: MappingProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\r\"\u00020\n¢\u0006\u0004\b\u0006\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0002Jd\u0010\"\u001aB\u0012\f\u0012\n #*\u0004\u0018\u00010\n0\n\u0012\f\u0012\n #*\u0004\u0018\u00010\u000b0\u000b #* \u0012\f\u0012\n #*\u0004\u0018\u00010\n0\n\u0012\f\u0012\n #*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00170\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002J\u0010\u0010$\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0002J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/amazon/statusreasonmapping/MappingProvider;", "", "cacheSize", "", "fileManager", "Lcom/amazon/statusreasonmapping/FileManager;", "<init>", "(JLcom/amazon/statusreasonmapping/FileManager;)V", "cacheLoader", "Lcom/google/common/cache/CacheLoader;", "", "Lcom/google/gson/JsonObject;", "versions", "", "(JLcom/google/common/cache/CacheLoader;[Ljava/lang/String;)V", "gson", "Lcom/google/gson/Gson;", "latestVersion", "getLatestVersion", "()Ljava/lang/String;", "latestVersion$delegate", "Lkotlin/Lazy;", "cache", "Lcom/google/common/cache/LoadingCache;", "getLatestVersion$ReasonCodeMappingLibJava", "([Ljava/lang/String;)Ljava/lang/String;", "getStatusReasonMap", "Lcom/amazon/statusreasonmapping/TrFulfillmentStatusReasonMap;", "version", "country", "Lcom/amazon/statusreasonmapping/Country;", "fulfillmentType", "Lcom/amazon/statusreasonmapping/FulfillmentType;", "getFilePath", "createCache", "kotlin.jvm.PlatformType", "getDefaultFilePath", "loadFileAsJsonObject", "filePath", "ReasonCodeMappingLibJava"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MappingProvider {
    private LoadingCache<String, JsonObject> cache;
    private final FileManager fileManager;
    private final Gson gson;

    /* JADX INFO: renamed from: latestVersion$delegate, reason: from kotlin metadata */
    private final Lazy latestVersion;

    public MappingProvider() {
        this(0L, null, 3, null);
    }

    public MappingProvider(long j2, FileManager fileManager) {
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        this.fileManager = fileManager;
        this.gson = new Gson();
        this.latestVersion = LazyKt.lazy(new ConsumerImpl$$ExternalSyntheticLambda3(this, 9));
        LoadingCache<String, JsonObject> loadingCacheCreateCache = createCache(j2, new CacheLoader<String, JsonObject>() { // from class: com.amazon.statusreasonmapping.MappingProvider$cacheLoader$1
            @Override // com.google.common.cache.CacheLoader
            public JsonObject load(String filePath) throws Exception {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                return this.this$0.loadFileAsJsonObject(filePath);
            }
        });
        Intrinsics.checkNotNullExpressionValue(loadingCacheCreateCache, "createCache(...)");
        this.cache = loadingCacheCreateCache;
    }

    public /* synthetic */ MappingProvider(long j2, FileManager fileManager, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10L : j2, (i2 & 2) != 0 ? new DefaultFileManager() : fileManager);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MappingProvider(long j2, CacheLoader<String, JsonObject> cacheLoader, String... versions) {
        this(j2, null, 2, null);
        Intrinsics.checkNotNullParameter(cacheLoader, "cacheLoader");
        Intrinsics.checkNotNullParameter(versions, "versions");
        LoadingCache<String, JsonObject> loadingCacheCreateCache = createCache(j2, cacheLoader);
        Intrinsics.checkNotNullExpressionValue(loadingCacheCreateCache, "createCache(...)");
        this.cache = loadingCacheCreateCache;
    }

    private final LoadingCache<String, JsonObject> createCache(long cacheSize, CacheLoader<String, JsonObject> cacheLoader) {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(cacheSize);
        return cacheBuilderNewBuilder.build(cacheLoader);
    }

    private final String getDefaultFilePath(String version) {
        return getFilePath(version, "default");
    }

    private final String getFilePath(String version, String country) {
        return StringUtils$$ExternalSyntheticLambda0.m(version, "/", country, "/mapping.json");
    }

    private final String getLatestVersion() {
        return (String) this.latestVersion.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c1 A[RETURN] */
    public static final int getLatestVersion$lambda$1(String str, String str2) {
        Intrinsics.checkNotNull(str);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{InstructionFileId.DOT}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        Intrinsics.checkNotNull(str2);
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{InstructionFileId.DOT}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
        Iterator it2 = listSplit$default2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
        }
        Iterator<Integer> it3 = CollectionsKt__CollectionsKt.getIndices(arrayList).iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            int iNextInt = ((IntIterator) it3).nextInt();
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((Number) arrayList.get(iNextInt)).intValue() != ((Number) arrayList2.get(iNextInt)).intValue()) {
                if (i2 >= 0) {
                    return ((Number) arrayList.get(i2)).intValue() - ((Number) arrayList2.get(i2)).intValue();
                }
                return 0;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return ((Number) arrayList.get(i2)).intValue() - ((Number) arrayList2.get(i2)).intValue();
        }
        return 0;
    }

    public static /* synthetic */ TrFulfillmentStatusReasonMap getStatusReasonMap$default(MappingProvider mappingProvider, String str, Country country, FulfillmentType fulfillmentType, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStatusReasonMap");
        }
        if ((i2 & 1) != 0) {
            str = mappingProvider.getLatestVersion();
        }
        return mappingProvider.getStatusReasonMap(str, country, fulfillmentType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String latestVersion_delegate$lambda$0(MappingProvider mappingProvider) {
        String latestVersion$ReasonCodeMappingLibJava = mappingProvider.getLatestVersion$ReasonCodeMappingLibJava(mappingProvider.fileManager.getVersionFileNames());
        Intrinsics.checkNotNull(latestVersion$ReasonCodeMappingLibJava);
        return latestVersion$ReasonCodeMappingLibJava;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonObject loadFileAsJsonObject(String filePath) throws IOException {
        InputStreamReader inputStreamReader = this.fileManager.getInputStreamReader(filePath);
        new JsonParser();
        JsonObject asJsonObject = JsonParser.parse(inputStreamReader).getAsJsonObject();
        inputStreamReader.close();
        Intrinsics.checkNotNull(asJsonObject);
        return asJsonObject;
    }

    public final String getLatestVersion$ReasonCodeMappingLibJava(String[] versions) {
        Intrinsics.checkNotNullParameter(versions, "versions");
        ArrayList arrayList = new ArrayList();
        for (String str : versions) {
            if (new Regex("^\\d{1,2}\\.\\d{1,3}$").matches(str)) {
                arrayList.add(str);
            }
        }
        return (String) CollectionsKt___CollectionsKt.maxWithOrThrow(arrayList, new MappingProvider$$ExternalSyntheticLambda1());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v8 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public com.amazon.statusreasonmapping.TrFulfillmentStatusReasonMap getStatusReasonMap(java.lang.String r4, com.amazon.statusreasonmapping.Country r5, com.amazon.statusreasonmapping.FulfillmentType r6) {
        /*
            r3 = this;
            java.lang.String r0 = "version"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "country"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "fulfillmentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r5.name()
            java.lang.String r0 = r3.getFilePath(r4, r0)
            com.google.common.cache.LoadingCache<java.lang.String, com.google.gson.JsonObject> r1 = r3.cache     // Catch: java.util.concurrent.ExecutionException -> L26
            com.google.common.cache.LocalCache$LocalLoadingCache r1 = (com.google.common.cache.LocalCache.LocalLoadingCache) r1     // Catch: java.util.concurrent.ExecutionException -> L26
            com.google.common.cache.LocalCache<K, V> r1 = r1.localCache     // Catch: java.util.concurrent.ExecutionException -> L26
            com.google.common.cache.CacheLoader<? super K, V> r2 = r1.defaultLoader     // Catch: java.util.concurrent.ExecutionException -> L26
            java.lang.Object r1 = r1.get(r0, r2)     // Catch: java.util.concurrent.ExecutionException -> L26
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.util.concurrent.ExecutionException -> L26
            goto L63
        L26:
            r1 = move-exception
            java.lang.Throwable r2 = r1.getCause()
            boolean r2 = r2 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L8f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Country specific file for "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " not found. using default config instead"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r5)
            com.google.common.cache.LoadingCache<java.lang.String, com.google.gson.JsonObject> r5 = r3.cache     // Catch: java.util.concurrent.ExecutionException -> L83
            java.lang.String r4 = r3.getDefaultFilePath(r4)     // Catch: java.util.concurrent.ExecutionException -> L83
            com.google.common.cache.LocalCache$LocalLoadingCache r5 = (com.google.common.cache.LocalCache.LocalLoadingCache) r5     // Catch: java.util.concurrent.ExecutionException -> L83
            com.google.common.cache.LocalCache<K, V> r5 = r5.localCache     // Catch: java.util.concurrent.ExecutionException -> L83
            com.google.common.cache.CacheLoader<? super K, V> r1 = r5.defaultLoader     // Catch: java.util.concurrent.ExecutionException -> L83
            java.lang.Object r4 = r5.get(r4, r1)     // Catch: java.util.concurrent.ExecutionException -> L83
            r1 = r4
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.util.concurrent.ExecutionException -> L83
            com.google.common.cache.LoadingCache<java.lang.String, com.google.gson.JsonObject> r4 = r3.cache     // Catch: java.util.concurrent.ExecutionException -> L83
            com.google.common.cache.LocalCache$LocalManualCache r4 = (com.google.common.cache.LocalCache.LocalManualCache) r4     // Catch: java.util.concurrent.ExecutionException -> L83
            com.google.common.cache.LocalCache<K, V> r4 = r4.localCache     // Catch: java.util.concurrent.ExecutionException -> L83
            r4.put(r0, r1)     // Catch: java.util.concurrent.ExecutionException -> L83
        L63:
            com.amazon.statusreasonmapping.MappingProvider$getStatusReasonMap$type$1 r4 = new com.amazon.statusreasonmapping.MappingProvider$getStatusReasonMap$type$1
            r4.<init>()
            java.lang.reflect.Type r4 = r4.getType()
            com.google.gson.Gson r3 = r3.gson
            java.lang.Object r3 = r3.fromJson(r1, r4)
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r3 = r3.get(r6)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L81
            com.amazon.statusreasonmapping.TrFulfillmentStatusReasonMap r3 = com.amazon.statusreasonmapping.TrFulfillmentStatusReasonKt.toMap(r3)
            goto L82
        L81:
            r3 = 0
        L82:
            return r3
        L83:
            r3 = move-exception
            r3.printStackTrace()
            java.lang.Throwable r3 = r3.getCause()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            throw r3
        L8f:
            r1.printStackTrace()
            java.lang.Throwable r3 = r1.getCause()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.statusreasonmapping.MappingProvider.getStatusReasonMap(java.lang.String, com.amazon.statusreasonmapping.Country, com.amazon.statusreasonmapping.FulfillmentType):com.amazon.statusreasonmapping.TrFulfillmentStatusReasonMap");
    }
}
