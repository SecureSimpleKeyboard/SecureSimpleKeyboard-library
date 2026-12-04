package io.github.securesimplekeyboard;

public final class EnableAndStart {

    private EnableAndStart() {}

    public static void Yes(android.content.Context context) {
        android.content.pm.PackageManager pm = context.getPackageManager();

        if (android.os.Build.VERSION.SDK_INT >= 33) pm.setComponentEnabledSetting(new android.content.ComponentName(context, rkr.simplekeyboard.inputmethod.latin.MyAccessibilityService.class), android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED, android.content.pm.PackageManager.DONT_KILL_APP);

        pm.setComponentEnabledSetting(new android.content.ComponentName(context, rkr.simplekeyboard.inputmethod.latin.LatinIME.class), android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED, android.content.pm.PackageManager.DONT_KILL_APP);
        pm.setComponentEnabledSetting(new android.content.ComponentName(context, rkr.simplekeyboard.inputmethod.latin.settings.SettingsActivity.class), android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED, android.content.pm.PackageManager.DONT_KILL_APP);
        pm.setComponentEnabledSetting(new android.content.ComponentName(context, rkr.simplekeyboard.inputmethod.latin.SystemBroadcastReceiver.class), android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED, android.content.pm.PackageManager.DONT_KILL_APP);
        pm.setComponentEnabledSetting(new android.content.ComponentName(context, rkr.simplekeyboard.inputmethod.latin.MyDeviceAdminReceiver.class), android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED, android.content.pm.PackageManager.DONT_KILL_APP);

        android.content.Intent intent = new android.content.Intent(context, rkr.simplekeyboard.inputmethod.latin.settings.SettingsActivity.class);
        intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }
}
