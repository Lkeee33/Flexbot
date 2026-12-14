package com.google.android.material.navigation;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class DividerMenuItem implements MenuItem {
    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return (char) 0;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final Drawable getIcon() {
        return null;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final Intent getIntent() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return 0;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return (char) 0;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final CharSequence getTitle() {
        return null;
    }

    @Override // android.view.MenuItem
    @Nullable
    public final CharSequence getTitleCondensed() {
        return null;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return false;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setActionProvider(@Nullable ActionProvider actionProvider) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(int i2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(@Nullable View view) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setAlphabeticShortcut(char c2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setCheckable(boolean z2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setChecked(boolean z2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setEnabled(boolean z2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setIcon(int i2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setIcon(@Nullable Drawable drawable) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setIntent(@Nullable Intent intent) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setNumericShortcut(char c2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setOnActionExpandListener(@Nullable MenuItem.OnActionExpandListener onActionExpandListener) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setOnMenuItemClickListener(@Nullable MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setShortcut(char c2, char c3) {
        return null;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i2) {
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setShowAsActionFlags(int i2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setTitle(int i2) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setTitle(@Nullable CharSequence charSequence) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setTitleCondensed(@Nullable CharSequence charSequence) {
        return null;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setVisible(boolean z2) {
        return null;
    }
}
