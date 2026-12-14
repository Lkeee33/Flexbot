package com.amazon.apollo.flex.scheduling.graphql.models.type;

import com.apollographql.apollo3.api.ObjectType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerListCategoryHeaderRow.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/ContainerListCategoryHeaderRow;", "", "<init>", "()V", "Companion", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContainerListCategoryHeaderRow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ObjectType type;

    /* JADX INFO: compiled from: ContainerListCategoryHeaderRow.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/ContainerListCategoryHeaderRow$Companion;", "", "<init>", "()V", "type", "Lcom/apollographql/apollo3/api/ObjectType;", "getType", "()Lcom/apollographql/apollo3/api/ObjectType;", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ObjectType getType() {
            return ContainerListCategoryHeaderRow.type;
        }
    }

    static {
        Intrinsics.checkNotNullParameter("ContainerListCategoryHeaderRow", "name");
        type = new ObjectType("ContainerListCategoryHeaderRow", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }
}
