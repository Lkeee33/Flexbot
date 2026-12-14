package com.amazon.rabbit.android.presentation.help;

import android.content.Context;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import com.amazon.rabbit.android.data.config.FaqEntry;
import com.amazon.rabbit.android.presentation.help.view.FaqAnswerView;
import com.amazon.rabbit.android.presentation.help.view.FaqQuestionView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class FaqAdapter extends BaseExpandableListAdapter {
    private final Context mContext;
    private List<FaqEntry> mFaqEntries = new ArrayList();
    private boolean[] mItemExpanded;

    public FaqAdapter(Context context, List<FaqEntry> list) {
        this.mContext = context;
        setData(list);
    }

    public String getAnswer(int i2) {
        String str = this.mFaqEntries.get(i2).answer;
        return str == null ? "" : str;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i2, int i3) {
        return getAnswer(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i2, int i3) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i2, int i3, boolean z2, View view, ViewGroup viewGroup) {
        FaqAnswerView faqAnswerView = view == null ? new FaqAnswerView(this.mContext) : (FaqAnswerView) view;
        faqAnswerView.setAnswerText(Html.fromHtml(getAnswer(i2)));
        return faqAnswerView;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i2) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i2) {
        return getQuestion(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.mFaqEntries.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i2, boolean z2, View view, ViewGroup viewGroup) {
        FaqQuestionView faqQuestionView = view == null ? new FaqQuestionView(this.mContext) : (FaqQuestionView) view;
        boolean z3 = z2 != this.mItemExpanded[i2];
        faqQuestionView.setDividerVisible(i2 != 0);
        faqQuestionView.setQuestionText(getQuestion(i2));
        faqQuestionView.setExpanded(z2, z3);
        this.mItemExpanded[i2] = z2;
        return faqQuestionView;
    }

    public String getQuestion(int i2) {
        String str = this.mFaqEntries.get(i2).question;
        return str == null ? "" : str;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i2, int i3) {
        return false;
    }

    public void setData(List<FaqEntry> list) {
        this.mFaqEntries = list;
        this.mItemExpanded = new boolean[list.size()];
        notifyDataSetChanged();
    }
}
