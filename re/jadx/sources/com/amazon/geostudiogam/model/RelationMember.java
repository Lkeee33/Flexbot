package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RelationMember.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"Lcom/amazon/geostudiogam/model/RelationMember;", "", "Lcom/amazon/geostudiogam/model/RelationMember$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/RelationMember$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/RelationMember;", "ref", "Ljava/lang/String;", "getRef", ViewProps.ROLE, "getRole", "Lcom/amazon/geostudiogam/model/ElementType;", "type", "Lcom/amazon/geostudiogam/model/ElementType;", "getType", "()Lcom/amazon/geostudiogam/model/ElementType;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RelationMember {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String ref;
    private final String role;
    private final ElementType type;

    /* JADX INFO: compiled from: RelationMember.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0005H\u0001J\r\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/amazon/geostudiogam/model/RelationMember$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/RelationMember;", "(Lcom/amazon/geostudiogam/model/RelationMember;)V", "ref", "", "getRef", "()Ljava/lang/String;", "setRef", "(Ljava/lang/String;)V", ViewProps.ROLE, "getRole", "setRole", "type", "Lcom/amazon/geostudiogam/model/ElementType;", "getType", "()Lcom/amazon/geostudiogam/model/ElementType;", "setType", "(Lcom/amazon/geostudiogam/model/ElementType;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String ref;
        private String role;
        private ElementType type;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(RelationMember x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.ref = x2.getRef();
            this.role = x2.getRole();
            this.type = x2.getType();
        }

        public final RelationMember build() {
            return new RelationMember(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getRef() {
            return this.ref;
        }

        public final String getRole() {
            return this.role;
        }

        public final ElementType getType() {
            return this.type;
        }

        public final void setRef(String str) {
            this.ref = str;
        }

        public final void setRole(String str) {
            this.role = str;
        }

        public final void setType(ElementType elementType) {
            this.type = elementType;
        }
    }

    /* JADX INFO: compiled from: RelationMember.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/RelationMember$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/RelationMember$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/RelationMember;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/RelationMember;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RelationMember invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private RelationMember(Builder builder) {
        this.ref = builder.getRef();
        this.role = builder.getRole();
        this.type = builder.getType();
    }

    public /* synthetic */ RelationMember(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ RelationMember copy$default(RelationMember relationMember, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.RelationMember.copy.1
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
        Builder builder = new Builder(relationMember);
        block.invoke(builder);
        return builder.build();
    }

    public final RelationMember copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || RelationMember.class != other.getClass()) {
            return false;
        }
        RelationMember relationMember = (RelationMember) other;
        return Intrinsics.areEqual(this.ref, relationMember.ref) && Intrinsics.areEqual(this.role, relationMember.role) && Intrinsics.areEqual(this.type, relationMember.type);
    }

    public final String getRef() {
        return this.ref;
    }

    public final String getRole() {
        return this.role;
    }

    public final ElementType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.ref;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.role;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ElementType elementType = this.type;
        return iHashCode2 + (elementType != null ? elementType.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RelationMember(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "ref=", this.ref, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "role=", this.role, ",");
        sb.append("type=" + this.type);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
