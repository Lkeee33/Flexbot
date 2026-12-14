package com.amazon.rabbit.android.components;

import a.c$$ExternalSyntheticOutline0;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.meridian.radiobutton.MeridianRadioButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.genericmessages.R;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.view.ViewExtensionsKt;
import com.facebook.react.uimanager.ViewProps;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadioListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001e\u001f B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0014H\u0016R0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/components/RadioListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListViewHolder;", "<init>", "()V", "newItems", "", "Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListItem;", "radioListItems", "getRadioListItems", "()Ljava/util/List;", "setRadioListItems", "(Ljava/util/List;)V", "clickListener", "Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListItemClickListener;", "getClickListener", "()Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListItemClickListener;", "setClickListener", "(Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListItemClickListener;)V", "getItemCount", "", "getItemId", "", ViewProps.POSITION, "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "viewHolder", "RadioListViewHolder", "RadioListItem", "RadioListItemClickListener", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RadioListAdapter extends RecyclerView.Adapter<RadioListViewHolder> {
    private RadioListItemClickListener clickListener;
    private List<RadioListItem> radioListItems = CollectionsKt__CollectionsKt.emptyList();

    /* JADX INFO: compiled from: RadioListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListItem;", "", "text", "", "answerId", "isChecked", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getAnswerId", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RadioListItem {
        private final String answerId;
        private final boolean isChecked;
        private final String text;

        public RadioListItem(String text, String answerId, boolean z2) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            this.text = text;
            this.answerId = answerId;
            this.isChecked = z2;
        }

        public static /* synthetic */ RadioListItem copy$default(RadioListItem radioListItem, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = radioListItem.text;
            }
            if ((i2 & 2) != 0) {
                str2 = radioListItem.answerId;
            }
            if ((i2 & 4) != 0) {
                z2 = radioListItem.isChecked;
            }
            return radioListItem.copy(str, str2, z2);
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

        public final RadioListItem copy(String text, String answerId, boolean isChecked) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            return new RadioListItem(text, answerId, isChecked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RadioListItem)) {
                return false;
            }
            RadioListItem radioListItem = (RadioListItem) other;
            return Intrinsics.areEqual(this.text, radioListItem.text) && Intrinsics.areEqual(this.answerId, radioListItem.answerId) && this.isChecked == radioListItem.isChecked;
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

        public String toString() {
            String str = this.text;
            String str2 = this.answerId;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RadioListItem(text=", str, ", answerId=", str2, ", isChecked="), this.isChecked, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RadioListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListItemClickListener;", "", "onItemClicked", "", "instructionId", "", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface RadioListItemClickListener {
        void onItemClicked(String instructionId);
    }

    /* JADX INFO: compiled from: RadioListAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/components/RadioListAdapter$RadioListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "listItemText", "Lcom/amazon/meridian/text/MeridianText;", "getListItemText", "()Lcom/amazon/meridian/text/MeridianText;", "radioButton", "Lcom/amazon/meridian/radiobutton/MeridianRadioButton;", "getRadioButton", "()Lcom/amazon/meridian/radiobutton/MeridianRadioButton;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RadioListViewHolder extends RecyclerView.ViewHolder {
        private final MeridianText listItemText;
        private final MeridianRadioButton radioButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RadioListViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.radio_button_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.listItemText = (MeridianText) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.radio_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.radioButton = (MeridianRadioButton) viewFindViewById2;
        }

        public final MeridianText getListItemText() {
            return this.listItemText;
        }

        public final MeridianRadioButton getRadioButton() {
            return this.radioButton;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateViewHolder$lambda$0(RadioListAdapter radioListAdapter, RadioListViewHolder radioListViewHolder, View view) {
        RadioListItemClickListener radioListItemClickListener = radioListAdapter.clickListener;
        if (radioListItemClickListener != null) {
            radioListItemClickListener.onItemClicked(radioListAdapter.radioListItems.get(radioListViewHolder.getAdapterPosition()).getAnswerId());
        }
    }

    public final RadioListItemClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.radioListItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    public final List<RadioListItem> getRadioListItems() {
        return this.radioListItems;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RadioListViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.getListItemText().setText(this.radioListItems.get(position).getText());
        viewHolder.getRadioButton().setChecked(this.radioListItems.get(position).isChecked());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RadioListViewHolder onCreateViewHolder(ViewGroup viewGroup, int position) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        RadioListViewHolder radioListViewHolder = new RadioListViewHolder(ViewExtensionsKt.inflate(viewGroup, R.layout.radio_list_item, false));
        radioListViewHolder.itemView.setOnClickListener(new RadioListAdapter$$ExternalSyntheticLambda0(0, this, radioListViewHolder));
        return radioListViewHolder;
    }

    public final void setClickListener(RadioListItemClickListener radioListItemClickListener) {
        this.clickListener = radioListItemClickListener;
    }

    public final void setRadioListItems(List<RadioListItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new RadioListItemDiffCallback(this.radioListItems, newItems));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.radioListItems = newItems;
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }
}
