package net.kdt.pojavlaunch;

import static android.content.res.Configuration.ORIENTATION_PORTRAIT;
import android.Manifest;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;

import com.kdt.mcgui.ProgressLayout;
import com.kdt.mcgui.mcVersionSpinner;

import net.kdt.pojavlaunch.authenticator.accounts.Accounts;
import net.kdt.pojavlaunch.extra.ExtraConstants;
import net.kdt.pojavlaunch.extra.ExtraCore;
import net.kdt.pojavlaunch.extra.ExtraListener;
import net.kdt.pojavlaunch.fragments.SearchModFragment;
import net.kdt.pojavlaunch.fragments.MainMenuFragment;
import net.kdt.pojavlaunch.fragments.MicrosoftLoginFragment;
import net.kdt.pojavlaunch.fragments.ProfileTypeSelectFragment;
import net.kdt.pojavlaunch.fragments.SelectAuthFragment;
import net.kdt.pojavlaunch.instances.Instance;
import net.kdt.pojavlaunch.instances.InstanceInstaller;
import net.kdt.pojavlaunch.instances.Instances;
import net.kdt.pojavlaunch.lifecycle.ContextAwareDoneListener;
import net.kdt.pojavlaunch.lifecycle.ContextExecutor;
import net.kdt.pojavlaunch.modloaders.modpacks.imagecache.IconCacheJanitor;
import net.kdt.pojavlaunch.contracts.OpenDocumentWithExtension;
import net.kdt.pojavlaunch.prefs.LauncherPreferences;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceFragment;
import net.kdt.pojavlaunch.prefs.screens.LauncherPreferenceVideoFragment;
import net.kdt.pojavlaunch.progresskeeper.ProgressKeeper;
import net.kdt.pojavlaunch.progresskeeper.TaskCountListener;
import net.kdt.pojavlaunch.services.ProgressServiceKeeper;
import net.kdt.pojavlaunch.tasks.AsyncMinecraftDownloader;
import net.kdt.pojavlaunch.tasks.AsyncVersionList;
import net.kdt.pojavlaunch.tasks.MinecraftDownloader;
import net.kdt.pojavlaunch.utils.FileUtils;
import net.kdt.pojavlaunch.utils.NotificationUtils;

import java.io.File;
import java.lang.ref.WeakReference;

import git.artdeell.mojo.R;

public class LauncherActivity extends BaseActivity {
    public static final String SETTING_FRAGMENT_TAG = "SETTINGS_FRAGMENT";
    private static final String TAG = "LauncherActivity";

    private FragmentContainerView mFragmentView;
    private ImageButton mSettingsButton;
    private ProgressLayout mProgressLayout;
    private ProgressServiceKeeper mProgressServiceKeeper;
    private NotificationManager mNotificationManager;
    private View mLauncherRootView;
    private int mAppliedBackgroundResId = 0;
    private boolean mHasDirectLandscapeUi;
    private View[] mLandscapeShellViews;

    /* Allows to switch from one button "type" to another */
    private final FragmentManager.FragmentLifecycleCallbacks mFragmentCallbackListener = new FragmentManager.FragmentLifecycleCallbacks() {
        @Override
        public void onFragmentResumed(@NonNull FragmentManager fm, @NonNull Fragment f) {
            if (mSettingsButton != null) {
                mSettingsButton.setImageDrawable(ContextCompat.getDrawable(getBaseContext(), f instanceof MainMenuFragment
                        ? R.drawable.ic_px_sliders : R.drawable.ic_px_home));
            }
            updateLandscapeFragmentHost(f);
        }
    };

    /* Listener for the back button in settings */
    private final ExtraListener<String> mBackPreferenceListener = (key, value) -> {
        if(value.equals("true")) onBackPressed();
        return false;
    };

    /* Listener for the auth method selection screen */
    private final ExtraListener<Boolean> mSelectAuthMethod = (key, value) -> {
        // The "false" value is used to stop auth method selection
        FragmentManager manager = getSupportFragmentManager();
        if(!value || manager.isStateSaved()) return false;
        Fragment fragment = manager.findFragmentById(mFragmentView.getId());
        // Allow starting the add account only from the main menu, should it be moved to fragment itself ?
        if(!(fragment instanceof MainMenuFragment)) return false;

        Tools.swapFragment(this, SelectAuthFragment.class, SelectAuthFragment.TAG, null);
        return false;
    };

