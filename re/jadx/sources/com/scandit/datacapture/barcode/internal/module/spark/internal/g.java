package com.scandit.datacapture.barcode.internal.module.spark.internal;

import com.scandit.datacapture.core.internal.sdk.analytics.NativePropertyBehaviorSubject;
import com.scandit.datacapture.core.internal.sdk.analytics.NativePropertySubscriber;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes19.dex */
public final class g extends NativePropertyBehaviorSubject {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f5209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f5210c;

    public g(String keyName, String str) {
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        this.f5209b = new CopyOnWriteArrayList();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", keyName);
        jSONObject.put("value", str);
        this.f5210c = jSONObject;
    }

    public final void a(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "newValue");
        if (Intrinsics.areEqual(jsonObject, this.f5210c)) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5209b;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String jsonString = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonString, "toString(...)");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((NativePropertySubscriber) it.next()).onPropertyChanged(new JSONObject(jsonString));
        }
        this.f5210c = jsonObject;
    }

    @Override // com.scandit.datacapture.core.internal.sdk.analytics.NativePropertyBehaviorSubject
    public final void addSubscriber(NativePropertySubscriber nativePropertySubscriber) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5209b;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        if (nativePropertySubscriber != null) {
            copyOnWriteArrayList.add(nativePropertySubscriber);
        }
        if (nativePropertySubscriber != null) {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(nativePropertySubscriber);
            JSONObject jsonObject = this.f5210c;
            Intrinsics.checkNotNullParameter(listListOf, "<this>");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            String jsonString = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(jsonString, "toString(...)");
            Intrinsics.checkNotNullParameter(listListOf, "<this>");
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                ((NativePropertySubscriber) it.next()).onPropertyChanged(new JSONObject(jsonString));
            }
        }
    }

    @Override // com.scandit.datacapture.core.internal.sdk.analytics.NativePropertyBehaviorSubject
    public final void removeSubscriber(NativePropertySubscriber nativePropertySubscriber) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5209b;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        if (nativePropertySubscriber != null) {
            copyOnWriteArrayList.remove(nativePropertySubscriber);
        }
    }
}
