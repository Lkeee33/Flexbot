package androidx.lifecycle.viewmodel.navigation3;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewModelStoreNavEntryDecorator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0006J\b\u0010\f\u001a\u00020\u000bH\u0014R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/lifecycle/viewmodel/navigation3/EntryViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "owners", "", "", "Landroidx/lifecycle/ViewModelStore;", "viewModelStoreForKey", "key", "clearViewModelStoreOwnerForKey", "", "onCleared", "lifecycle-viewmodel-navigation3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class EntryViewModel extends ViewModel {
    private final Map<Object, ViewModelStore> owners = new LinkedHashMap();

    public final void clearViewModelStoreOwnerForKey(Object key) {
        ViewModelStore viewModelStoreRemove = this.owners.remove(key);
        if (viewModelStoreRemove != null) {
            viewModelStoreRemove.clear();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        Iterator<Map.Entry<Object, ViewModelStore>> it = this.owners.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
    }

    public final ViewModelStore viewModelStoreForKey(Object key) {
        Map<Object, ViewModelStore> map = this.owners;
        ViewModelStore viewModelStore = map.get(key);
        if (viewModelStore == null) {
            viewModelStore = new ViewModelStore();
            map.put(key, viewModelStore);
        }
        return viewModelStore;
    }
}
