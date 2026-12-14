package com.amazon.rabbit.android.components;

import a.c$$ExternalSyntheticOutline0;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.rabbit.android.genericmessages.R;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.view.ViewExtensionsKt;
import com.facebook.react.uimanager.ViewProps;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001c\u001d\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0014H\u0016R0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/components/CheckListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListViewHolder;", "<init>", "()V", "newItems", "", "Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListItem;", "checkListItems", "getCheckListItems", "()Ljava/util/List;", "setCheckListItems", "(Ljava/util/List;)V", "clickListener", "Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListItemClickListener;", "getClickListener", "()Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListItemClickListener;", "setClickListener", "(Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListItemClickListener;)V", "getItemCount", "", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", ViewProps.POSITION, "onBindViewHolder", "", "viewHolder", "CheckListViewHolder", "CheckListItem", "CheckListItemClickListener", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckListAdapter extends RecyclerView.Adapter<CheckListViewHolder> {
    private List<CheckListItem> checkListItems = CollectionsKt__CollectionsKt.emptyList();
    private CheckListItemClickListener clickListener;

    /* JADX INFO: compiled from: CheckListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListItem;", "", "text", "", "answerId", "isChecked", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getAnswerId", "()Z", "setChecked", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckListItem {
        private final String answerId;
        private boolean isChecked;
        private final String text;

        public CheckListItem(String text, String answerId, boolean z2) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            this.text = text;
            this.answerId = answerId;
            this.isChecked = z2;
        }

        public static /* synthetic */ CheckListItem copy$default(CheckListItem checkListItem, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = checkListItem.text;
            }
            if ((i2 & 2) != 0) {
                str2 = checkListItem.answerId;
            }
            if ((i2 & 4) != 0) {
                z2 = checkListItem.isChecked;
            }
            return checkListItem.copy(str, str2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAnswerId() {
            return this.answerId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        public final CheckListItem copy(String text, String answerId, boolean isChecked) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            return new CheckListItem(text, answerId, isChecked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckListItem)) {
                return false;
            }
            CheckListItem checkListItem = (CheckListItem) other;
            return Intrinsics.areEqual(this.text, checkListItem.text) && Intrinsics.areEqual(this.answerId, checkListItem.answerId) && this.isChecked == checkListItem.isChecked;
        }

        public final String getAnswerId() {
            return this.answerId;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isChecked) + c$$ExternalSyntheticOutline0.m(this.text.hashCode() * 31, 31, this.answerId);
        }

        public final boolean isChecked() {
            return this.isChecked;
        }

        public final void setChecked(boolean z2) {
            this.isChecked = z2;
        }

        public String toString() {
            String str = this.text;
            String str2 = this.answerId;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("CheckListItem(text=", str, ", answerId=", str2, ", isChecked="), this.isChecked, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CheckListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListItemClickListener;", "", "onItemClicked", "", "instructionId", "", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface CheckListItemClickListener {
        void onItemClicked(String instructionId);
    }

    /* JADX INFO: compiled from: CheckListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/components/CheckListAdapter$CheckListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "checkbox", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "getCheckbox", "()Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckListViewHolder extends RecyclerView.ViewHolder {
        private final MeridianCheckbox checkbox;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckListViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.checkbox);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.checkbox = (MeridianCheckbox) viewFindViewById;
        }

        public final MeridianCheckbox getCheckbox() {
            return this.checkbox;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateViewHolder$lambda$0(CheckListAdapter checkListAdapter, CheckListViewHolder checkListViewHolder, View view) {
        CheckListItemClickListener checkListItemClickListener = checkListAdapter.clickListener;
        if (checkListItemClickListener != null) {
            checkListItemClickListener.onItemClicked(checkListAdapter.checkListItems.get(checkListViewHolder.getAdapterPosition()).getAnswerId());
        }
    }

    public final List<CheckListItem> getCheckListItems() {
        return this.checkListItems;
    }

    public final CheckListItemClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.checkListItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CheckListViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.getCheckbox().setText(this.checkListItems.get(position).getText());
        viewHolder.getCheckbox().setChecked(this.checkListItems.get(position).isChecked());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CheckListViewHolder onCreateViewHolder(ViewGroup viewGroup, int position) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        CheckListViewHolder checkListViewHolder = new CheckListViewHolder(ViewExtensionsKt.inflate(viewGroup, R.layout.checklist_item, false));
        checkListViewHolder.itemView.setOnClickListener(new CheckListAdapter$$ExternalSyntheticLambda0(0, this, checkListViewHolder));
        return checkListViewHolder;
    }

    public final void setCheckListItems(List<CheckListItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new CheckListItemDiffCallback(this.checkListItems, newItems));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.checkListItems = newItems;
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    public final void setClickListener(CheckListItemClickListener checkListItemClickListener) {
        this.clickListener = checkListItemClickListener;
    }
}
