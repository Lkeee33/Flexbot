package com.amazon.geospatial.styles;

import com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessToastAlertEligibilityChecker;
import com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessUnlockToastAlertCallback;
import com.amazon.rabbit.android.accessinformation.toastalert.SecureAccessToastAlertFragment;
import com.amazon.rabbit.android.presentation.scan.ScanFragmentWithRecyclerView;
import com.amazon.rabbit.android.presentation.widget.tree.ItemNode;
import com.amazon.rabbit.android.presentation.widget.tree.TreeListAdapter;
import com.android.volley.Response;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class StyleServiceManager$$ExternalSyntheticLambda0 implements Response.Listener, SecureAccessToastAlertEligibilityChecker, TreeListAdapter.OnAdapterItemLongClickListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ StyleServiceManager$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessToastAlertEligibilityChecker
    public boolean canCurrentlyShowAlert() {
        return SecureAccessToastAlertFragment.createRouter$lambda$0((SecureAccessUnlockToastAlertCallback) this.f$0);
    }

    @Override // com.amazon.rabbit.android.presentation.widget.tree.TreeListAdapter.OnAdapterItemLongClickListener
    public boolean onAdapterItemLongClick(ItemNode itemNode) {
        return ((ScanFragmentWithRecyclerView) this.f$0).lambda$onResume$0(itemNode);
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(Object obj) {
        StyleServiceManager.generateRequest$lambda$0((StyleServiceManager.StyleCatalogUpdateListener) this.f$0, (String) obj);
    }
}
