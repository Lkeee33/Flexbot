package com.amazon.rabbit.android.chrome.adapters;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.sync.SyncFragment;
import com.amazon.rabbit.chrome.contracts.ChromeSyncFragmentFactory;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChromeSyncFragmentFactoryImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/chrome/adapters/ChromeSyncFragmentFactoryImpl;", "Lcom/amazon/rabbit/chrome/contracts/ChromeSyncFragmentFactory;", "<init>", "()V", "create", "Landroidx/fragment/app/Fragment;", "syncOperation", "", "retryOnFail", "", "fragmentTag", "", "getFragmentTag", "()Ljava/lang/String;", "containerViewId", "getContainerViewId", "()I", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChromeSyncFragmentFactoryImpl implements ChromeSyncFragmentFactory {
    public static final int $stable = 0;
    private final String fragmentTag = SyncFragment.TAG;
    private final int containerViewId = R.id.activity_frame_layout;

    @Inject
    public ChromeSyncFragmentFactoryImpl() {
    }

    @Override // com.amazon.rabbit.chrome.contracts.ChromeSyncFragmentFactory
    public Fragment create(int syncOperation, boolean retryOnFail) {
        return SyncFragment.Companion.newInstance$default(SyncFragment.INSTANCE, syncOperation, retryOnFail, false, 4, null);
    }

    @Override // com.amazon.rabbit.chrome.contracts.ChromeSyncFragmentFactory
    public int getContainerViewId() {
        return this.containerViewId;
    }

    @Override // com.amazon.rabbit.chrome.contracts.ChromeSyncFragmentFactory
    public String getFragmentTag() {
        return this.fragmentTag;
    }
}
