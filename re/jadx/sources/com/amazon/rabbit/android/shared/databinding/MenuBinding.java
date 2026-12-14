package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.badge.MeridianBadge;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.meridian.icon.MeridianIconButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.android.shared.view.VirtualIdUserPhotoDrawerView;

/* JADX INFO: loaded from: classes11.dex */
public final class MenuBinding implements ViewBinding {

    @NonNull
    public final MeridianText clearFtuxSharedPrefs;

    @NonNull
    public final LinearLayout drawerMenuItemsList;

    @NonNull
    public final MeridianText gamification;

    @NonNull
    public final MeridianText menuActivityhub;

    @NonNull
    public final MeridianText menuAdaptiveGuardrailsSync;

    @NonNull
    public final MeridianText menuAnr;

    @NonNull
    public final MeridianText menuAppPlatformDemo;

    @NonNull
    public final MeridianIconButton menuCloseIcon;

    @NonNull
    public final MeridianText menuConnectDevice;

    @NonNull
    public final MeridianText menuConnectVehicle;

    @NonNull
    public final MeridianText menuCrashApp;

    @NonNull
    public final MeridianText menuCrashOnWtf;

    @NonNull
    public final MeridianText menuCurrentStop;

    @NonNull
    public final MeridianText menuDastandings;

    @NonNull
    public final MeridianText menuDebugConfig;

    @NonNull
    public final MeridianText menuDumpHeap;

    @NonNull
    public final LinearLayout menuDynamicItems;

    @NonNull
    public final MeridianText menuEarnings;

    @NonNull
    public final MeridianText menuEndWork;

    @NonNull
    public final MeridianText menuExitTraining;

    @NonNull
    public final MeridianText menuFakeLocation;

    @NonNull
    public final MeridianText menuFeedback;

    @NonNull
    public final MeridianText menuFirmProject;

    @NonNull
    public final ConstraintLayout menuHeader;

    @NonNull
    public final MeridianText menuHealthcareSubsidy;

    @NonNull
    public final MeridianText menuHelp;

    @NonNull
    public final MeridianText menuHome;

    @NonNull
    public final MeridianDivider menuInternalFeaturesDivider;

    @NonNull
    public final LinearLayout menuItemsList;

    @NonNull
    public final MeridianText menuKyc;

    @NonNull
    public final MeridianText menuLaunchDocument;

    @NonNull
    public final MeridianText menuLeakCanary;

    @NonNull
    public final MeridianText menuLearningportal;

    @NonNull
    public final MeridianText menuLightningFastStateMachineDemos;

    @NonNull
    public final MeridianText menuLogNetworkTraffic;

    @NonNull
    public final MeridianText menuManualPickup;

    @NonNull
    public final MeridianText menuMapsToggle;

    @NonNull
    public final MeridianText menuMessagebusConnection;

    @NonNull
    public final MeridianText menuMethodTracing;

    @NonNull
    public final MeridianText menuNativeCrashApp;

    @NonNull
    public final MeridianText menuNews;

    @NonNull
    public final ConstraintLayout menuNewsfeedBadgeLayout;

    @NonNull
    public final MeridianText menuNotificationsDebug;

    @NonNull
    public final MeridianText menuOffers;

    @NonNull
    public final MeridianText menuOlsenDemo;

    @NonNull
    public final MeridianText menuPendingCash;

    @NonNull
    public final VirtualIdUserPhotoDrawerView menuPersonIconFrame;

    @NonNull
    public final MeridianText menuPrepareMpos;

    @NonNull
    public final MeridianText menuProfiler;

    @NonNull
    public final MeridianText menuRoutePartners;

    @NonNull
    public final MeridianText menuSchedule;

    @NonNull
    public final MeridianText menuSettings;

    @NonNull
    public final MeridianText menuSrecon;

    @NonNull
    public final MeridianText menuStateMachineDemos;

    @NonNull
    public final MeridianText menuTestBadCountryGuess;

    @NonNull
    public final MeridianText menuTestUnsupportedGeocoderCountry;

    @NonNull
    public final MeridianText menuTodaysItinerary;

    @NonNull
    public final MeridianText menuTrainingSignout;

    @NonNull
    public final MeridianText menuTransporterNameTextview;

    @NonNull
    public final MeridianText menuVideos;

    @NonNull
    public final MeridianText menuWeblabs;

    @NonNull
    public final MeridianText menuWebviewEnvironmentText;

    @NonNull
    public final ConstraintLayout menuWebviewLayout;