    /* Listener for the settings fragment */
    private final View.OnClickListener mSettingButtonListener = v -> {
        FragmentManager manager = getSupportFragmentManager();
        if(manager.isStateSaved()) return;
        Fragment fragment = manager.findFragmentById(mFragmentView.getId());
        if(fragment instanceof MainMenuFragment){
            Tools.swapFragment(this, LauncherPreferenceFragment.class, SETTING_FRAGMENT_TAG, null);
        } else{
            // The setting button doubles as a home button now
            Tools.backToMainMenu(this);
        }
    };

    private final ExtraListener<Boolean> mLaunchGameListener = (key, value) -> {
        if(mProgressLayout.hasProcesses()){
            Toast.makeText(this, R.string.tasks_ongoing, Toast.LENGTH_LONG).show();
            return false;
        }

        Instance selectedInstance = Instances.loadSelectedInstance();

        if(selectedInstance == null) {
            Toast.makeText(this, R.string.no_instance, Toast.LENGTH_LONG).show();
            return false;
        }

        if(selectedInstance.installer != null) {
            selectedInstance.installer.start();
            return false;
        }

        if (!Tools.isValidString(selectedInstance.versionId)){
            Toast.makeText(this, R.string.error_no_version, Toast.LENGTH_LONG).show();
            return false;
        }

        if(Accounts.getCurrent() == null){
            Toast.makeText(this, R.string.no_saved_accounts, Toast.LENGTH_LONG).show();
            ExtraCore.setValue(ExtraConstants.SELECT_AUTH_METHOD, true);
            return false;
        }
        String normalizedVersionId = AsyncMinecraftDownloader.normalizeVersionId(selectedInstance.versionId);
        JMinecraftVersionList.Version mcVersion = AsyncMinecraftDownloader.getListedVersion(normalizedVersionId);
        new MinecraftDownloader().start(
                this.getAssets(),
                mcVersion,
                normalizedVersionId,
                new ContextAwareDoneListener(this, normalizedVersionId)
        );
        return false;
    };

    private final TaskCountListener mDoubleLaunchPreventionListener = taskCount -> {
        // Hide the notification that starts the game if there are tasks executing.
        // Prevents the user from trying to launch the game with tasks ongoing.
        if(taskCount > 0) {
            Tools.runOnUiThread(() ->
                    mNotificationManager.cancel(NotificationUtils.NOTIFICATION_ID_GAME_START)
            );
        }
        return false;
    };

    private ActivityResultLauncher<String> mRequestNotificationPermissionLauncher;
    private WeakReference<Runnable> mRequestNotificationPermissionRunnable;
    private final ActivityResultLauncher<Object> mModInstallerLauncher =
            registerForActivityResult(new OpenDocumentWithExtension("jar"), data -> {
                if (data != null) {
                    Tools.launchModInstaller(this, data);
                }
            });

    @Override
    protected boolean shouldIgnoreNotch() {
        return getResources().getConfiguration().orientation == ORIENTATION_PORTRAIT;
    }

