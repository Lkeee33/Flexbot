package com.amazon.dispatcherwatchdog;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DispatcherWatchDog.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u001c\u0010\u0015\u001a\u00020\u00172\n\u0010\u0018\u001a\u00060\u0019j\u0002`\u001a2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\t\u0010\u001c\u001a\u00020\u0016HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/amazon/dispatcherwatchdog/TraceNode;", "", "children", "", "Ljava/lang/StackTraceElement;", "count", "", "(Ljava/util/Map;I)V", "getChildren", "()Ljava/util/Map;", "getCount", "()I", "setCount", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toJson", "", "", "json", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "name", "toString", "DispatcherWatchDog"}, k = 1, mv = {1, 4, 1})
public final /* data */ class TraceNode {
    private final Map<StackTraceElement, TraceNode> children;
    private int count;

    /* JADX WARN: Multi-variable type inference failed */
    public TraceNode() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public TraceNode(Map<StackTraceElement, TraceNode> children, int i2) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.children = children;
        this.count = i2;
    }

    public /* synthetic */ TraceNode(Map map, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new LinkedHashMap() : map, (i3 & 2) != 0 ? 0 : i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TraceNode copy$default(TraceNode traceNode, Map map, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            map = traceNode.children;
        }
        if ((i3 & 2) != 0) {
            i2 = traceNode.count;
        }
        return traceNode.copy(map, i2);
    }

    private final void toJson(StringBuilder json, String name) {
        ArrayList arrayList = new ArrayList(name.length());
        for (int i2 = 0; i2 < name.length(); i2++) {
            char cCharAt = name.charAt(i2);
            arrayList.add(cCharAt == '\\' ? "\\\\" : Character.valueOf(cCharAt));
        }
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("{\"name\":\"", CollectionsKt___CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null), "\",\"value\":");
        sbM.append(this.count);
        sbM.append(",\"children\":[");
        json.append(sbM.toString());
        boolean z2 = true;
        for (Map.Entry<StackTraceElement, TraceNode> entry : this.children.entrySet()) {
            if (z2) {
                z2 = false;
            } else {
                json.append(AbstractJsonLexerKt.COMMA);
            }
            TraceNode value = entry.getValue();
            String string = entry.getKey().toString();
            Intrinsics.checkNotNullExpressionValue(string, "it.key.toString()");
            value.toJson(json, string);
        }
        json.append("]}");
    }

    public final Map<StackTraceElement, TraceNode> component1() {
        return this.children;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final TraceNode copy(Map<StackTraceElement, TraceNode> children, int count) {
        Intrinsics.checkNotNullParameter(children, "children");
        return new TraceNode(children, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TraceNode)) {
            return false;
        }
        TraceNode traceNode = (TraceNode) other;
        return Intrinsics.areEqual(this.children, traceNode.children) && this.count == traceNode.count;
    }

    public final Map<StackTraceElement, TraceNode> getChildren() {
        return this.children;
    }

    public final int getCount() {
        return this.count;
    }

    public int hashCode() {
        Map<StackTraceElement, TraceNode> map = this.children;
        return Integer.hashCode(this.count) + ((map != null ? map.hashCode() : 0) * 31);
    }

    public final void setCount(int i2) {
        this.count = i2;
    }

    public final String toJson() {
        StringBuilder sb = new StringBuilder();
        toJson(sb, "root");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TraceNode(children=");
        sb.append(this.children);
        sb.append(", count=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.count, sb);
    }
}
