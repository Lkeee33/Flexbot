package com.swmansion.rnscreens.gamma.tabs.appearance;

import android.R;
import android.annotation.SuppressLint;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsAppearanceApplicator.kt */
/* JADX INFO: loaded from: classes19.dex */
@SuppressLint({"PrivateResource"})
public final class TabsAppearanceApplicator {
    public static final Companion Companion = new Companion(0);
    public static final String TAG = "TabsAppearanceApplicator";
    public final BottomNavigationView bottomNavigationView;
    public final int[][] states;

    /* JADX INFO: compiled from: TabsAppearanceApplicator.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearanceApplicator$Companion;", "", "<init>", "()V", "TAG", "", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public TabsAppearanceApplicator(BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "bottomNavigationView");
        this.bottomNavigationView = bottomNavigationView;
        this.states = new int[][]{new int[]{-16842910}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_focused}, new int[0]};
    }
}
