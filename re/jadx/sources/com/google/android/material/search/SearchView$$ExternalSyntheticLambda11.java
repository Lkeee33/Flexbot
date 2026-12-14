package com.google.android.material.search;

import android.view.KeyEvent;
import android.widget.EditText;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda11(KeyEvent.Callback callback, int i2) {
        this.$r8$classId = i2;
        this.f$0 = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        KeyEvent.Callback callback = this.f$0;
        switch (i2) {
            case 0:
                SearchView searchView = (SearchView) callback;
                EditText editText = searchView.editText;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                ViewUtils.showKeyboard(editText, searchView.useWindowInsetsController);
                break;
            default:
                ((NavigationActivity) callback).lambda$onDetailDrawerDataReady$24();
                break;
        }
    }
}
