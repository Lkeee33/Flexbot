package com.google.androidbrowserhelper.trusted;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityDisplayMode;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class LauncherActivityMetadata {
    private static final int DEFAULT_COLOR_ID = 17170443;
    private static final int DEFAULT_DIVIDER_COLOR_ID = 17170445;
    private static final String METADATA_ADDITIONAL_TRUSTED_ORIGINS = "android.support.customtabs.trusted.ADDITIONAL_TRUSTED_ORIGINS";
    private static final String METADATA_DEFAULT_URL = "android.support.customtabs.trusted.DEFAULT_URL";
    private static final String METADATA_DISPLAY_MODE = "android.support.customtabs.trusted.DISPLAY_MODE";
    private static final String METADATA_FALLBACK_STRATEGY = "android.support.customtabs.trusted.FALLBACK_STRATEGY";
    private static final String METADATA_FILE_PROVIDER_AUTHORITY = "android.support.customtabs.trusted.FILE_PROVIDER_AUTHORITY";
    private static final String METADATA_NAVIGATION_BAR_COLOR_DARK_ID = "android.support.customtabs.trusted.NAVIGATION_BAR_COLOR_DARK";
    private static final String METADATA_NAVIGATION_BAR_COLOR_ID = "android.support.customtabs.trusted.NAVIGATION_BAR_COLOR";
    private static final String METADATA_NAVIGATION_BAR_DIVIDER_COLOR_DARK_ID = "androix.browser.trusted.NAVIGATION_BAR_DIVIDER_COLOR_DARK";
    private static final String METADATA_NAVIGATION_BAR_DIVIDER_COLOR_ID = "androix.browser.trusted.NAVIGATION_BAR_DIVIDER_COLOR";
    private static final String METADATA_SCREEN_ORIENTATION = "android.support.customtabs.trusted.SCREEN_ORIENTATION";
    private static final String METADATA_SHARE_TARGET = "android.support.customtabs.trusted.METADATA_SHARE_TARGET";
    private static final String METADATA_SPLASH_IMAGE_DRAWABLE_ID = "android.support.customtabs.trusted.SPLASH_IMAGE_DRAWABLE";
    private static final String METADATA_SPLASH_SCREEN_BACKGROUND_COLOR = "android.support.customtabs.trusted.SPLASH_SCREEN_BACKGROUND_COLOR";
    private static final String METADATA_SPLASH_SCREEN_FADE_OUT_DURATION = "android.support.customtabs.trusted.SPLASH_SCREEN_FADE_OUT_DURATION";
    private static final String METADATA_STATUS_BAR_COLOR_DARK_ID = "android.support.customtabs.trusted.STATUS_BAR_COLOR_DARK";
    private static final String METADATA_STATUS_BAR_COLOR_ID = "android.support.customtabs.trusted.STATUS_BAR_COLOR";
    private static final String TAG = "LauncherActivityMetadata";

    @Nullable
    public final List<String> additionalTrustedOrigins;

    @Nullable
    public final String defaultUrl;
    public final TrustedWebActivityDisplayMode displayMode;

    @Nullable
    public final String fallbackStrategyType;

    @Nullable
    public final String fileProviderAuthority;
    public final int navigationBarColorDarkId;
    public final int navigationBarColorId;
    public final int navigationBarDividerColorDarkId;
    public final int navigationBarDividerColorId;
    public final int screenOrientation;

    @Nullable
    public final String shareTarget;
    public final int splashImageDrawableId;
    public final int splashScreenBackgroundColorId;
    public final int splashScreenFadeOutDurationMillis;
    public final int statusBarColorDarkId;
    public final int statusBarColorId;

    /* JADX WARN: Code duplicated, block: B:8:0x0092  */
    public LauncherActivityMetadata(@NonNull Bundle bundle, @NonNull Resources resources) {
        int i2;
        this.defaultUrl = bundle.getString(METADATA_DEFAULT_URL);
        int i3 = bundle.getInt(METADATA_STATUS_BAR_COLOR_ID, 17170443);
        this.statusBarColorId = i3;
        this.statusBarColorDarkId = bundle.getInt(METADATA_STATUS_BAR_COLOR_DARK_ID, i3);
        int i4 = bundle.getInt(METADATA_NAVIGATION_BAR_COLOR_ID, 17170443);
        this.navigationBarColorId = i4;
        this.navigationBarColorDarkId = bundle.getInt(METADATA_NAVIGATION_BAR_COLOR_DARK_ID, i4);
        this.navigationBarDividerColorId = bundle.getInt(METADATA_NAVIGATION_BAR_DIVIDER_COLOR_ID, 17170445);
        this.navigationBarDividerColorDarkId = bundle.getInt(METADATA_NAVIGATION_BAR_DIVIDER_COLOR_DARK_ID, i4);
        this.splashImageDrawableId = bundle.getInt(METADATA_SPLASH_IMAGE_DRAWABLE_ID, 0);
        this.splashScreenBackgroundColorId = bundle.getInt(METADATA_SPLASH_SCREEN_BACKGROUND_COLOR, 17170443);
        this.fileProviderAuthority = bundle.getString(METADATA_FILE_PROVIDER_AUTHORITY);
        this.splashScreenFadeOutDurationMillis = bundle.getInt(METADATA_SPLASH_SCREEN_FADE_OUT_DURATION, 0);
        if (bundle.containsKey(METADATA_ADDITIONAL_TRUSTED_ORIGINS)) {
            this.additionalTrustedOrigins = Arrays.asList(resources.getStringArray(bundle.getInt(METADATA_ADDITIONAL_TRUSTED_ORIGINS)));
        } else {
            this.additionalTrustedOrigins = null;
        }
        this.fallbackStrategyType = bundle.getString(METADATA_FALLBACK_STRATEGY);
        this.displayMode = getDisplayMode(bundle);
        String string = bundle.getString(METADATA_SCREEN_ORIENTATION);
        if (string != null) {
            i2 = 7;
            switch (string) {
                case "portrait-primary":
                    i2 = 1;
                    break;
                case "landscape-secondary":
                    i2 = 4;
                    break;
                case "any":
                    i2 = 5;
                    break;
                case "portrait":
                    break;
                case "landscape":
                    i2 = 6;
                    break;
                case "natural":
                    i2 = 8;
                    break;
                case "landscape-primary":
                    i2 = 3;
                    break;
                case "portrait-secondary":
                    i2 = 2;
                    break;
                default:
                    i2 = 0;
                    break;
            }
        } else {
            i2 = 0;
        }
        this.screenOrientation = i2;
        int i5 = bundle.getInt(METADATA_SHARE_TARGET, 0);
        this.shareTarget = i5 != 0 ? resources.getString(i5) : null;
    }

    private static TrustedWebActivityDisplayMode getDisplayMode(@NonNull Bundle bundle) {
        String string = bundle.getString(METADATA_DISPLAY_MODE);
        if ("immersive".equals(string)) {
            return new TrustedWebActivityDisplayMode.ImmersiveMode(false, 0);
        }
        return "sticky-immersive".equals(string) ? new TrustedWebActivityDisplayMode.ImmersiveMode(true, 0) : new TrustedWebActivityDisplayMode.DefaultMode();
    }

    public static LauncherActivityMetadata parse(Context context) {
        Bundle bundle;
        Resources resources = context.getResources();
        try {
            bundle = context.getPackageManager().getActivityInfo(new ComponentName(context, context.getClass()), 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            bundle = null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        return new LauncherActivityMetadata(bundle, resources);
    }
}