    @NonNull
    public final MeridianText menuWebviewText;

    @NonNull
    public final LinearLayout profileInformationView;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ScrollView scrollViewMenu;

    @NonNull
    public final MeridianBadge unreadNewsBadge;

    private MenuBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull MeridianText meridianText5, @NonNull MeridianText meridianText6, @NonNull MeridianIconButton meridianIconButton, @NonNull MeridianText meridianText7, @NonNull MeridianText meridianText8, @NonNull MeridianText meridianText9, @NonNull MeridianText meridianText10, @NonNull MeridianText meridianText11, @NonNull MeridianText meridianText12, @NonNull MeridianText meridianText13, @NonNull MeridianText meridianText14, @NonNull LinearLayout linearLayout3, @NonNull MeridianText meridianText15, @NonNull MeridianText meridianText16, @NonNull MeridianText meridianText17, @NonNull MeridianText meridianText18, @NonNull MeridianText meridianText19, @NonNull MeridianText meridianText20, @NonNull ConstraintLayout constraintLayout, @NonNull MeridianText meridianText21, @NonNull MeridianText meridianText22, @NonNull MeridianText meridianText23, @NonNull MeridianDivider meridianDivider, @NonNull LinearLayout linearLayout4, @NonNull MeridianText meridianText24, @NonNull MeridianText meridianText25, @NonNull MeridianText meridianText26, @NonNull MeridianText meridianText27, @NonNull MeridianText meridianText28, @NonNull MeridianText meridianText29, @NonNull MeridianText meridianText30, @NonNull MeridianText meridianText31, @NonNull MeridianText meridianText32, @NonNull MeridianText meridianText33, @NonNull MeridianText meridianText34, @NonNull MeridianText meridianText35, @NonNull ConstraintLayout constraintLayout2, @NonNull MeridianText meridianText36, @NonNull MeridianText meridianText37, @NonNull MeridianText meridianText38, @NonNull MeridianText meridianText39, @NonNull VirtualIdUserPhotoDrawerView virtualIdUserPhotoDrawerView, @NonNull MeridianText meridianText40, @NonNull MeridianText meridianText41, @NonNull MeridianText meridianText42, @NonNull MeridianText meridianText43, @NonNull MeridianText meridianText44, @NonNull MeridianText meridianText45, @NonNull MeridianText meridianText46, @NonNull MeridianText meridianText47, @NonNull MeridianText meridianText48, @NonNull MeridianText meridianText49, @NonNull MeridianText meridianText50, @NonNull MeridianText meridianText51, @NonNull MeridianText meridianText52, @NonNull MeridianText meridianText53, @NonNull MeridianText meridianText54, @NonNull ConstraintLayout constraintLayout3, @NonNull MeridianText meridianText55, @NonNull LinearLayout linearLayout5, @NonNull ScrollView scrollView, @NonNull MeridianBadge meridianBadge) {
        this.rootView = linearLayout;
        this.clearFtuxSharedPrefs = meridianText;
        this.drawerMenuItemsList = linearLayout2;
        this.gamification = meridianText2;
        this.menuActivityhub = meridianText3;
        this.menuAdaptiveGuardrailsSync = meridianText4;
        this.menuAnr = meridianText5;
        this.menuAppPlatformDemo = meridianText6;
        this.menuCloseIcon = meridianIconButton;
        this.menuConnectDevice = meridianText7;
        this.menuConnectVehicle = meridianText8;
        this.menuCrashApp = meridianText9;
        this.menuCrashOnWtf = meridianText10;
        this.menuCurrentStop = meridianText11;
        this.menuDastandings = meridianText12;
        this.menuDebugConfig = meridianText13;
        this.menuDumpHeap = meridianText14;
        this.menuDynamicItems = linearLayout3;
        this.menuEarnings = meridianText15;
        this.menuEndWork = meridianText16;
        this.menuExitTraining = meridianText17;
        this.menuFakeLocation = meridianText18;
        this.menuFeedback = meridianText19;
        this.menuFirmProject = meridianText20;
        this.menuHeader = constraintLayout;
        this.menuHealthcareSubsidy = meridianText21;
        this.menuHelp = meridianText22;
        this.menuHome = meridianText23;
        this.menuInternalFeaturesDivider = meridianDivider;
        this.menuItemsList = linearLayout4;
        this.menuKyc = meridianText24;
        this.menuLaunchDocument = meridianText25;
        this.menuLeakCanary = meridianText26;
        this.menuLearningportal = meridianText27;
        this.menuLightningFastStateMachineDemos = meridianText28;
        this.menuLogNetworkTraffic = meridianText29;
        this.menuManualPickup = meridianText30;
        this.menuMapsToggle = meridianText31;
        this.menuMessagebusConnection = meridianText32;
        this.menuMethodTracing = meridianText33;
        this.menuNativeCrashApp = meridianText34;
        this.menuNews = meridianText35;
        this.menuNewsfeedBadgeLayout = constraintLayout2;
        this.menuNotificationsDebug = meridianText36;
        this.menuOffers = meridianText37;
        this.menuOlsenDemo = meridianText38;
        this.menuPendingCash = meridianText39;
        this.menuPersonIconFrame = virtualIdUserPhotoDrawerView;
        this.menuPrepareMpos = meridianText40;
        this.menuProfiler = meridianText41;
        this.menuRoutePartners = meridianText42;
        this.menuSchedule = meridianText43;
        this.menuSettings = meridianText44;
        this.menuSrecon = meridianText45;
        this.menuStateMachineDemos = meridianText46;
        this.menuTestBadCountryGuess = meridianText47;
        this.menuTestUnsupportedGeocoderCountry = meridianText48;
        this.menuTodaysItinerary = meridianText49;
        this.menuTrainingSignout = meridianText50;
        this.menuTransporterNameTextview = meridianText51;
        this.menuVideos = meridianText52;
        this.menuWeblabs = meridianText53;
        this.menuWebviewEnvironmentText = meridianText54;
        this.menuWebviewLayout = constraintLayout3;
        this.menuWebviewText = meridianText55;
        this.profileInformationView = linearLayout5;
        this.scrollViewMenu = scrollView;
        this.unreadNewsBadge = meridianBadge;
    }

    @NonNull
    public static MenuBinding bind(@NonNull View view) {
        int i2 = R.id.clear_ftux_shared_prefs;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.drawer_menu_items_list;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.gamification;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.menu_activityhub;
                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText3 != null) {
                        i2 = R.id.menu_adaptive_guardrails_sync;
                        MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText4 != null) {
                            i2 = R.id.menu_anr;
                            MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText5 != null) {
                                i2 = R.id.menu_app_platform_demo;
                                MeridianText meridianText6 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText6 != null) {
                                    i2 = R.id.menu_close_icon;
                                    MeridianIconButton meridianIconButton = (MeridianIconButton) ViewBindings.findChildViewById(view, i2);
                                    if (meridianIconButton != null) {
                                        i2 = R.id.menu_connect_device;
                                        MeridianText meridianText7 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                        if (meridianText7 != null) {
                                            i2 = R.id.menu_connect_vehicle;
                                            MeridianText meridianText8 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                            if (meridianText8 != null) {
                                                i2 = R.id.menu_crash_app;
                                                MeridianText meridianText9 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                if (meridianText9 != null) {
                                                    i2 = R.id.menu_crash_on_wtf;
                                                    MeridianText meridianText10 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                    if (meridianText10 != null) {
                                                        i2 = R.id.menu_current_stop;
                                                        MeridianText meridianText11 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                        if (meridianText11 != null) {
                                                            i2 = R.id.menu_dastandings;
                                                            MeridianText meridianText12 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                            if (meridianText12 != null) {
                                                                i2 = R.id.menu_debug_config;
                                                                MeridianText meridianText13 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                if (meridianText13 != null) {
                                                                    i2 = R.id.menu_dump_heap;
                                                                    MeridianText meridianText14 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                    if (meridianText14 != null) {
                                                                        i2 = R.id.menu_dynamic_items;
                                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                                                        if (linearLayout2 != null) {
                                                                            i2 = R.id.menu_earnings;
                                                                            MeridianText meridianText15 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                            if (meridianText15 != null) {
                                                                                i2 = R.id.menu_end_work;
                                                                                MeridianText meridianText16 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                if (meridianText16 != null) {
                                                                                    i2 = R.id.menu_exit_training;
                                                                                    MeridianText meridianText17 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                    if (meridianText17 != null) {
                                                                                        i2 = R.id.menu_fake_location;
                                                                                        MeridianText meridianText18 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                        if (meridianText18 != null) {
                                                                                            i2 = R.id.menu_feedback;
                                                                                            MeridianText meridianText19 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                            if (meridianText19 != null) {
                                                                                                i2 = R.id.menu_firm_project;
                                                                                                MeridianText meridianText20 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                if (meridianText20 != null) {
                                                                                                    i2 = R.id.menu_header;
                                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                                                                                    if (constraintLayout != null) {
                                                                                                        i2 = R.id.menu_healthcare_subsidy;
                                                                                                        MeridianText meridianText21 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                        if (meridianText21 != null) {
                                                                                                            i2 = R.id.menu_help;
                                                                                                            MeridianText meridianText22 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                            if (meridianText22 != null) {
                                                                                                                i2 = R.id.menu_home;
                                                                                                                MeridianText meridianText23 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                if (meridianText23 != null) {
                                                                                                                    i2 = R.id.menu_internal_features_divider;
                                                                                                                    MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
                                                                                                                    if (meridianDivider != null) {
                                                                                                                        i2 = R.id.menu_items_list;
                                                                                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                                                                                                        if (linearLayout3 != null) {
                                                                                                                            i2 = R.id.menu_kyc;
                                                                                                                            MeridianText meridianText24 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                            if (meridianText24 != null) {
                                                                                                                                i2 = R.id.menu_launch_document;
                                                                                                                                MeridianText meridianText25 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                if (meridianText25 != null) {
                                                                                                                                    i2 = R.id.menu_leak_canary;
                                                                                                                                    MeridianText meridianText26 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                    if (meridianText26 != null) {
                                                                                                                                        i2 = R.id.menu_learningportal;
                                                                                                                                        MeridianText meridianText27 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                        if (meridianText27 != null) {
                                                                                                                                            i2 = R.id.menu_lightning_fast_state_machine_demos;
                                                                                                                                            MeridianText meridianText28 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                            if (meridianText28 != null) {
                                                                                                                                                i2 = R.id.menu_log_network_traffic;
                                                                                                                                                MeridianText meridianText29 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                if (meridianText29 != null) {
                                                                                                                                                    i2 = R.id.menu_manual_pickup;
                                                                                                                                                    MeridianText meridianText30 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                    if (meridianText30 != null) {
                                                                                                                                                        i2 = R.id.menu_maps_toggle;
                                                                                                                                                        MeridianText meridianText31 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                        if (meridianText31 != null) {
                                                                                                                                                            i2 = R.id.menu_messagebus_connection;
                                                                                                                                                            MeridianText meridianText32 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                            if (meridianText32 != null) {
                                                                                                                                                                i2 = R.id.menu_method_tracing;
                                                                                                                                                                MeridianText meridianText33 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                if (meridianText33 != null) {
                                                                                                                                                                    i2 = R.id.menu_native_crash_app;
                                                                                                                                                                    MeridianText meridianText34 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                    if (meridianText34 != null) {
                                                                                                                                                                        i2 = R.id.menu_news;
                                                                                                                                                                        MeridianText meridianText35 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                        if (meridianText35 != null) {
                                                                                                                                                                            i2 = R.id.menu_newsfeed_badge_layout;
                                                                                                                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                            if (constraintLayout2 != null) {
                                                                                                                                                                                i2 = R.id.menu_notifications_debug;
                                                                                                                                                                                MeridianText meridianText36 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                if (meridianText36 != null) {
                                                                                                                                                                                    i2 = R.id.menu_offers;
                                                                                                                                                                                    MeridianText meridianText37 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                    if (meridianText37 != null) {
                                                                                                                                                                                        i2 = R.id.menu_olsen_demo;
                                                                                                                                                                                        MeridianText meridianText38 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                        if (meridianText38 != null) {
                                                                                                                                                                                            i2 = R.id.menu_pending_cash;
                                                                                                                                                                                            MeridianText meridianText39 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                            if (meridianText39 != null) {
                                                                                                                                                                                                i2 = R.id.menu_person_icon_frame;
                                                                                                                                                                                                VirtualIdUserPhotoDrawerView virtualIdUserPhotoDrawerView = (VirtualIdUserPhotoDrawerView) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                if (virtualIdUserPhotoDrawerView != null) {
                                                                                                                                                                                                    i2 = R.id.menu_prepare_mpos;
                                                                                                                                                                                                    MeridianText meridianText40 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                    if (meridianText40 != null) {
                                                                                                                                                                                                        i2 = R.id.menu_profiler;
                                                                                                                                                                                                        MeridianText meridianText41 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                        if (meridianText41 != null) {
                                                                                                                                                                                                            i2 = R.id.menu_route_partners;
                                                                                                                                                                                                            MeridianText meridianText42 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                            if (meridianText42 != null) {
                                                                                                                                                                                                                i2 = R.id.menu_schedule;
                                                                                                                                                                                                                MeridianText meridianText43 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                if (meridianText43 != null) {
                                                                                                                                                                                                                    i2 = R.id.menu_settings;
                                                                                                                                                                                                                    MeridianText meridianText44 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                    if (meridianText44 != null) {
                                                                                                                                                                                                                        i2 = R.id.menu_srecon;
                                                                                                                                                                                                                        MeridianText meridianText45 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                        if (meridianText45 != null) {
                                                                                                                                                                                                                            i2 = R.id.menu_state_machine_demos;
                                                                                                                                                                                                                            MeridianText meridianText46 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                            if (meridianText46 != null) {
                                                                                                                                                                                                                                i2 = R.id.menu_test_bad_country_guess;
                                                                                                                                                                                                                                MeridianText meridianText47 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                if (meridianText47 != null) {
                                                                                                                                                                                                                                    i2 = R.id.menu_test_unsupported_geocoder_country;
                                                                                                                                                                                                                                    MeridianText meridianText48 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                    if (meridianText48 != null) {
                                                                                                                                                                                                                                        i2 = R.id.menu_todays_itinerary;
                                                                                                                                                                                                                                        MeridianText meridianText49 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                        if (meridianText49 != null) {
                                                                                                                                                                                                                                            i2 = R.id.menu_training_signout;
                                                                                                                                                                                                                                            MeridianText meridianText50 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                            if (meridianText50 != null) {
                                                                                                                                                                                                                                                i2 = R.id.menu_transporter_name_textview;
                                                                                                                                                                                                                                                MeridianText meridianText51 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                if (meridianText51 != null) {
                                                                                                                                                                                                                                                    i2 = R.id.menu_videos;
                                                                                                                                                                                                                                                    MeridianText meridianText52 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                    if (meridianText52 != null) {
                                                                                                                                                                                                                                                        i2 = R.id.menu_weblabs;
                                                                                                                                                                                                                                                        MeridianText meridianText53 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                        if (meridianText53 != null) {
                                                                                                                                                                                                                                                            i2 = R.id.menu_webview_environment_text;
                                                                                                                                                                                                                                                            MeridianText meridianText54 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                            if (meridianText54 != null) {
                                                                                                                                                                                                                                                                i2 = R.id.menu_webview_layout;
                                                                                                                                                                                                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                                if (constraintLayout3 != null) {
                                                                                                                                                                                                                                                                    i2 = R.id.menu_webview_text;
                                                                                                                                                                                                                                                                    MeridianText meridianText55 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                                    if (meridianText55 != null) {
                                                                                                                                                                                                                                                                        i2 = R.id.profile_information_view;
                                                                                                                                                                                                                                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                                        if (linearLayout4 != null) {
                                                                                                                                                                                                                                                                            i2 = R.id.scroll_view_menu;
                                                                                                                                                                                                                                                                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                                            if (scrollView != null) {
                                                                                                                                                                                                                                                                                i2 = R.id.unread_news_badge;
                                                                                                                                                                                                                                                                                MeridianBadge meridianBadge = (MeridianBadge) ViewBindings.findChildViewById(view, i2);
                                                                                                                                                                                                                                                                                if (meridianBadge != null) {
                                                                                                                                                                                                                                                                                    return new MenuBinding((LinearLayout) view, meridianText, linearLayout, meridianText2, meridianText3, meridianText4, meridianText5, meridianText6, meridianIconButton, meridianText7, meridianText8, meridianText9, meridianText10, meridianText11, meridianText12, meridianText13, meridianText14, linearLayout2, meridianText15, meridianText16, meridianText17, meridianText18, meridianText19, meridianText20, constraintLayout, meridianText21, meridianText22, meridianText23, meridianDivider, linearLayout3, meridianText24, meridianText25, meridianText26, meridianText27, meridianText28, meridianText29, meridianText30, meridianText31, meridianText32, meridianText33, meridianText34, meridianText35, constraintLayout2, meridianText36, meridianText37, meridianText38, meridianText39, virtualIdUserPhotoDrawerView, meridianText40, meridianText41, meridianText42, meridianText43, meridianText44, meridianText45, meridianText46, meridianText47, meridianText48, meridianText49, meridianText50, meridianText51, meridianText52, meridianText53, meridianText54, constraintLayout3, meridianText55, linearLayout4, scrollView, meridianBadge);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static MenuBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MenuBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.menu, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
