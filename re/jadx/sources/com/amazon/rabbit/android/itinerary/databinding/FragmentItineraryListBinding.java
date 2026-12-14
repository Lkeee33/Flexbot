package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.alert.MeridianAlert;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.widget.SearchBar;
import com.amazon.rds.pillbadge.RDSPillBadge;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentItineraryListBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout fragmentItineraryList;

    @NonNull
    public final MeridianAlert itineraryAlert;

    @NonNull
    public final LinearLayout itineraryCompactToolbar;

    @NonNull
    public final RDSPillBadge itineraryCompactToolbarIronhidePillBadge;

    @NonNull
    public final MeridianIcon itineraryCompactToolbarRefresh;

    @NonNull
    public final ImageView itineraryCompactToolbarScan;

    @NonNull
    public final MeridianIcon itineraryCompactToolbarSearch;

    @NonNull
    public final RDSPillBadge itineraryListIronhidePillBadge;

    @NonNull
    public final ListView itineraryListView;

    @NonNull
    public final MeridianAlert itineraryRecyclerAlert;

    @NonNull
    public final RecyclerView itineraryRecyclerView;

    @NonNull
    public final MeridianIcon itineraryRefresh;

    @NonNull
    public final SearchBar itinerarySearch;

    @NonNull
    public final RelativeLayout itinerarySearchContainer;

    @NonNull
    public final MeridianText itinerarySearchText;

    @NonNull
    public final MeridianText itinerarySearchTextTitle;

    @NonNull
    public final LinearLayout itinerarySearchTextView;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentItineraryListBinding(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull MeridianAlert meridianAlert, @NonNull LinearLayout linearLayout, @NonNull RDSPillBadge rDSPillBadge, @NonNull MeridianIcon meridianIcon, @NonNull ImageView imageView, @NonNull MeridianIcon meridianIcon2, @NonNull RDSPillBadge rDSPillBadge2, @NonNull ListView listView, @NonNull MeridianAlert meridianAlert2, @NonNull RecyclerView recyclerView, @NonNull MeridianIcon meridianIcon3, @NonNull SearchBar searchBar, @NonNull RelativeLayout relativeLayout3, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull LinearLayout linearLayout2) {
        this.rootView = relativeLayout;
        this.fragmentItineraryList = relativeLayout2;
        this.itineraryAlert = meridianAlert;
        this.itineraryCompactToolbar = linearLayout;
        this.itineraryCompactToolbarIronhidePillBadge = rDSPillBadge;
        this.itineraryCompactToolbarRefresh = meridianIcon;
        this.itineraryCompactToolbarScan = imageView;
        this.itineraryCompactToolbarSearch = meridianIcon2;
        this.itineraryListIronhidePillBadge = rDSPillBadge2;
        this.itineraryListView = listView;
        this.itineraryRecyclerAlert = meridianAlert2;
        this.itineraryRecyclerView = recyclerView;
        this.itineraryRefresh = meridianIcon3;
        this.itinerarySearch = searchBar;
        this.itinerarySearchContainer = relativeLayout3;
        this.itinerarySearchText = meridianText;
        this.itinerarySearchTextTitle = meridianText2;
        this.itinerarySearchTextView = linearLayout2;
    }

    @NonNull
    public static FragmentItineraryListBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i2 = R.id.itinerary_alert;
        MeridianAlert meridianAlert = (MeridianAlert) ViewBindings.findChildViewById(view, i2);
        if (meridianAlert != null) {
            i2 = R.id.itinerary_compact_toolbar;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.itinerary_compact_toolbar_ironhide_pill_badge;
                RDSPillBadge rDSPillBadge = (RDSPillBadge) ViewBindings.findChildViewById(view, i2);
                if (rDSPillBadge != null) {
                    i2 = R.id.itinerary_compact_toolbar_refresh;
                    MeridianIcon meridianIcon = (MeridianIcon) ViewBindings.findChildViewById(view, i2);
                    if (meridianIcon != null) {
                        i2 = R.id.itinerary_compact_toolbar_scan;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView != null) {
                            i2 = R.id.itinerary_compact_toolbar_search;
                            MeridianIcon meridianIcon2 = (MeridianIcon) ViewBindings.findChildViewById(view, i2);
                            if (meridianIcon2 != null) {
                                i2 = R.id.itinerary_list_ironhide_pill_badge;
                                RDSPillBadge rDSPillBadge2 = (RDSPillBadge) ViewBindings.findChildViewById(view, i2);
                                if (rDSPillBadge2 != null) {
                                    i2 = R.id.itinerary_list_view;
                                    ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
                                    if (listView != null) {
                                        i2 = R.id.itinerary_recycler_alert;
                                        MeridianAlert meridianAlert2 = (MeridianAlert) ViewBindings.findChildViewById(view, i2);
                                        if (meridianAlert2 != null) {
                                            i2 = R.id.itinerary_recycler_view;
                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                                            if (recyclerView != null) {
                                                i2 = R.id.itinerary_refresh;
                                                MeridianIcon meridianIcon3 = (MeridianIcon) ViewBindings.findChildViewById(view, i2);
                                                if (meridianIcon3 != null) {
                                                    i2 = R.id.itinerary_search;
                                                    SearchBar searchBar = (SearchBar) ViewBindings.findChildViewById(view, i2);
                                                    if (searchBar != null) {
                                                        i2 = R.id.itinerary_search_container;
                                                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                                                        if (relativeLayout2 != null) {
                                                            i2 = R.id.itinerary_search_text;
                                                            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                            if (meridianText != null) {
                                                                i2 = R.id.itinerary_search_text_title;
                                                                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                if (meridianText2 != null) {
                                                                    i2 = R.id.itinerary_search_text_view;
                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                                                    if (linearLayout2 != null) {
                                                                        return new FragmentItineraryListBinding(relativeLayout, relativeLayout, meridianAlert, linearLayout, rDSPillBadge, meridianIcon, imageView, meridianIcon2, rDSPillBadge2, listView, meridianAlert2, recyclerView, meridianIcon3, searchBar, relativeLayout2, meridianText, meridianText2, linearLayout2);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentItineraryListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentItineraryListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_itinerary_list, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
