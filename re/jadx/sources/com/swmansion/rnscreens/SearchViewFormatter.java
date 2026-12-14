package com.swmansion.rnscreens;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.R;

/* JADX INFO: compiled from: SearchViewFormatter.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SearchViewFormatter {
    public Integer defaultTextColor;
    public Drawable defaultTintBackground;
    public CustomSearchView searchView;

    public final EditText getSearchEditText() {
        View viewFindViewById = this.searchView.findViewById(R.id.search_src_text);
        if (viewFindViewById instanceof EditText) {
            return (EditText) viewFindViewById;
        }
        return null;
    }
}
