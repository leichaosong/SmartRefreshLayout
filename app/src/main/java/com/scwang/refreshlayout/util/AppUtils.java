package com.scwang.refreshlayout.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

public class AppUtils {

    /**
     * 获取所有已安装应用的包名列表
     * @param context 上下文
     * @return 包名列表
     */
    public static List<String> getInstalledPackageNames(Context context) {
        List<String> packageNames = new ArrayList<>();
        PackageManager packageManager = context.getPackageManager();
        // 获取所有已安装的应用
        List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);

        for (PackageInfo packageInfo : installedPackages) {
            // 添加包名到列表
            packageNames.add(packageInfo.packageName);
        }
        return packageNames;
    }

    /**
     * 获取非系统应用（用户安装）的包名列表
     * @param context 上下文
     * @return 非系统应用包名列表
     */
    public static List<String> getUserInstalledPackageNames(Context context) {
        List<String> packageNames = new ArrayList<>();
        PackageManager packageManager = context.getPackageManager();
        List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);

        for (PackageInfo packageInfo : installedPackages) {
            // 过滤掉系统应用，只保留用户安装的应用
            if ((packageInfo.applicationInfo.flags & ApplicationInfo.FLAG_SYSTEM) == 0) {
                packageNames.add(packageInfo.packageName);
            }
        }
        return packageNames;
    }
}
