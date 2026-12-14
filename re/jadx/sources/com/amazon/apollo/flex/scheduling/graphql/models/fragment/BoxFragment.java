package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.datastore.appsync.ModelWithMetadataAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BoxFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/BoxFragment;", "", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/BoxFragment$View;", "views", "", "boxID", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/BoxFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getViews", "Ljava/lang/String;", "getBoxID", "View", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BoxFragment {
    private final String boxID;
    private final List<View> views;

    /* JADX INFO: compiled from: BoxFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/BoxFragment$View;", "", ModelWithMetadataAdapter.TYPE_NAME, "", "containerViewFragment", "Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;", "<init>", "(Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;)V", "get__typename", "()Ljava/lang/String;", "getContainerViewFragment", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerViewFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class View {
        private final String __typename;
        private final ContainerViewFragment containerViewFragment;

        public View(String __typename, ContainerViewFragment containerViewFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(containerViewFragment, "containerViewFragment");
            this.__typename = __typename;
            this.containerViewFragment = containerViewFragment;
        }

        public static /* synthetic */ View copy$default(View view, String str, ContainerViewFragment containerViewFragment, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = view.__typename;
            }
            if ((i2 & 2) != 0) {
                containerViewFragment = view.containerViewFragment;
            }
            return view.copy(str, containerViewFragment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ContainerViewFragment getContainerViewFragment() {
            return this.containerViewFragment;
        }

        public final View copy(String __typename, ContainerViewFragment containerViewFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(containerViewFragment, "containerViewFragment");
            return new View(__typename, containerViewFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof View)) {
                return false;
            }
            View view = (View) other;
            return Intrinsics.areEqual(this.__typename, view.__typename) && Intrinsics.areEqual(this.containerViewFragment, view.containerViewFragment);
        }

        public final ContainerViewFragment getContainerViewFragment() {
            return this.containerViewFragment;
        }

        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return this.containerViewFragment.hashCode() + (this.__typename.hashCode() * 31);
        }

        public String toString() {
            return "View(__typename=" + this.__typename + ", containerViewFragment=" + this.containerViewFragment + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public BoxFragment(List<View> views, String boxID) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(boxID, "boxID");
        this.views = views;
        this.boxID = boxID;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BoxFragment copy$default(BoxFragment boxFragment, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = boxFragment.views;
        }
        if ((i2 & 2) != 0) {
            str = boxFragment.boxID;
        }
        return boxFragment.copy(list, str);
    }

    public final List<View> component1() {
        return this.views;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBoxID() {
        return this.boxID;
    }

    public final BoxFragment copy(List<View> views, String boxID) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(boxID, "boxID");
        return new BoxFragment(views, boxID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxFragment)) {
            return false;
        }
        BoxFragment boxFragment = (BoxFragment) other;
        return Intrinsics.areEqual(this.views, boxFragment.views) && Intrinsics.areEqual(this.boxID, boxFragment.boxID);
    }

    public final String getBoxID() {
        return this.boxID;
    }

    public final List<View> getViews() {
        return this.views;
    }

    public int hashCode() {
        return this.boxID.hashCode() + (this.views.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("BoxFragment(views=", ", boxID=", this.boxID, CrashDetailKeys.CLOSED_PARENTHESIS, this.views);
    }
}
