package com.amazon.rabbit.android.accessinformation.mapper;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nebulasdk.gateways.model.DeviceAttributeFields;
import com.amazon.nebulasdk.gateways.model.DeviceAttributes;
import com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* JADX INFO: compiled from: DeviceAttributesMapperImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b*\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/mapper/DeviceAttributesMapperImpl;", "Lcom/amazon/rabbit/android/accessinformation/mapper/DeviceAttributesMapper;", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "map", "", "Lcom/amazon/rabbit/lasthundredyards/models/AccessPointAttributes;", "deviceAttributesList", "Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "unitNumbers", "", "", "getUnitNumbers", "(Ljava/util/Map;)Ljava/util/List;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceAttributesMapperImpl implements DeviceAttributesMapper {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private final Lazy gson = LazyKt.lazy(new DeviceAttributesMapperImpl$gson$2(new GsonBuilder()));

    @Inject
    public DeviceAttributesMapperImpl() {
    }

    private final Gson getGson() {
        Object value = this.gson.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    private final List<String> getUnitNumbers(Map<String, String> map) {
        Object objM21538constructorimpl;
        ArrayList arrayList;
        try {
            Result.Companion companion = Result.Companion;
            String str = map.get("UNIT_NUMBERS");
            if (str == null) {
                arrayList = null;
            } else {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    JsonArray jsonArray = (JsonArray) getGson().fromJson(JsonArray.class, str);
                    Intrinsics.checkNotNull(jsonArray);
                    arrayList = new ArrayList();
                    for (JsonElement jsonElement : jsonArray) {
                        if (jsonElement.isJsonNull()) {
                            jsonElement = null;
                        }
                        String asString = jsonElement != null ? jsonElement.getAsString() : null;
                        if (asString != null) {
                            arrayList.add(asString);
                        }
                    }
                } else {
                    arrayList = null;
                }
            }
            objM21538constructorimpl = Result.m21538constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        List<String> list = (List) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
        return list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    @Override // com.amazon.rabbit.android.accessinformation.mapper.DeviceAttributesMapper
    public List<AccessPointAttributes> map(List<DeviceAttributes> deviceAttributesList) {
        Intrinsics.checkNotNullParameter(deviceAttributesList, "deviceAttributesList");
        List<DeviceAttributes> list = deviceAttributesList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DeviceAttributes) it.next()).attributesMap);
        }
        ArrayList<Map<String, String>> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Map map = (Map) obj;
            if (map.get("ACCESS_POINT_ID") != null && map.get("DEVICE_NAME") != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        for (Map<String, String> map2 : arrayList2) {
            String str = map2.get("ACCESS_POINT_ID");
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String str2 = str;
            String str3 = map2.get("DEVICE_NAME");
            if (str3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String str4 = str3;
            String str5 = map2.get("SMALL_IMAGE_URL");
            if (str5 == null) {
                str5 = "";
            }
            String str6 = map2.get("DELIVERY_INSTRUCTIONS");
            if (str6 == null) {
                str6 = "";
            }
            String str7 = map2.get("ACCESS_POINT_TYPE");
            if (str7 == null) {
                str7 = "";
            }
            boolean zAreEqual = Intrinsics.areEqual(map2.get("ACCESS_ONE_CLICK_EXIT"), DeviceAttributeFields.ACCESS_ENABLED);
            String str8 = map2.get("DEVICE_LATITUDE");
            Double doubleOrNull = null;
            Double doubleOrNull2 = str8 != null ? StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str8) : null;
            String str9 = map2.get("DEVICE_LONGITUDE");
            if (str9 != null) {
                doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str9);
            }
            arrayList3.add(new AccessPointAttributes(str2, str4, str5, str6, str7, zAreEqual, doubleOrNull2, doubleOrNull, getUnitNumbers(map2)));
        }
        return arrayList3;
    }
}
