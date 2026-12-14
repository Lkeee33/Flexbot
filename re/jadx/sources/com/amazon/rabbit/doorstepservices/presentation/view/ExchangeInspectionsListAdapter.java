package com.amazon.rabbit.doorstepservices.presentation.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;
import com.facebook.common.callercontext.ContextChain;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeInspectionsListAdapter.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\fH\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/view/ExchangeInspectionsListAdapter;", "Landroid/widget/BaseAdapter;", "context", "Landroid/content/Context;", "inspectionInstructions", "", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "layoutInflater", "Landroid/view/LayoutInflater;", "getCount", "", "getItem", "", ContextChain.TAG_INFRA, "getItemId", "", "getView", "Landroid/view/View;", "view", "viewGroup", "Landroid/view/ViewGroup;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExchangeInspectionsListAdapter extends BaseAdapter {
    private final List<String> inspectionInstructions;
    private final LayoutInflater layoutInflater;

    public ExchangeInspectionsListAdapter(Context context, List<String> inspectionInstructions) {
        Intrinsics.checkNotNullParameter(inspectionInstructions, "inspectionInstructions");
        this.inspectionInstructions = inspectionInstructions;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.inspectionInstructions.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return this.inspectionInstructions.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.layoutInflater.inflate(R.layout.exchange_verify_instruction_row, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
        }
        View viewFindViewById = view.findViewById(R.id.exchange_verify_instruction_index);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.amazon.meridian.text.MeridianText");
        ((MeridianText) viewFindViewById).setText(R.string.exchange_verify_instruction_index);
        View viewFindViewById2 = view.findViewById(R.id.exchange_verify_instruction_value);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type com.amazon.meridian.text.MeridianText");
        ((MeridianText) viewFindViewById2).setText(this.inspectionInstructions.get(i2));
        return view;
    }
}
