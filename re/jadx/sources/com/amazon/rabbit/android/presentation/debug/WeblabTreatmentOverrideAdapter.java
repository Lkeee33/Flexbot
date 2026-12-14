package com.amazon.rabbit.android.presentation.debug;

import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.window.reflection.WindowExtensionsConstants;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.databinding.TreatmentOverrideListItemBinding;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.react.uimanager.ViewProps;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabTreatmentOverrideAdapter.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0003&'(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00182\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0013H\u0016J\u001a\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010\r2\b\u0010%\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/presentation/debug/WeblabTreatmentOverrideAdapter;", "Landroid/widget/BaseAdapter;", "mContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mOverrides", "", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "mOnOverrideEditedListener", "Lcom/amazon/rabbit/android/presentation/debug/WeblabTreatmentOverrideAdapter$OnOverrideEditedListener;", "mOnOverrideDeletedListener", "Lcom/amazon/rabbit/android/presentation/debug/WeblabTreatmentOverrideAdapter$OnOverrideDeletedListener;", "setData", "", "overrides", "", "getCount", "", "getItem", "", ContextChain.TAG_INFRA, "getOverride", "Landroid/util/Pair;", "getItemId", "", "getView", "Landroid/view/View;", "convertView", "container", "Landroid/view/ViewGroup;", "isEnabled", "", ViewProps.POSITION, "setOnRowClickListeners", "onOverrideDeletedListener", "onOverrideEditedListener", "OnOverrideDeletedListener", "OnOverrideEditedListener", "ViewHolder", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WeblabTreatmentOverrideAdapter extends BaseAdapter {
    public static final int $stable = 8;
    private final Context mContext;
    private OnOverrideDeletedListener mOnOverrideDeletedListener;
    private OnOverrideEditedListener mOnOverrideEditedListener;
    private final Map<WeblabId, String> mOverrides;

    /* JADX INFO: compiled from: WeblabTreatmentOverrideAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/debug/WeblabTreatmentOverrideAdapter$OnOverrideDeletedListener;", "", "onOverrideDeleted", "", "weblab", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnOverrideDeletedListener {
        void onOverrideDeleted(WeblabId weblab);
    }

    /* JADX INFO: compiled from: WeblabTreatmentOverrideAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/debug/WeblabTreatmentOverrideAdapter$OnOverrideEditedListener;", "", "onOverrideEdited", "", "weblab", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnOverrideEditedListener {
        void onOverrideEdited(WeblabId weblab);
    }

    /* JADX INFO: compiled from: WeblabTreatmentOverrideAdapter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/debug/WeblabTreatmentOverrideAdapter$ViewHolder;", "", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "deleteButton", "getDeleteButton", "()Landroid/view/View;", "setDeleteButton", "name", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "setName", "(Landroid/widget/TextView;)V", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "getTreatment", "setTreatment", WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroid/widget/LinearLayout;", "getLayout", "()Landroid/widget/LinearLayout;", "setLayout", "(Landroid/widget/LinearLayout;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewHolder {
        public static final int $stable = 8;
        private View deleteButton;
        private LinearLayout layout;
        private TextView name;
        private TextView treatment;

        public ViewHolder(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            TreatmentOverrideListItemBinding treatmentOverrideListItemBindingBind = TreatmentOverrideListItemBinding.bind(view);
            FrameLayout treatmentOverrideDelete = treatmentOverrideListItemBindingBind.treatmentOverrideDelete;
            Intrinsics.checkNotNullExpressionValue(treatmentOverrideDelete, "treatmentOverrideDelete");
            this.deleteButton = treatmentOverrideDelete;
            MeridianText treatmentOverrideName = treatmentOverrideListItemBindingBind.treatmentOverrideName;
            Intrinsics.checkNotNullExpressionValue(treatmentOverrideName, "treatmentOverrideName");
            this.name = treatmentOverrideName;
            MeridianText treatmentOverrideTreatment = treatmentOverrideListItemBindingBind.treatmentOverrideTreatment;
            Intrinsics.checkNotNullExpressionValue(treatmentOverrideTreatment, "treatmentOverrideTreatment");
            this.treatment = treatmentOverrideTreatment;
            LinearLayout treatmentOverrideLayout = treatmentOverrideListItemBindingBind.treatmentOverrideLayout;
            Intrinsics.checkNotNullExpressionValue(treatmentOverrideLayout, "treatmentOverrideLayout");
            this.layout = treatmentOverrideLayout;
        }

        public final View getDeleteButton() {
            return this.deleteButton;
        }

        public final LinearLayout getLayout() {
            return this.layout;
        }

        public final TextView getName() {
            return this.name;
        }

        public final TextView getTreatment() {
            return this.treatment;
        }

        public final void setDeleteButton(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.deleteButton = view;
        }

        public final void setLayout(LinearLayout linearLayout) {
            Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
            this.layout = linearLayout;
        }

        public final void setName(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.name = textView;
        }

        public final void setTreatment(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.treatment = textView;
        }
    }

    public WeblabTreatmentOverrideAdapter(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mOverrides = new LinkedHashMap();
    }

    private final Pair<WeblabId, String> getOverride(int i2) {
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Attempting to fetch a negative indexed override");
        }
        int i3 = 0;
        for (Map.Entry<WeblabId, String> entry : this.mOverrides.entrySet()) {
            WeblabId key = entry.getKey();
            String value = entry.getValue();
            if (i3 == i2) {
                return new Pair<>(key, value);
            }
            i3++;
        }
        throw new IndexOutOfBoundsException("Attempting to fetch a weblab with an unknown index");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$0(WeblabTreatmentOverrideAdapter weblabTreatmentOverrideAdapter, Pair pair, View view) {
        OnOverrideEditedListener onOverrideEditedListener = weblabTreatmentOverrideAdapter.mOnOverrideEditedListener;
        if (onOverrideEditedListener != null) {
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            onOverrideEditedListener.onOverrideEdited((WeblabId) first);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$1(WeblabTreatmentOverrideAdapter weblabTreatmentOverrideAdapter, Pair pair, View view) {
        OnOverrideDeletedListener onOverrideDeletedListener = weblabTreatmentOverrideAdapter.mOnOverrideDeletedListener;
        if (onOverrideDeletedListener != null) {
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            onOverrideDeletedListener.onOverrideDeleted((WeblabId) first);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mOverrides.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return getOverride(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View convertView, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        if (convertView == null) {
            convertView = layoutInflaterFrom.inflate(R.layout.treatment_override_list_item, container, false);
        }
        final Pair<WeblabId, String> override = getOverride(i2);
        Intrinsics.checkNotNull(convertView);
        ViewHolder viewHolder = new ViewHolder(convertView);
        viewHolder.getName().setText(override.first.toString());
        viewHolder.getTreatment().setText(this.mOverrides.get(override.first));
        viewHolder.getLayout().setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.debug.WeblabTreatmentOverrideAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeblabTreatmentOverrideAdapter.getView$lambda$0(this.f$0, override, view);
            }
        });
        viewHolder.getDeleteButton().setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.debug.WeblabTreatmentOverrideAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeblabTreatmentOverrideAdapter.getView$lambda$1(this.f$0, override, view);
            }
        });
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return true;
    }

    public final void setData(Map<WeblabId, String> overrides) {
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        this.mOverrides.clear();
        this.mOverrides.putAll(overrides);
        notifyDataSetChanged();
    }

    public final void setOnRowClickListeners(OnOverrideDeletedListener onOverrideDeletedListener, OnOverrideEditedListener onOverrideEditedListener) {
        this.mOnOverrideEditedListener = onOverrideEditedListener;
        this.mOnOverrideDeletedListener = onOverrideDeletedListener;
    }
}
