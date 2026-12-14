package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.pvr.ImageData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0007\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001d\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0007HÆ\u0003J\u001d\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0007HÆ\u0003J\u0089\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u00072\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0007HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R%\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ItemWorkflowInformation;", "", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "workflow", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Workflow;", "imageUrls", "", "", "imageDataMap", "Lcom/amazon/pvr/ImageData;", "itemDataDocument", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ItemDataDocument;", "itemWorkflowTitle", "nodes", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Node;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Workflow;Ljava/util/Map;Ljava/util/Map;Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ItemDataDocument;Ljava/lang/String;Ljava/util/Map;)V", "getItemId", "()Ljava/lang/String;", "getWorkflow", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Workflow;", "getImageUrls", "()Ljava/util/Map;", "getImageDataMap", "getItemDataDocument", "()Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ItemDataDocument;", "getItemWorkflowTitle", "getNodes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItemWorkflowInformation {
    private final Map<String, List<ImageData>> imageDataMap;
    private final Map<String, List<String>> imageUrls;
    private final ItemDataDocument itemDataDocument;
    private final String itemId;
    private final String itemWorkflowTitle;
    private final Map<String, Node> nodes;
    private final Workflow workflow;

    /* JADX WARN: Multi-variable type inference failed */
    public ItemWorkflowInformation(String itemId, Workflow workflow, Map<String, ? extends List<String>> map, Map<String, ? extends List<ImageData>> map2, ItemDataDocument itemDataDocument, String str, Map<String, Node> nodes) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.itemId = itemId;
        this.workflow = workflow;
        this.imageUrls = map;
        this.imageDataMap = map2;
        this.itemDataDocument = itemDataDocument;
        this.itemWorkflowTitle = str;
        this.nodes = nodes;
    }

    public /* synthetic */ ItemWorkflowInformation(String str, Workflow workflow, Map map, Map map2, ItemDataDocument itemDataDocument, String str2, Map map3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, workflow, map, (i2 & 8) != 0 ? null : map2, itemDataDocument, str2, map3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemWorkflowInformation copy$default(ItemWorkflowInformation itemWorkflowInformation, String str, Workflow workflow, Map map, Map map2, ItemDataDocument itemDataDocument, String str2, Map map3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = itemWorkflowInformation.itemId;
        }
        if ((i2 & 2) != 0) {
            workflow = itemWorkflowInformation.workflow;
        }
        if ((i2 & 4) != 0) {
            map = itemWorkflowInformation.imageUrls;
        }
        if ((i2 & 8) != 0) {
            map2 = itemWorkflowInformation.imageDataMap;
        }
        if ((i2 & 16) != 0) {
            itemDataDocument = itemWorkflowInformation.itemDataDocument;
        }
        if ((i2 & 32) != 0) {
            str2 = itemWorkflowInformation.itemWorkflowTitle;
        }
        if ((i2 & 64) != 0) {
            map3 = itemWorkflowInformation.nodes;
        }
        String str3 = str2;
        Map map4 = map3;
        ItemDataDocument itemDataDocument2 = itemDataDocument;
        Map map5 = map;
        return itemWorkflowInformation.copy(str, workflow, map5, map2, itemDataDocument2, str3, map4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Workflow getWorkflow() {
        return this.workflow;
    }

    public final Map<String, List<String>> component3() {
        return this.imageUrls;
    }

    public final Map<String, List<ImageData>> component4() {
        return this.imageDataMap;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ItemDataDocument getItemDataDocument() {
        return this.itemDataDocument;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItemWorkflowTitle() {
        return this.itemWorkflowTitle;
    }

    public final Map<String, Node> component7() {
        return this.nodes;
    }

    public final ItemWorkflowInformation copy(String itemId, Workflow workflow, Map<String, ? extends List<String>> imageUrls, Map<String, ? extends List<ImageData>> imageDataMap, ItemDataDocument itemDataDocument, String itemWorkflowTitle, Map<String, Node> nodes) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        return new ItemWorkflowInformation(itemId, workflow, imageUrls, imageDataMap, itemDataDocument, itemWorkflowTitle, nodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemWorkflowInformation)) {
            return false;
        }
        ItemWorkflowInformation itemWorkflowInformation = (ItemWorkflowInformation) other;
        return Intrinsics.areEqual(this.itemId, itemWorkflowInformation.itemId) && Intrinsics.areEqual(this.workflow, itemWorkflowInformation.workflow) && Intrinsics.areEqual(this.imageUrls, itemWorkflowInformation.imageUrls) && Intrinsics.areEqual(this.imageDataMap, itemWorkflowInformation.imageDataMap) && Intrinsics.areEqual(this.itemDataDocument, itemWorkflowInformation.itemDataDocument) && Intrinsics.areEqual(this.itemWorkflowTitle, itemWorkflowInformation.itemWorkflowTitle) && Intrinsics.areEqual(this.nodes, itemWorkflowInformation.nodes);
    }

    public final Map<String, List<ImageData>> getImageDataMap() {
        return this.imageDataMap;
    }

    public final Map<String, List<String>> getImageUrls() {
        return this.imageUrls;
    }

    public final ItemDataDocument getItemDataDocument() {
        return this.itemDataDocument;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemWorkflowTitle() {
        return this.itemWorkflowTitle;
    }

    public final Map<String, Node> getNodes() {
        return this.nodes;
    }

    public final Workflow getWorkflow() {
        return this.workflow;
    }

    public int hashCode() {
        int iHashCode = this.itemId.hashCode() * 31;
        Workflow workflow = this.workflow;
        int iHashCode2 = (iHashCode + (workflow == null ? 0 : workflow.hashCode())) * 31;
        Map<String, List<String>> map = this.imageUrls;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, List<ImageData>> map2 = this.imageDataMap;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        ItemDataDocument itemDataDocument = this.itemDataDocument;
        int iHashCode5 = (iHashCode4 + (itemDataDocument == null ? 0 : itemDataDocument.hashCode())) * 31;
        String str = this.itemWorkflowTitle;
        return this.nodes.hashCode() + ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.itemId;
        Workflow workflow = this.workflow;
        Map<String, List<String>> map = this.imageUrls;
        Map<String, List<ImageData>> map2 = this.imageDataMap;
        ItemDataDocument itemDataDocument = this.itemDataDocument;
        String str2 = this.itemWorkflowTitle;
        Map<String, Node> map3 = this.nodes;
        StringBuilder sb = new StringBuilder("ItemWorkflowInformation(itemId=");
        sb.append(str);
        sb.append(", workflow=");
        sb.append(workflow);
        sb.append(", imageUrls=");
        sb.append(map);
        sb.append(", imageDataMap=");
        sb.append(map2);
        sb.append(", itemDataDocument=");
        sb.append(itemDataDocument);
        sb.append(", itemWorkflowTitle=");
        sb.append(str2);
        sb.append(", nodes=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map3, sb);
    }
}
