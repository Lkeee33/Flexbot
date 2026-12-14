package com.amazon.lastmile.mobile.workflow;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Toolbar.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/Toolbar;", "", "setMenuItems", "", "key", "menuItems", "", "Lcom/amazon/lastmile/mobile/workflow/MenuItem;", "clearMenuItems", "setTitle", "title", "", "clearTitle", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Toolbar {
    void clearMenuItems(Object key);

    void clearTitle(Object key);

    void setMenuItems(Object key, List<MenuItem> menuItems);

    void setTitle(Object key, String title);
}
