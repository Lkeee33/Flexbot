package com.amazon.rabbit.android.data.scan;

import a.B$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;
import com.amazon.rabbit.coral.runtime.CoralGsonSupportKt;
import com.amazon.rabbit.coral.runtime.EnumListAdapter;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: ScanContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002@AB?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0003J)\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001dH\u0000¢\u0006\u0002\b\u001eJ\u001d\u0010\u001f\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\"J\u001b\u0010#\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001dH\u0000¢\u0006\u0002\b%J\u001b\u0010&\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001dH\u0000¢\u0006\u0002\b'J\u001b\u0010(\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001dH\u0000¢\u0006\u0002\b)J\u000e\u00103\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b4J\u000e\u00105\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b6J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÂ\u0003J\u0019\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÂ\u0003JG\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0001J\u0014\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010=\u001a\u00020>HÖ\u0081\u0004J\n\u0010?\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8F¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8F¢\u0006\u0006\u001a\u0004\b0\u0010,R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8F¢\u0006\u0006\u001a\u0004\b2\u0010,¨\u0006B"}, d2 = {"Lcom/amazon/rabbit/android/data/scan/ScanContext;", "", "stopId", "", "scanContextType", "Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "scannableKeysInOrder", "", "Lcom/amazon/rabbit/android/data/scan/ScanMetaDataKey;", "scanMetaDataSet", "Ljava/util/HashSet;", "Lcom/amazon/rabbit/android/data/scan/ScanMetaData;", "Lkotlin/collections/HashSet;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/scan/ScanContextType;Ljava/util/List;Ljava/util/HashSet;)V", "getStopId$RabbitAndroidFramework_release", "()Ljava/lang/String;", "getScanContextType$RabbitAndroidFramework_release", "()Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "getScanMetaDataForScannable", "Lcom/amazon/rabbit/android/data/scan/GetScanMetaDataResponse;", "scannable", "getScanTimeForTrId", "Lorg/joda/time/DateTime;", "trId", "getScanMetaData", "", "keyType", "keys", "", "getScanMetaData$RabbitAndroidFramework_release", "updateScanTime", "", "scanTime", "updateScanTime$RabbitAndroidFramework_release", "addMetaData", "metaData", "addMetaData$RabbitAndroidFramework_release", "retainMetaData", "retainMetaData$RabbitAndroidFramework_release", "removeMetaData", "removeMetaData$RabbitAndroidFramework_release", "allMetadata", "getAllMetadata", "()Ljava/util/Set;", "scannedMetadata", "getScannedMetadata", "scannedBarcodes", "getScannedBarcodes", "unScannedMetadata", "getUnScannedMetadata", "component1", "component1$RabbitAndroidFramework_release", "component2", "component2$RabbitAndroidFramework_release", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AdapterFactory", "Adapter", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanContext {
    public static final int $stable = 8;
    private final ScanContextType scanContextType;
    private final HashSet<ScanMetaData> scanMetaDataSet;
    private final List<ScanMetaDataKey> scannableKeysInOrder;
    private final String stopId;

    /* JADX INFO: compiled from: ScanContext.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/data/scan/ScanContext$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/android/data/scan/ScanContext;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/google/gson/Gson;)V", "scanContextTypeAdapter", "Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "scanMetaDataSetTypeAdapter", "Ljava/util/HashSet;", "Lcom/amazon/rabbit/android/data/scan/ScanMetaData;", "Lkotlin/collections/HashSet;", "scanMetaDataKeyListTypeAdapter", "", "Lcom/amazon/rabbit/android/data/scan/ScanMetaDataKey;", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<ScanContext> {
        public static final int $stable = 8;
        private final TypeAdapter<ScanContextType> scanContextTypeAdapter;
        private final TypeAdapter<List<ScanMetaDataKey>> scanMetaDataKeyListTypeAdapter;
        private final TypeAdapter<HashSet<ScanMetaData>> scanMetaDataSetTypeAdapter;

        public Adapter(Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Type type = new TypeToken<ScanContextType>() { // from class: com.amazon.rabbit.android.data.scan.ScanContext$Adapter$special$$inlined$adapter$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            TypeAdapter<ScanContextType> adapter = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type)));
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.scanContextTypeAdapter = adapter;
            Type type2 = new TypeToken<HashSet<ScanMetaData>>() { // from class: com.amazon.rabbit.android.data.scan.ScanContext$Adapter$special$$inlined$adapter$2
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            TypeAdapter<HashSet<ScanMetaData>> adapter2 = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type2)));
            Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.scanMetaDataSetTypeAdapter = adapter2;
            Type type3 = new TypeToken<ScanMetaDataKey>() { // from class: com.amazon.rabbit.android.data.scan.ScanContext$Adapter$special$$inlined$safeEnumListAdapter$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
            TypeAdapter adapter3 = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type3)));
            Intrinsics.checkNotNull(adapter3, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.scanMetaDataKeyListTypeAdapter = new EnumListAdapter(adapter3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.google.gson.TypeAdapter
        public ScanContext read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            HashSet<ScanMetaData> hashSet = new HashSet<>();
            reader.beginObject();
            String strNextString = null;
            ScanContextType scanContextType = null;
            List<ScanMetaDataKey> list = null;
            while (reader.hasNext()) {
                String strNextName = reader.nextName();
                if (reader.peek() == JsonToken.NULL) {
                    reader.nextNull();
                } else {
                    if (strNextName != null) {
                        try {
                            switch (strNextName.hashCode()) {
                                case -1046959412:
                                    if (strNextName.equals("scanContextType")) {
                                        scanContextType = this.scanContextTypeAdapter.read(reader);
                                    }
                                    break;
                                case -892069699:
                                    if (strNextName.equals("stopId")) {
                                        strNextString = reader.nextString();
                                    }
                                    break;
                                case -760889386:
                                    if (strNextName.equals("scanMetaDataSet")) {
                                        HashSet<ScanMetaData> hashSet2 = this.scanMetaDataSetTypeAdapter.read(reader);
                                        Intrinsics.checkNotNullExpressionValue(hashSet2, "read(...)");
                                        hashSet = hashSet2;
                                    }
                                    break;
                                case 1733566762:
                                    if (strNextName.equals("scannableKeysInOrder")) {
                                        list = this.scanMetaDataKeyListTypeAdapter.read(reader);
                                    }
                                    break;
                                default:
                                    break;
                            }
                        } catch (IllegalArgumentException e2) {
                            CoralGsonSupportKt.getLogger().log("failed to parse ScanContext." + strNextName, e2);
                        }
                    }
                    reader.skipValue();
                }
            }
            reader.endObject();
            if (strNextString == null || scanContextType == null || list == null) {
                return null;
            }
            return new ScanContext(strNextString, scanContextType, list, hashSet);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, ScanContext value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name("stopId");
            writer.value(value.getStopId$RabbitAndroidFramework_release());
            writer.name("scanContextType");
            this.scanContextTypeAdapter.write(writer, value.getScanContextType$RabbitAndroidFramework_release());
            writer.name("scannableKeysInOrder");
            this.scanMetaDataKeyListTypeAdapter.write(writer, value.scannableKeysInOrder);
            writer.name("scanMetaDataSet");
            this.scanMetaDataSetTypeAdapter.write(writer, value.scanMetaDataSet);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: ScanContext.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/scan/ScanContext$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AdapterFactory implements TypeAdapterFactory {
        public static final int $stable = 0;

        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, NativeModuleInitializer$$ExternalSyntheticLambda42.m(gson, "gson", type, "type", ScanContext.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScanContext(String stopId, ScanContextType scanContextType, List<? extends ScanMetaDataKey> scannableKeysInOrder, HashSet<ScanMetaData> scanMetaDataSet) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(scanContextType, "scanContextType");
        Intrinsics.checkNotNullParameter(scannableKeysInOrder, "scannableKeysInOrder");
        Intrinsics.checkNotNullParameter(scanMetaDataSet, "scanMetaDataSet");
        this.stopId = stopId;
        this.scanContextType = scanContextType;
        this.scannableKeysInOrder = scannableKeysInOrder;
        this.scanMetaDataSet = scanMetaDataSet;
    }

    private final List<ScanMetaDataKey> component3() {
        return this.scannableKeysInOrder;
    }

    private final HashSet<ScanMetaData> component4() {
        return this.scanMetaDataSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanContext copy$default(ScanContext scanContext, String str, ScanContextType scanContextType, List list, HashSet hashSet, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanContext.stopId;
        }
        if ((i2 & 2) != 0) {
            scanContextType = scanContext.scanContextType;
        }
        if ((i2 & 4) != 0) {
            list = scanContext.scannableKeysInOrder;
        }
        if ((i2 & 8) != 0) {
            hashSet = scanContext.scanMetaDataSet;
        }
        return scanContext.copy(str, scanContextType, list, hashSet);
    }

    public final void addMetaData$RabbitAndroidFramework_release(Collection<ScanMetaData> metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.scanMetaDataSet.addAll(metaData);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidFramework_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidFramework_release, reason: from getter */
    public final ScanContextType getScanContextType() {
        return this.scanContextType;
    }

    public final ScanContext copy(String stopId, ScanContextType scanContextType, List<? extends ScanMetaDataKey> scannableKeysInOrder, HashSet<ScanMetaData> scanMetaDataSet) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(scanContextType, "scanContextType");
        Intrinsics.checkNotNullParameter(scannableKeysInOrder, "scannableKeysInOrder");
        Intrinsics.checkNotNullParameter(scanMetaDataSet, "scanMetaDataSet");
        return new ScanContext(stopId, scanContextType, scannableKeysInOrder, scanMetaDataSet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanContext)) {
            return false;
        }
        ScanContext scanContext = (ScanContext) other;
        return Intrinsics.areEqual(this.stopId, scanContext.stopId) && this.scanContextType == scanContext.scanContextType && Intrinsics.areEqual(this.scannableKeysInOrder, scanContext.scannableKeysInOrder) && Intrinsics.areEqual(this.scanMetaDataSet, scanContext.scanMetaDataSet);
    }

    public final Set<ScanMetaData> getAllMetadata() {
        return CollectionsKt___CollectionsKt.toSet(this.scanMetaDataSet);
    }

    public final ScanContextType getScanContextType$RabbitAndroidFramework_release() {
        return this.scanContextType;
    }

    public final Set<ScanMetaData> getScanMetaData$RabbitAndroidFramework_release(ScanMetaDataKey keyType, Collection<String> keys) {
        Intrinsics.checkNotNullParameter(keyType, "keyType");
        Intrinsics.checkNotNullParameter(keys, "keys");
        HashSet<ScanMetaData> hashSet = this.scanMetaDataSet;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hashSet) {
            if (CollectionsKt___CollectionsKt.contains(keys, ((ScanMetaData) obj).getValueForKey$RabbitAndroidFramework_release(keyType))) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public final GetScanMetaDataResponse getScanMetaDataForScannable(String scannable) {
        Intrinsics.checkNotNullParameter(scannable, "scannable");
        HashSet hashSet = new HashSet();
        for (ScanMetaDataKey scanMetaDataKey : this.scannableKeysInOrder) {
            HashSet<ScanMetaData> hashSet2 = this.scanMetaDataSet;
            ArrayList arrayList = new ArrayList();
            for (Object obj : hashSet2) {
                if (Intrinsics.areEqual(scannable, ((ScanMetaData) obj).getValueForKey$RabbitAndroidFramework_release(scanMetaDataKey))) {
                    arrayList.add(obj);
                }
            }
            hashSet.addAll(arrayList);
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        for (ScanMetaDataKey scanMetaDataKey2 : this.scannableKeysInOrder) {
            if (Intrinsics.areEqual(((ScanMetaData) CollectionsKt___CollectionsKt.first(hashSet)).getValueForKey$RabbitAndroidFramework_release(scanMetaDataKey2), scannable)) {
                return new GetScanMetaDataResponse(scanMetaDataKey2, hashSet);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final DateTime getScanTimeForTrId(String trId) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        ScanMetaData scanMetaData = (ScanMetaData) CollectionsKt___CollectionsKt.firstOrNull(ScanMetaData.INSTANCE.getMatchingDataForKeyAndValue(getScannedMetadata(), ScanMetaDataKey.TR_ID, trId));
        if (scanMetaData != null) {
            return scanMetaData.getScanTime();
        }
        return null;
    }

    public final Set<String> getScannedBarcodes() {
        List<ScanMetaDataKey> list = this.scannableKeysInOrder;
        ArrayList arrayList = new ArrayList();
        for (ScanMetaDataKey scanMetaDataKey : list) {
            Set<ScanMetaData> scannedMetadata = getScannedMetadata();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : scannedMetadata) {
                if (((ScanMetaData) obj).isKeyScanned(scanMetaDataKey)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((ScanMetaData) it.next()).getValueForKey$RabbitAndroidFramework_release(scanMetaDataKey));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt___CollectionsKt.filterNotNull(arrayList3));
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public final Set<ScanMetaData> getScannedMetadata() {
        HashSet<ScanMetaData> hashSet = this.scanMetaDataSet;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hashSet) {
            if (((ScanMetaData) obj).isScanned()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public final String getStopId$RabbitAndroidFramework_release() {
        return this.stopId;
    }

    public final Set<ScanMetaData> getUnScannedMetadata() {
        HashSet<ScanMetaData> hashSet = this.scanMetaDataSet;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hashSet) {
            if (!((ScanMetaData) obj).isScanned()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public int hashCode() {
        return this.scanMetaDataSet.hashCode() + B$$ExternalSyntheticOutline0.m((this.scanContextType.hashCode() + (this.stopId.hashCode() * 31)) * 31, 31, this.scannableKeysInOrder);
    }

    public final void removeMetaData$RabbitAndroidFramework_release(Collection<ScanMetaData> metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.scanMetaDataSet.removeAll(metaData);
    }

    public final void retainMetaData$RabbitAndroidFramework_release(Collection<ScanMetaData> metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.scanMetaDataSet.retainAll(metaData);
    }

    public String toString() {
        return "ScanContext(stopId=" + this.stopId + ", scanContextType=" + this.scanContextType + ", scannableKeysInOrder=" + this.scannableKeysInOrder + ", scanMetaDataSet=" + this.scanMetaDataSet + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    public final void updateScanTime$RabbitAndroidFramework_release(String scannable, DateTime scanTime) {
        ScanMetaDataKey metaDataKey;
        Intrinsics.checkNotNullParameter(scannable, "scannable");
        Intrinsics.checkNotNullParameter(scanTime, "scanTime");
        GetScanMetaDataResponse scanMetaDataForScannable = getScanMetaDataForScannable(scannable);
        if (scanMetaDataForScannable == null || (metaDataKey = scanMetaDataForScannable.getMetaDataKey()) == null) {
            return;
        }
        Iterator<ScanMetaData> it = scanMetaDataForScannable.getMetaDataCollection().iterator();
        while (it.hasNext()) {
            it.next().updateScanTime$RabbitAndroidFramework_release(scanTime, metaDataKey);
        }
    }
}
