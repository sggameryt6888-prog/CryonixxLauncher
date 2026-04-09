package net.kdt.pojavlaunch.fragments;

import static net.kdt.pojavlaunch.Tools.openPath;
import static net.kdt.pojavlaunch.Tools.shareLog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.kdt.mcgui.mcVersionSpinner;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import git.artdeell.mojo.R;
import net.kdt.pojavlaunch.CustomControlsActivity;
import net.kdt.pojavlaunch.Tools;
import net.kdt.pojavlaunch.contracts.OpenDocumentWithExtension;
import net.kdt.pojavlaunch.extra.ExtraConstants;
import net.kdt.pojavlaunch.extra.ExtraCore;
import net.kdt.pojavlaunch.instances.Instance;
import net.kdt.pojavlaunch.instances.Instances;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceControlFragment;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceExperimentalFragment;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceFragment;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceJavaFragment;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceVideoFragment;
import net.kdt.pojavlaunch.progresskeeper.ProgressKeeper;
import net.kdt.pojavlaunch.utils.FileUtils;

public class MainMenuFragment extends Fragment {
    public static final String TAG = "MainMenuFragment";
    private static final long METRICS_REFRESH_DELAY_MS = 2000L;

    private mcVersionSpinner mVersionSpinner;
    private TextView mMetricProfileValue;
    private TextView mMetricRamValue;
    private TextView mMetricTasksValue;
    private TextView mMetricCpuValue;
    private TextView mLaunchStatusValue;
    private long mPreviousCpuIdle = -1L;
    private long mPreviousCpuTotal = -1L;
    private boolean mLaunchRequested;

    private final Handler mUiHandler = new Handler(Looper.getMainLooper());
    private final Runnable mMetricsRunnable = new Runnable() {
        @Override
        public void run() {
            updateMetrics();
            if (isAdded()) {
                mUiHandler.postDelayed(this, METRICS_REFRESH_DELAY_MS);
            }
        }
    };
    private final Runnable mLaunchStatusResetRunnable = new Runnable() {
        @Override
        public void run() {
            mLaunchRequested = false;
            updateMetrics();
        }
    };

    private final ActivityResultLauncher<Object> mModInstallerLauncher =
            registerForActivityResult(new OpenDocumentWithExtension("jar"), (data) -> {
                if (data != null) Tools.launchModInstaller(requireContext(), data);
            });

