package com.amplifyframework.devmenu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.amplifyframework.core.R;

/* JADX INFO: loaded from: classes18.dex */
public final class DevMenuMainFragment extends Fragment {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreateView$0(View view) {
        Navigation.findNavController(view).navigate(R.id.show_env_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreateView$1(View view) {
        Navigation.findNavController(view).navigate(R.id.show_device_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreateView$2(View view) {
        Navigation.findNavController(view).navigate(R.id.show_logs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreateView$3(View view) {
        Navigation.findNavController(view).navigate(R.id.show_file_issue);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dev_menu_fragment_main, viewGroup, false);
        viewInflate.findViewById(R.id.env_button).setOnClickListener(new DevMenuMainFragment$$ExternalSyntheticLambda0());
        viewInflate.findViewById(R.id.device_button).setOnClickListener(new DevMenuMainFragment$$ExternalSyntheticLambda1());
        viewInflate.findViewById(R.id.logs_button).setOnClickListener(new DevMenuMainFragment$$ExternalSyntheticLambda2());
        viewInflate.findViewById(R.id.file_issue_button).setOnClickListener(new DevMenuMainFragment$$ExternalSyntheticLambda3());
        return viewInflate;
    }
}
