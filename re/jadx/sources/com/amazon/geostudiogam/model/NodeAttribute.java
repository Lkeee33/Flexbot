package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NodeAttribute.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010)\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006-"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeAttribute;", "", "Lcom/amazon/geostudiogam/model/NodeAttribute$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/NodeAttribute$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/NodeAttribute;", "", "Lcom/amazon/geostudiogam/model/ToolsAttribute;", "attributeList", "Ljava/util/List;", "getAttributeList", "()Ljava/util/List;", "attributeName", "Ljava/lang/String;", "getAttributeName", "customerSourceTableFitToLoad", "Ljava/lang/Boolean;", "getCustomerSourceTableFitToLoad", "()Ljava/lang/Boolean;", "showFriendlySourceName", "getShowFriendlySourceName", "Lcom/amazon/geostudiogam/model/NodeType;", "sourceAttributeType", "Lcom/amazon/geostudiogam/model/NodeType;", "getSourceAttributeType", "()Lcom/amazon/geostudiogam/model/NodeType;", "unmappedUnit", "getUnmappedUnit", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NodeAttribute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<ToolsAttribute> attributeList;
    private final String attributeName;
    private final Boolean customerSourceTableFitToLoad;
    private final Boolean showFriendlySourceName;
    private final NodeType sourceAttributeType;
    private final Boolean unmappedUnit;

    /* JADX INFO: compiled from: NodeAttribute.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010'\u001a\u00020\u0005H\u0001J\r\u0010(\u001a\u00020\u0000H\u0000¢\u0006\u0002\b)R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019¨\u0006*"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeAttribute$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/NodeAttribute;", "(Lcom/amazon/geostudiogam/model/NodeAttribute;)V", "attributeList", "", "Lcom/amazon/geostudiogam/model/ToolsAttribute;", "getAttributeList", "()Ljava/util/List;", "setAttributeList", "(Ljava/util/List;)V", "attributeName", "", "getAttributeName", "()Ljava/lang/String;", "setAttributeName", "(Ljava/lang/String;)V", "customerSourceTableFitToLoad", "", "getCustomerSourceTableFitToLoad", "()Ljava/lang/Boolean;", "setCustomerSourceTableFitToLoad", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "showFriendlySourceName", "getShowFriendlySourceName", "setShowFriendlySourceName", "sourceAttributeType", "Lcom/amazon/geostudiogam/model/NodeType;", "getSourceAttributeType", "()Lcom/amazon/geostudiogam/model/NodeType;", "setSourceAttributeType", "(Lcom/amazon/geostudiogam/model/NodeType;)V", "unmappedUnit", "getUnmappedUnit", "setUnmappedUnit", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<ToolsAttribute> attributeList;
        private String attributeName;
        private Boolean customerSourceTableFitToLoad;
        private Boolean showFriendlySourceName;
        private NodeType sourceAttributeType;
        private Boolean unmappedUnit;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(NodeAttribute x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.attributeList = x2.getAttributeList();
            this.attributeName = x2.getAttributeName();
            this.customerSourceTableFitToLoad = x2.getCustomerSourceTableFitToLoad();
            this.showFriendlySourceName = x2.getShowFriendlySourceName();
            this.sourceAttributeType = x2.getSourceAttributeType();
            this.unmappedUnit = x2.getUnmappedUnit();
        }

        public final NodeAttribute build() {
            return new NodeAttribute(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final List<ToolsAttribute> getAttributeList() {
            return this.attributeList;
        }

        public final String getAttributeName() {
            return this.attributeName;
        }

        public final Boolean getCustomerSourceTableFitToLoad() {
            return this.customerSourceTableFitToLoad;
        }

        public final Boolean getShowFriendlySourceName() {
            return this.showFriendlySourceName;
        }

        public final NodeType getSourceAttributeType() {
            return this.sourceAttributeType;
        }

        public final Boolean getUnmappedUnit() {
            return this.unmappedUnit;
        }

        public final void setAttributeList(List<ToolsAttribute> list) {
            this.attributeList = list;
        }

        public final void setAttributeName(String str) {
            this.attributeName = str;
        }

        public final void setCustomerSourceTableFitToLoad(Boolean bool) {
            this.customerSourceTableFitToLoad = bool;
        }

        public final void setShowFriendlySourceName(Boolean bool) {
            this.showFriendlySourceName = bool;
        }

        public final void setSourceAttributeType(NodeType nodeType) {
            this.sourceAttributeType = nodeType;
        }

        public final void setUnmappedUnit(Boolean bool) {
            this.unmappedUnit = bool;
        }
    }

    /* JADX INFO: compiled from: NodeAttribute.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/NodeAttribute$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/NodeAttribute$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/NodeAttribute;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/NodeAttribute;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NodeAttribute invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private NodeAttribute(Builder builder) {
        this.attributeList = builder.getAttributeList();
        this.attributeName = builder.getAttributeName();
        this.customerSourceTableFitToLoad = builder.getCustomerSourceTableFitToLoad();
        this.showFriendlySourceName = builder.getShowFriendlySourceName();
        this.sourceAttributeType = builder.getSourceAttributeType();
        this.unmappedUnit = builder.getUnmappedUnit();
    }

    public /* synthetic */ NodeAttribute(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ NodeAttribute copy$default(NodeAttribute nodeAttribute, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.NodeAttribute.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(nodeAttribute);
        block.invoke(builder);
        return builder.build();
    }

    public final NodeAttribute copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || NodeAttribute.class != other.getClass()) {
            return false;
        }
        NodeAttribute nodeAttribute = (NodeAttribute) other;
        return Intrinsics.areEqual(this.attributeList, nodeAttribute.attributeList) && Intrinsics.areEqual(this.attributeName, nodeAttribute.attributeName) && Intrinsics.areEqual(this.customerSourceTableFitToLoad, nodeAttribute.customerSourceTableFitToLoad) && Intrinsics.areEqual(this.showFriendlySourceName, nodeAttribute.showFriendlySourceName) && Intrinsics.areEqual(this.sourceAttributeType, nodeAttribute.sourceAttributeType) && Intrinsics.areEqual(this.unmappedUnit, nodeAttribute.unmappedUnit);
    }

    public final List<ToolsAttribute> getAttributeList() {
        return this.attributeList;
    }

    public final String getAttributeName() {
        return this.attributeName;
    }

    public final Boolean getCustomerSourceTableFitToLoad() {
        return this.customerSourceTableFitToLoad;
    }

    public final Boolean getShowFriendlySourceName() {
        return this.showFriendlySourceName;
    }

    public final NodeType getSourceAttributeType() {
        return this.sourceAttributeType;
    }

    public final Boolean getUnmappedUnit() {
        return this.unmappedUnit;
    }

    public int hashCode() {
        List<ToolsAttribute> list = this.attributeList;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.attributeName;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.customerSourceTableFitToLoad;
        int iHashCode3 = (iHashCode2 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        Boolean bool2 = this.showFriendlySourceName;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0)) * 31;
        NodeType nodeType = this.sourceAttributeType;
        int iHashCode5 = (iHashCode4 + (nodeType != null ? nodeType.hashCode() : 0)) * 31;
        Boolean bool3 = this.unmappedUnit;
        return iHashCode5 + (bool3 != null ? Boolean.hashCode(bool3.booleanValue()) : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NodeAttribute(");
        AttributeData$$ExternalSyntheticOutline0.m("attributeList=", ",", sb, this.attributeList);
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attributeName=", this.attributeName, ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("customerSourceTableFitToLoad=", this.customerSourceTableFitToLoad, ",", sb);
        AddressSuggestion$$ExternalSyntheticOutline0.m("showFriendlySourceName=", this.showFriendlySourceName, ",", sb);
        sb.append("sourceAttributeType=" + this.sourceAttributeType + ",");
        sb.append("unmappedUnit=" + this.unmappedUnit);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