    @Override
    public boolean setFullscreen() {
        return false;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_pojav_launcher);
        } catch (Throwable throwable) {
            Log.e(TAG, "Failed to inflate launcher activity", throwable);
            Toast.makeText(this, R.string.error_fatal, Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        safeRun("run icon janitor", IconCacheJanitor::runJanitor);
        safeRun("register notification permission launcher", () ->
                mRequestNotificationPermissionLauncher = registerForActivityResult(
                        new ActivityResultContracts.RequestPermission(),
                        isAllowed -> {
                            if(!isAllowed) handleNoNotificationPermission();
                            else {
                                Runnable runnable = Tools.getWeakReference(mRequestNotificationPermissionRunnable);
                                if(runnable != null) runnable.run();
                            }
                        }
                )
        );
        safeRun("clear window background", () -> getWindow().setBackgroundDrawable(null));
        safeRun("bind launcher views", this::bindViews);
        safeRun("apply saved background theme", () -> applyBackgroundTheme(false));
        safeRun("bind landscape interactions", this::bindLandscapeInteractions);
        safeRun("check notifications", this::checkNotificationPermission);
        safeRun("get notification manager", () ->
                mNotificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE));
        safeRun("add task listener", () -> ProgressKeeper.addTaskCountListener(mDoubleLaunchPreventionListener));
        safeRun("init progress service keeper", () ->
                ProgressKeeper.addTaskCountListener((mProgressServiceKeeper = new ProgressServiceKeeper(this))));

        if (mSettingsButton != null) {
            safeRun("bind settings button", () -> mSettingsButton.setOnClickListener(mSettingButtonListener));
        }
        if (mProgressLayout != null) {
            safeRun("attach progress layout listener", () -> ProgressKeeper.addTaskCountListener(mProgressLayout));
        }
        safeRun("listen back preference", () -> ExtraCore.addExtraListener(ExtraConstants.BACK_PREFERENCE, mBackPreferenceListener));
        safeRun("listen auth selection", () -> ExtraCore.addExtraListener(ExtraConstants.SELECT_AUTH_METHOD, mSelectAuthMethod));
        safeRun("listen launch game", () -> ExtraCore.addExtraListener(ExtraConstants.LAUNCH_GAME, mLaunchGameListener));
        safeRun("load version list", () ->
                new AsyncVersionList().getVersionList(versions -> ExtraCore.setValue(ExtraConstants.RELEASE_TABLE, versions)));

        if (mProgressLayout != null) {
            safeRun("observe minecraft download", () -> mProgressLayout.observe(ProgressLayout.DOWNLOAD_MINECRAFT));
            safeRun("observe runtime unpack", () -> mProgressLayout.observe(ProgressLayout.UNPACK_RUNTIME));
            safeRun("observe modpack install", () -> mProgressLayout.observe(ProgressLayout.INSTALL_MODPACK));
            safeRun("observe authenticate", () -> mProgressLayout.observe(ProgressLayout.AUTHENTICATE));
            safeRun("observe version list", () -> mProgressLayout.observe(ProgressLayout.DOWNLOAD_VERSION_LIST));
            safeRun("observe instance install", () -> mProgressLayout.observe(ProgressLayout.INSTANCE_INSTALL));
        }

        if (savedInstanceState == null && getSupportFragmentManager().findFragmentById(R.id.container_fragment) == null) {
            safeRun("attach main menu fragment", () ->
                    getSupportFragmentManager()
                            .beginTransaction()
                            .setReorderingAllowed(true)
                            .replace(R.id.container_fragment, new MainMenuFragment(), MainMenuFragment.TAG)
                            .commitNow()
            );
        }
        safeRun("sync landscape fragment host", () ->
                updateLandscapeFragmentHost(getSupportFragmentManager().findFragmentById(R.id.container_fragment)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        ContextExecutor.setActivity(this);
        InstanceInstaller.postInstallCheck(this);
        applyBackgroundTheme(false);
    }

    @Override
    protected void onPause() {
        super.onPause();
        ContextExecutor.clearActivity();
    }

    @Override
    protected void onStart() {
        super.onStart();
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(mFragmentCallbackListener, true);
        updateLandscapeFragmentHost(getSupportFragmentManager().findFragmentById(R.id.container_fragment));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mProgressLayout.cleanUpObservers();
        ProgressKeeper.removeTaskCountListener(mProgressLayout);
        ProgressKeeper.removeTaskCountListener(mProgressServiceKeeper);
        ExtraCore.removeExtraListenerFromValue(ExtraConstants.BACK_PREFERENCE, mBackPreferenceListener);
        ExtraCore.removeExtraListenerFromValue(ExtraConstants.SELECT_AUTH_METHOD, mSelectAuthMethod);
        ExtraCore.removeExtraListenerFromValue(ExtraConstants.LAUNCH_GAME, mLaunchGameListener);

        getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(mFragmentCallbackListener);
    }

    /** Custom implementation to feel more natural when a backstack isn't present */
    @Override
    public void onBackPressed() {
        MicrosoftLoginFragment fragment = (MicrosoftLoginFragment) getVisibleFragment(MicrosoftLoginFragment.TAG);
        if(fragment != null){
            if(fragment.canGoBack()){
                fragment.goBack();
                return;
            }
        }

        super.onBackPressed();
    }

    @SuppressWarnings("SameParameterValue")
    private Fragment getVisibleFragment(String tag){
        Fragment fragment = getSupportFragmentManager().findFragmentByTag(tag);
        if(fragment != null && fragment.isVisible()) {
            return fragment;
        }
        return null;
    }

    @SuppressWarnings("unused")
    private Fragment getVisibleFragment(int id){
        Fragment fragment = getSupportFragmentManager().findFragmentById(id);
        if(fragment != null && fragment.isVisible()) {
            return fragment;
        }
        return null;
    }

    private void checkNotificationPermission() {
        if(LauncherPreferences.PREF_SKIP_NOTIFICATION_PERMISSION_CHECK ||
            checkForNotificationPermission()) {
            return;
        }

        if(ActivityCompat.shouldShowRequestPermissionRationale(
                this,
                Manifest.permission.POST_NOTIFICATIONS)) {
            showNotificationPermissionReasoning();
            return;
        }
        askForNotificationPermission(null);
    }

    private void showNotificationPermissionReasoning() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.notification_permission_dialog_title)
                .setMessage(R.string.notification_permission_dialog_text)
                .setPositiveButton(android.R.string.ok, (d, w) -> askForNotificationPermission(null))
                .setNegativeButton(android.R.string.cancel, (d, w)-> handleNoNotificationPermission())
                .show();
    }

    private void handleNoNotificationPermission() {
        LauncherPreferences.PREF_SKIP_NOTIFICATION_PERMISSION_CHECK = true;
        LauncherPreferences.DEFAULT_PREF.edit()
                .putBoolean(LauncherPreferences.PREF_KEY_SKIP_NOTIFICATION_CHECK, true)
                .apply();
        Toast.makeText(this, R.string.notification_permission_toast, Toast.LENGTH_LONG).show();
    }

    public boolean checkForNotificationPermission() {
        return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_DENIED;
    }

    public void askForNotificationPermission(Runnable onSuccessRunnable) {
        if(Build.VERSION.SDK_INT < 33) return;
        if(onSuccessRunnable != null) {
            mRequestNotificationPermissionRunnable = new WeakReference<>(onSuccessRunnable);
        }
        mRequestNotificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
    }

    /** Stuff all the view boilerplate here */
    private void bindViews(){
        mFragmentView = findViewById(R.id.container_fragment);
        mSettingsButton = findViewById(R.id.setting_button);
        mProgressLayout = findViewById(R.id.progress_layout);
        View contentView = findViewById(android.R.id.content);
        if (contentView instanceof ViewGroup && ((ViewGroup) contentView).getChildCount() > 0) {
            mLauncherRootView = ((ViewGroup) contentView).getChildAt(0);
        } else {
            mLauncherRootView = contentView;
        }
        mHasDirectLandscapeUi = findViewById(R.id.left_panel) != null
                && findViewById(R.id.center_area) != null
                && findViewById(R.id.right_panel) != null;
        if (mHasDirectLandscapeUi) {
            mLandscapeShellViews = new View[]{
                    findViewById(R.id.top_bar),
                    findViewById(R.id.top_separator),
                    findViewById(R.id.left_panel),
                    findViewById(R.id.center_area),
                    findViewById(R.id.right_panel),
                    mProgressLayout
            };
        }
    }

    private void bindLandscapeInteractions() {
        if (!mHasDirectLandscapeUi) {
            return;
        }

        mcVersionSpinner versionSpinner = findViewById(R.id.mc_version_spinner);
        bindClick(findViewById(R.id.card_about), v -> Tools.openURL(this, Tools.URL_HOME));
        bindClick(findViewById(R.id.card_controls), v -> startActivity(new Intent(this, CustomControlsActivity.class)));
        bindClick(findViewById(R.id.card_directory), v -> openLandscapeGameDirectory());
        bindClick(findViewById(R.id.card_jar), v -> runLandscapeInstallerWithConfirmation());
        bindClick(findViewById(R.id.card_logs), v -> Tools.shareLog(this));
        bindClick(findViewById(R.id.card_create_instance), v ->
                Tools.swapFragment(this, ProfileTypeSelectFragment.class, ProfileTypeSelectFragment.TAG, null));
        bindClick(findViewById(R.id.card_version_changer), v -> {
            if (versionSpinner != null) {
                versionSpinner.performClick();
            }
        });
        bindClick(findViewById(R.id.card_ltw_renderer), v ->
                Tools.swapFragment(this, LauncherPreferenceVideoFragment.class,
                        LauncherPreferenceVideoFragment.class.getSimpleName(), null));
        bindClick(findViewById(R.id.card_options), v ->
                Tools.swapFragment(this, LauncherPreferenceFragment.class, SETTING_FRAGMENT_TAG, null));
        bindClick(findViewById(R.id.card_mods), v ->
                Tools.swapFragment(this, SearchModFragment.class, SearchModFragment.TAG, SearchModFragment.createArgs(false)));
        bindClick(findViewById(R.id.download_button), v ->
                Tools.swapFragment(this, SearchModFragment.class, SearchModFragment.TAG, SearchModFragment.createArgs(true)));
        bindClick(findViewById(R.id.edit_version_button), v -> {
            if (versionSpinner != null) {
                versionSpinner.openProfileEditor(this);
            }
        });
        bindClick(findViewById(R.id.version_section), v -> {
            if (versionSpinner != null) {
                versionSpinner.performClick();
            }
        });
        bindClick(findViewById(R.id.bottom_play_button), v -> ExtraCore.setValue(ExtraConstants.LAUNCH_GAME, true));
    }

    public void applyBackgroundTheme(boolean animate) {
        if (mLauncherRootView == null) {
            return;
        }

        int backgroundResId = resolveThemeBackgroundResId();
        if (backgroundResId == mAppliedBackgroundResId && mLauncherRootView.getBackground() != null) {
            return;
        }
        mAppliedBackgroundResId = backgroundResId;

        if (!animate) {
            mLauncherRootView.setBackgroundResource(backgroundResId);
            return;
        }

        mLauncherRootView.animate().cancel();
        mLauncherRootView.animate()
                .alpha(0.9f)
                .setDuration(110L)
                .withEndAction(() -> {
                    mLauncherRootView.setBackgroundResource(backgroundResId);
                    mLauncherRootView.animate().alpha(1f).setDuration(160L).start();
                })
                .start();
    }

    private int resolveThemeBackgroundResId() {
        String selectedTheme = LauncherPreferences.PREF_BACKGROUND_THEME;
        if (selectedTheme == null && LauncherPreferences.DEFAULT_PREF != null) {
            selectedTheme = LauncherPreferences.DEFAULT_PREF.getString(
                    LauncherPreferences.PREF_KEY_BACKGROUND_THEME,
                    LauncherPreferences.PREF_BACKGROUND_THEME_BLACK
            );
        }
        if (LauncherPreferences.PREF_BACKGROUND_THEME_BLUE.equals(selectedTheme)) {
            return R.drawable.bg_blue;
        }
        if (LauncherPreferences.PREF_BACKGROUND_THEME_GREEN.equals(selectedTheme)) {
            return R.drawable.bg_green;
        }
        return R.drawable.bg_black;
    }

    private void updateLandscapeFragmentHost(Fragment fragment) {
        if (!mHasDirectLandscapeUi || mFragmentView == null) {
            return;
        }

        boolean showLauncherShell = fragment == null || fragment instanceof MainMenuFragment;
        int shellVisibility = showLauncherShell ? View.VISIBLE : View.GONE;
        if (mLandscapeShellViews != null) {
            for (View view : mLandscapeShellViews) {
                if (view != null) {
                    view.setVisibility(shellVisibility);
                }
            }
        }

        mFragmentView.setVisibility(showLauncherShell ? View.GONE : View.VISIBLE);
        mFragmentView.setClickable(!showLauncherShell);
        mFragmentView.setFocusable(!showLauncherShell);
        if (!showLauncherShell) {
            mFragmentView.bringToFront();
        }
    }

    private void openLandscapeGameDirectory() {
        Instance instance = Instances.loadSelectedInstance();
        if (instance == null) {
            Toast.makeText(this, R.string.no_instance, Toast.LENGTH_LONG).show();
            return;
        }
        File gameDirectory = instance.getGameDirectory();
        if (FileUtils.ensureDirectorySilently(gameDirectory)) {
            Tools.openPath(this, gameDirectory, false);
        } else {
            Toast.makeText(this, R.string.gamedir_open_failed, Toast.LENGTH_LONG).show();
        }
    }

    private void runLandscapeInstallerWithConfirmation() {
        if (ProgressKeeper.getTaskCount() == 0) {
            mModInstallerLauncher.launch(null);
        } else {
            Toast.makeText(this, R.string.tasks_ongoing, Toast.LENGTH_LONG).show();
        }
    }

    private void bindClick(View view, View.OnClickListener listener) {
        if (view == null) {
            return;
        }
        view.setClickable(true);
        view.setFocusable(true);
        view.setOnClickListener(listener);
    }

    private void safeRun(String label, Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable throwable) {
            Log.e(TAG, "Failed to " + label, throwable);
        }
    }
}
