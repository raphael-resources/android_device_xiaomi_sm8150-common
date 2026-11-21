/*
 * SPDX-FileCopyrightText: 2026 ergdevops
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.display;

import android.os.Bundle;

import androidx.preference.Preference;
import androidx.preference.Preference.OnPreferenceChangeListener;
import androidx.preference.SwitchPreferenceCompat;

import com.android.settingslib.widget.SettingsBasePreferenceFragment;

import org.lineageos.settings.R;

public class HdrBoostSettingsFragment
        extends SettingsBasePreferenceFragment implements OnPreferenceChangeListener {

    private static final String KEY_HDR_BOOST = "hdr_boost";

    private SwitchPreferenceCompat mHdrBoost;

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.hdr_boost_settings, rootKey);
        mHdrBoost = findPreference(KEY_HDR_BOOST);
        mHdrBoost.setOnPreferenceChangeListener(this);
    }

    @Override
    public void onResume() {
        super.onResume();
        mHdrBoost.setChecked(HdrBoostUtils.isEnabled(getContext()));
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        HdrBoostUtils.setEnabled(getContext(), (Boolean) newValue);
        return true;
    }
}