    public MainMenuFragment() {
        super(R.layout.fragment_launcher);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        try {
            View mNewsButton = view.findViewById(R.id.news_button);
            View mDiscordButton = view.findViewById(R.id.social_media_button);
            View mVersionsButton = view.findViewById(R.id.versions_button);
            View mSettingsButton = view.findViewById(R.id.settings_button);
            View mCustomControlButton = view.findViewById(R.id.custom_control_button);
            View mInstallJarButton = view.findViewById(R.id.install_jar_button);
            View mShareLogsButton = view.findViewById(R.id.share_logs_button);
            View mOpenDirectoryButton = view.findViewById(R.id.open_files_button);
            View mCreateProfileButton = view.findViewById(R.id.create_profile_button);
            View mModpacksButton = view.findViewById(R.id.modpacks_button);
            View mPerformanceButton = view.findViewById(R.id.performance_button);
            View mControlLabButton = view.findViewById(R.id.control_lab_button);
            View mJavaLabButton = view.findViewById(R.id.java_lab_button);
            View mExperimentalButton = view.findViewById(R.id.experimental_button);
            View mSidebarHomeButton = view.findViewById(R.id.sidebar_home_button);
            View mSidebarVersionsButton = view.findViewById(R.id.sidebar_versions_button);
            View mSidebarSettingsButton = view.findViewById(R.id.sidebar_settings_button);
            View mSidebarFilesButton = view.findViewById(R.id.sidebar_files_button);

            ImageButton mEditProfileButton = view.findViewById(R.id.edit_profile_button);
            View mPlayButton = view.findViewById(R.id.play_button);
            mVersionSpinner = view.findViewById(R.id.mc_version_spinner);
            mMetricProfileValue = view.findViewById(R.id.metric_profile_value);
            mMetricRamValue = view.findViewById(R.id.metric_ram_value);
            mMetricTasksValue = view.findViewById(R.id.metric_tasks_value);
            mMetricCpuValue = view.findViewById(R.id.metric_cpu_value);
            mLaunchStatusValue = view.findViewById(R.id.launch_status_value);

            bindClick(mNewsButton, v -> Tools.openURL(requireActivity(), Tools.URL_HOME));
            bindClick(mDiscordButton, v -> Tools.openURL(requireActivity(), getString(R.string.social_media_invite)));
            bindClick(mVersionsButton, v -> {
                if (mVersionSpinner != null) {
                    mVersionSpinner.performClick();
                }
            });
            bindClick(mSettingsButton, v -> openPreferenceFragment(LauncherPreferenceFragment.class));
            bindClick(mCustomControlButton, v -> startActivity(new Intent(requireContext(), CustomControlsActivity.class)));
            bindClick(mInstallJarButton, v -> runInstallerWithConfirmation());
            bindClick(mShareLogsButton, v -> shareLog(requireContext()));
            bindClick(mOpenDirectoryButton, v -> openGameDirectory(v.getContext()));
            bindClick(mEditProfileButton, v -> {
                if (mVersionSpinner != null) {
                    mVersionSpinner.openProfileEditor(requireActivity());
                }
            });
            bindClick(mPlayButton, v -> {
                mLaunchRequested = true;
                mUiHandler.removeCallbacks(mLaunchStatusResetRunnable);
                mUiHandler.postDelayed(mLaunchStatusResetRunnable, 4000L);
                updateMetrics();
                ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true);
            });

            bindClick(mCreateProfileButton, v ->
                    Tools.swapFragment(requireActivity(), ProfileTypeSelectFragment.class, ProfileTypeSelectFragment.TAG, null));
            bindClick(mModpacksButton, v ->
                    Tools.swapFragment(requireActivity(), SearchModFragment.class, SearchModFragment.TAG, null));
            bindClick(mPerformanceButton, v -> openPreferenceFragment(LauncherPreferenceVideoFragment.class));
            bindClick(mControlLabButton, v -> openPreferenceFragment(LauncherPreferenceControlFragment.class));
            bindClick(mJavaLabButton, v -> openPreferenceFragment(LauncherPreferenceJavaFragment.class));
            bindClick(mExperimentalButton, v -> openPreferenceFragment(LauncherPreferenceExperimentalFragment.class));
            bindClick(mSidebarHomeButton, v -> updateMetrics());
            bindClick(mSidebarVersionsButton, v -> {
                if (mVersionSpinner != null) {
                    mVersionSpinner.performClick();
                }
            });
            bindClick(mSidebarSettingsButton, v -> openPreferenceFragment(LauncherPreferenceFragment.class));
            bindClick(mSidebarFilesButton, v -> openGameDirectory(v.getContext()));

            if (mNewsButton != null) {
                mNewsButton.setOnLongClickListener(v -> {
                    Tools.swapFragment(requireActivity(), GamepadMapperFragment.class, GamepadMapperFragment.TAG, null);
                    return true;
                });
            }

            startHeaderAnimations(view);
            updateMetrics();
        } catch (Throwable throwable) {
            Log.e(TAG, "Failed to initialize launcher main menu", throwable);
            Toast.makeText(requireContext(), R.string.error_fatal, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        ExtraCore.setValue(ExtraConstants.REFRESH_ACCOUNT_SPINNER, true);
        mUiHandler.removeCallbacks(mMetricsRunnable);
        mUiHandler.post(mMetricsRunnable);
    }

    @Override
    public void onPause() {
        mUiHandler.removeCallbacks(mMetricsRunnable);
        mUiHandler.removeCallbacks(mLaunchStatusResetRunnable);
        super.onPause();
    }

    @Override
    public void onDestroyView() {
        mUiHandler.removeCallbacks(mMetricsRunnable);
        mVersionSpinner = null;
        mMetricProfileValue = null;
        mMetricRamValue = null;
        mMetricTasksValue = null;
        mMetricCpuValue = null;
        mLaunchStatusValue = null;
        mLaunchRequested = false;
        mPreviousCpuIdle = -1L;
        mPreviousCpuTotal = -1L;
        mUiHandler.removeCallbacks(mLaunchStatusResetRunnable);
        super.onDestroyView();
    }

    private void startHeaderAnimations(View view) {
        try {
            View logo = view.findViewById(R.id.launcher_logo);
            View logoAura = view.findViewById(R.id.launcher_logo_aura);
            if (logo != null) {
                logo.startAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.cryonix_logo_float));
            }
            if (logoAura != null) {
                logoAura.startAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.cryonix_glow_pulse));
            }
        } catch (Throwable throwable) {
            Log.w(TAG, "Skipping launcher animations", throwable);
        }
    }

    private void updateMetrics() {
        try {
            if (!isAdded()) {
                return;
            }

            Instance instance = Instances.loadSelectedInstance();
            if (mMetricProfileValue != null && instance != null) {
                String profileName = instance.versionId;
                if (profileName == null || profileName.trim().isEmpty()) {
                    profileName = instance.name;
                }
                if (profileName == null || profileName.trim().isEmpty()) {
                    profileName = getString(R.string.launcher_metric_no_profile);
                }
                mMetricProfileValue.setText(profileName);
            } else if (mMetricProfileValue != null) {
                mMetricProfileValue.setText(R.string.launcher_metric_no_profile);
            }

            if (mMetricRamValue != null) {
                int freeRam = Tools.getFreeDeviceMemory(requireContext());
                int totalRam = Tools.getTotalDeviceMemory(requireContext());
                mMetricRamValue.setText(getString(R.string.launcher_metric_ram_value, freeRam, totalRam));
            }

            int taskCount = ProgressKeeper.getTaskCount();
            if (mMetricTasksValue != null) {
                mMetricTasksValue.setText(taskCount == 0
                        ? getString(R.string.launcher_metric_idle)
                        : getString(R.string.launcher_metric_active, taskCount));
            }
            if (mMetricCpuValue != null) {
                int cpuUsage = readCpuUsagePercent();
                mMetricCpuValue.setText(cpuUsage >= 0
                        ? getString(R.string.percent_format, cpuUsage)
                        : "--");
            }
            if (mLaunchStatusValue != null) {
                boolean isLaunching = mLaunchRequested || taskCount > 0;
                mLaunchStatusValue.setText(isLaunching
                        ? R.string.launcher_status_launching
                        : R.string.launcher_metric_idle);
            }
        } catch (Throwable throwable) {
            Log.w(TAG, "Failed to refresh launcher metrics", throwable);
        }
    }

    private int readCpuUsagePercent() {
        try (BufferedReader reader = new BufferedReader(new FileReader("/proc/stat"))) {
            String line = reader.readLine();
            if (line == null || !line.startsWith("cpu ")) {
                return -1;
            }
            String[] parts = line.trim().split("\\s+");
            if (parts.length < 5) {
                return -1;
            }
            long total = 0L;
            for (int i = 1; i < parts.length; i++) {
                total += Long.parseLong(parts[i]);
            }
            long idle = Long.parseLong(parts[4]);
            long iowait = parts.length > 5 ? Long.parseLong(parts[5]) : 0L;
            long idleTotal = idle + iowait;
            if (mPreviousCpuTotal < 0L || total <= mPreviousCpuTotal) {
                mPreviousCpuTotal = total;
                mPreviousCpuIdle = idleTotal;
                return -1;
            }
            long totalDelta = total - mPreviousCpuTotal;
            long idleDelta = idleTotal - mPreviousCpuIdle;
            mPreviousCpuTotal = total;
            mPreviousCpuIdle = idleTotal;
            if (totalDelta <= 0L) {
                return -1;
            }
            long busyDelta = Math.max(0L, totalDelta - idleDelta);
            return (int) Math.min(100L, (busyDelta * 100L) / totalDelta);
        } catch (Throwable throwable) {
            return -1;
        }
    }

    private void openPreferenceFragment(Class<? extends Fragment> fragmentClass) {
        Tools.swapFragment(requireActivity(), fragmentClass, fragmentClass.getSimpleName(), null);
    }

    private void openGameDirectory(Context context) {
        Instance instance = Instances.loadSelectedInstance();
        if (instance == null) {
            Toast.makeText(context, R.string.no_instance, Toast.LENGTH_LONG).show();
            return;
        }
        File gameDirectory = instance.getGameDirectory();
        if (FileUtils.ensureDirectorySilently(gameDirectory)) {
            openPath(context, gameDirectory, false);
        } else {
            Toast.makeText(context, R.string.gamedir_open_failed, Toast.LENGTH_LONG).show();
        }
    }

    private void runInstallerWithConfirmation() {
        if (ProgressKeeper.getTaskCount() == 0) {
            mModInstallerLauncher.launch(null);
        } else {
            Toast.makeText(requireContext(), R.string.tasks_ongoing, Toast.LENGTH_LONG).show();
        }
    }

    private void bindClick(@Nullable View view, @NonNull View.OnClickListener listener) {
        if (view != null) {
            view.setOnClickListener(listener);
        }
    }
}
