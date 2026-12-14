package com.amazon.geospatial.itinerary.model;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.geospatial.itinerary.persistence.DateSerializer;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import r.g1$$ExternalSyntheticLambda0;
import r.l$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: Itinerary.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@AB5\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fB\u001f\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\rBK\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000b\u0010\u0012J\u0015\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u001cH\u0000¢\u0006\u0002\b*J\u0017\u0010+\u001a\u0004\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020\u001cH\u0000¢\u0006\u0002\b,J\r\u0010-\u001a\u00020.H\u0000¢\u0006\u0002\b/J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u001a\u00102\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÀ\u0003¢\u0006\u0002\b3J9\u00104\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0001J\u0014\u00105\u001a\u00020 2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00107\u001a\u00020\u000fHÖ\u0081\u0004J\n\u00108\u001a\u00020\u001cHÖ\u0081\u0004J%\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\b8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001e\u0010\u0016R$\u0010\u001f\u001a\u00020 8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u0014¨\u0006B"}, d2 = {"Lcom/amazon/geospatial/itinerary/model/Itinerary;", "", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/geospatial/itinerary/model/Stop;", "generatedDate", "Ljava/util/Date;", "addressDetailsMap", "", "Lcom/amazon/geospatial/itinerary/model/AddressIdPlaceIdKey;", "Lcom/amazon/geospatial/itinerary/model/AddressDetails;", "<init>", "(Ljava/util/List;Ljava/util/Date;Ljava/util/Map;)V", "(Ljava/util/List;Ljava/util/Date;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/Date;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStops", "()Ljava/util/List;", "getGeneratedDate$annotations", "()V", "getGeneratedDate", "()Ljava/util/Date;", "getAddressDetailsMap$GeospatialAndroidSDK_ProdRelease", "()Ljava/util/Map;", "addressMap", "", "Lcom/amazon/geospatial/itinerary/model/Address;", "getAddressMap$annotations", "restoredItinerary", "", "getRestoredItinerary$GeospatialAndroidSDK_ProdRelease$annotations", "getRestoredItinerary$GeospatialAndroidSDK_ProdRelease", "()Z", "setRestoredItinerary$GeospatialAndroidSDK_ProdRelease", "(Z)V", "allAddresses", "getAllAddresses", "addressInItinerary", "addressId", "addressInItinerary$GeospatialAndroidSDK_ProdRelease", "addressById", "addressById$GeospatialAndroidSDK_ProdRelease", "updateAddressMap", "", "updateAddressMap$GeospatialAndroidSDK_ProdRelease", "component1", "component2", "component3", "component3$GeospatialAndroidSDK_ProdRelease", "copy", "equals", "other", "hashCode", "toString", "write$Self", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$GeospatialAndroidSDK_ProdRelease", "$serializer", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Itinerary {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<AddressIdPlaceIdKey, AddressDetails> addressDetailsMap;
    private final Map<String, Address> addressMap;
    private final Date generatedDate;
    private boolean restoredItinerary;
    private final List<Stop> stops;

    /* JADX INFO: compiled from: Itinerary.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/geospatial/itinerary/model/Itinerary$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/geospatial/itinerary/model/Itinerary;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Itinerary> serializer() {
            return Itinerary$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new g1$$ExternalSyntheticLambda0(2)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new l$$ExternalSyntheticLambda0(3))};
    }

    public /* synthetic */ Itinerary(int i2, List list, Date date, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, Itinerary$$serializer.INSTANCE.getDescriptor());
        }
        this.stops = list;
        this.generatedDate = date;
        if ((i2 & 4) == 0) {
            this.addressDetailsMap = new LinkedHashMap();
        } else {
            this.addressDetailsMap = map;
        }
        Map<String, Address> mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.addressMap = mapSynchronizedMap;
        this.restoredItinerary = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Itinerary(List<Stop> stops, Date generatedDate) {
        this(stops, generatedDate, new LinkedHashMap());
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(generatedDate, "generatedDate");
    }

    public Itinerary(List<Stop> stops, Date generatedDate, Map<AddressIdPlaceIdKey, AddressDetails> addressDetailsMap) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(generatedDate, "generatedDate");
        Intrinsics.checkNotNullParameter(addressDetailsMap, "addressDetailsMap");
        this.stops = stops;
        this.generatedDate = generatedDate;
        this.addressDetailsMap = addressDetailsMap;
        Map<String, Address> mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.addressMap = mapSynchronizedMap;
    }

    public /* synthetic */ Itinerary(List list, Date date, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, date, (i2 & 4) != 0 ? new LinkedHashMap() : map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(Stop$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new LinkedHashMapSerializer(AddressIdPlaceIdKey$$serializer.INSTANCE, AddressDetails$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Itinerary copy$default(Itinerary itinerary, List list, Date date, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = itinerary.stops;
        }
        if ((i2 & 2) != 0) {
            date = itinerary.generatedDate;
        }
        if ((i2 & 4) != 0) {
            map = itinerary.addressDetailsMap;
        }
        return itinerary.copy(list, date, map);
    }

    private static /* synthetic */ void getAddressMap$annotations() {
    }

    @Serializable(with = DateSerializer.class)
    public static /* synthetic */ void getGeneratedDate$annotations() {
    }

    public static /* synthetic */ void getRestoredItinerary$GeospatialAndroidSDK_ProdRelease$annotations() {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$GeospatialAndroidSDK_ProdRelease(Itinerary self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.stops);
        output.encodeSerializableElement(serialDesc, 1, DateSerializer.INSTANCE, self.generatedDate);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.addressDetailsMap, new LinkedHashMap())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.addressDetailsMap);
    }

    public final Address addressById$GeospatialAndroidSDK_ProdRelease(String addressId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        updateAddressMap$GeospatialAndroidSDK_ProdRelease();
        return this.addressMap.get(addressId);
    }

    public final boolean addressInItinerary$GeospatialAndroidSDK_ProdRelease(String addressId) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        updateAddressMap$GeospatialAndroidSDK_ProdRelease();
        return this.addressMap.containsKey(addressId);
    }

    public final List<Stop> component1() {
        return this.stops;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getGeneratedDate() {
        return this.generatedDate;
    }

    public final Map<AddressIdPlaceIdKey, AddressDetails> component3$GeospatialAndroidSDK_ProdRelease() {
        return this.addressDetailsMap;
    }

    public final Itinerary copy(List<Stop> stops, Date generatedDate, Map<AddressIdPlaceIdKey, AddressDetails> addressDetailsMap) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(generatedDate, "generatedDate");
        Intrinsics.checkNotNullParameter(addressDetailsMap, "addressDetailsMap");
        return new Itinerary(stops, generatedDate, addressDetailsMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Itinerary)) {
            return false;
        }
        Itinerary itinerary = (Itinerary) other;
        return Intrinsics.areEqual(this.stops, itinerary.stops) && Intrinsics.areEqual(this.generatedDate, itinerary.generatedDate) && Intrinsics.areEqual(this.addressDetailsMap, itinerary.addressDetailsMap);
    }

    public final Map<AddressIdPlaceIdKey, AddressDetails> getAddressDetailsMap$GeospatialAndroidSDK_ProdRelease() {
        return this.addressDetailsMap;
    }

    public final List<Address> getAllAddresses() {
        List<Stop> list = this.stops;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Stop) it.next()).getAddress());
        }
        List<Address> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            List<Substop> substops = ((Stop) it2.next()).getSubstops();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(substops, 10));
            Iterator<T> it3 = substops.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((Substop) it3.next()).getAddress());
            }
            arrayList2.addAll(arrayList3);
        }
        mutableList.addAll(arrayList2);
        return mutableList;
    }

    public final Date getGeneratedDate() {
        return this.generatedDate;
    }

    /* JADX INFO: renamed from: getRestoredItinerary$GeospatialAndroidSDK_ProdRelease, reason: from getter */
    public final boolean getRestoredItinerary() {
        return this.restoredItinerary;
    }

    public final List<Stop> getStops() {
        return this.stops;
    }

    public int hashCode() {
        return this.addressDetailsMap.hashCode() + ((this.generatedDate.hashCode() + (this.stops.hashCode() * 31)) * 31);
    }

    public final void setRestoredItinerary$GeospatialAndroidSDK_ProdRelease(boolean z2) {
        this.restoredItinerary = z2;
    }

    public String toString() {
        List<Stop> list = this.stops;
        Date date = this.generatedDate;
        Map<AddressIdPlaceIdKey, AddressDetails> map = this.addressDetailsMap;
        StringBuilder sb = new StringBuilder("Itinerary(stops=");
        sb.append(list);
        sb.append(", generatedDate=");
        sb.append(date);
        sb.append(", addressDetailsMap=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sb);
    }

    public final void updateAddressMap$GeospatialAndroidSDK_ProdRelease() {
        for (Address address : getAllAddresses()) {
            this.addressMap.put(address.getAddressId(), address);
        }
    }
}
