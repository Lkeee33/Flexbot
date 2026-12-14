package com.amazon.rabbit.android.onroad.core.packages;

import com.amazon.lastmile.itinerary.models.Dimensions;
import com.amazon.lastmile.itinerary.models.Image;
import com.amazon.lastmile.itinerary.models.ProductDetails;
import com.amazon.lastmile.itinerary.models.ProductDetailsDocumentWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.WorkflowConstruct;
import com.amazon.lastmile.itinerary.models.WorkflowConstructType;
import com.amazon.lastmile.itinerary.models.WorkflowConstructTypeData;
import com.amazon.rabbit.android.log.RLog;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ProductDetailsHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u00060\bj\u0002`\t0\u0005¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/ProductDetailsHelper;", "", "<init>", "()V", "getProductDetails", "", "Lcom/amazon/lastmile/itinerary/models/ProductDetails;", "workflowConstructs", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstruct;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/WorkflowConstruct;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ProductDetailsHelper {
    @Inject
    public ProductDetailsHelper() {
    }

    public final List<ProductDetails> getProductDetails(List<WorkflowConstruct> workflowConstructs) {
        ProductDetailsDocumentWorkflowConstruct productDetailsDocumentWorkflowConstruct;
        List<ProductDetails> listListOf;
        Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
        if (workflowConstructs.isEmpty()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new ProductDetails((String) null, (Dimensions) null, (Image) null, (Integer) null, (List) null, 31, (DefaultConstructorMarker) null));
        }
        ArrayList<WorkflowConstruct> arrayList = new ArrayList();
        for (Object obj : workflowConstructs) {
            if (((WorkflowConstruct) obj).getType() == WorkflowConstructType.PRODUCT_DETAILS_DOCUMENT) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (WorkflowConstruct workflowConstruct : arrayList) {
            if (workflowConstruct.getData() == null) {
                productDetailsDocumentWorkflowConstruct = null;
            } else {
                if (!Intrinsics.areEqual(workflowConstruct.getType().getKClass(), Reflection.getOrCreateKotlinClass(ProductDetailsDocumentWorkflowConstruct.class))) {
                    throw new IllegalArgumentException(zzbe$$ExternalSyntheticOutline0.m("WorkflowConstruct type: ", workflowConstruct.getType().getKClass(), ", doesn't not match expected type: ", Reflection.getOrCreateKotlinClass(ProductDetailsDocumentWorkflowConstruct.class)));
                }
                WorkflowConstructTypeData data = workflowConstruct.getData();
                if (!(data instanceof ProductDetailsDocumentWorkflowConstruct)) {
                    data = null;
                }
                productDetailsDocumentWorkflowConstruct = (ProductDetailsDocumentWorkflowConstruct) data;
            }
            if (productDetailsDocumentWorkflowConstruct == null || (listListOf = productDetailsDocumentWorkflowConstruct.getProductsDetails()) == null) {
                RLog.e("ProductDetailsHelper", "ProductDetailsDocumentWorkflowConstruct missing productsDetails", (Throwable) null);
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(new ProductDetails((String) null, (Dimensions) null, (Image) null, (Integer) null, (List) null, 31, (DefaultConstructorMarker) null));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listListOf);
        }
        return arrayList2;
    }
}
