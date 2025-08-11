package com.govee.base_h71xx;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base_h71xx.databinding.AcSharedSettingBindingImpl;
import com.govee.base_h71xx.databinding.H71xxAcPreGuide4SingleBtnBindingImpl;
import com.govee.base_h71xx.databinding.H71xxActivityAbsPactAdjustBindingImpl;
import com.govee.base_h71xx.databinding.H71xxActivityAirChartsBindingImpl;
import com.govee.base_h71xx.databinding.H71xxActivityLightBindingImpl;
import com.govee.base_h71xx.databinding.H71xxActivitySensorBindBindingImpl;
import com.govee.base_h71xx.databinding.H71xxActivityUnBindSensorBindingImpl;
import com.govee.base_h71xx.databinding.H71xxActivityWashRemindBindingImpl;
import com.govee.base_h71xx.databinding.H71xxComponentAcSetTimeV3LayoutBindingImpl;
import com.govee.base_h71xx.databinding.H71xxComponentAcShowTimeV3BindingImpl;
import com.govee.base_h71xx.databinding.H71xxComponentBindAirqualityBindingImpl;
import com.govee.base_h71xx.databinding.H71xxComponentChartDataBindingImpl;
import com.govee.base_h71xx.databinding.H71xxComponentLightIndicatorBindingImpl;
import com.govee.base_h71xx.databinding.H71xxComponentLockBindingImpl;
import com.govee.base_h71xx.databinding.H71xxComponentTimerBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDelegateDiyModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDelegateSceneModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDelegateStateModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogHalfScreenBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogLightDiyEffectBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogLightStateTabBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogNightlightDetailBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogNightlightRhythmBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogTableBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogTime4datePeriodBindingImpl;
import com.govee.base_h71xx.databinding.H71xxDialogWashRemindTimerSetBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentAutoSceneListBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentAutoSceneRecommendBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightColorBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightDefaultBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightDetailBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightDiyBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightRhythmBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightSceneBindingImpl;
import com.govee.base_h71xx.databinding.H71xxFragmentRecommendFeedbackBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemAutoScenesBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemChartModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemDialogTableBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemFoldNotifyBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemLightModeStateChildBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemLightSceneBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemRhythmGearBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemRhythmModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemSensorBindBindingImpl;
import com.govee.base_h71xx.databinding.H71xxItemTimerModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutAbsItemSwitchBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutBindSensorBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutBottomItemBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutChartViewBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutConnectStatusBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutFoldNotifyBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutHeaderHumidifierBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutHeaderStatusBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutLightModeViewBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutRangeSeekBarViewBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutRhythmNightSwitchBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutSetTimerModeBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutSettingWashRemindBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutShakeAngleBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutShopAccessoryBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutTimerModeAutoBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutTimersetHeaderBindingImpl;
import com.govee.base_h71xx.databinding.H71xxLayoutTimersetHeaderV2BindingImpl;
import com.govee.base_h71xx.databinding.H71xxPopupAlertBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACSHAREDSETTING = 1;
    private static final int LAYOUT_H71XXACPREGUIDE4SINGLEBTN = 2;
    private static final int LAYOUT_H71XXACTIVITYABSPACTADJUST = 3;
    private static final int LAYOUT_H71XXACTIVITYAIRCHARTS = 4;
    private static final int LAYOUT_H71XXACTIVITYLIGHT = 5;
    private static final int LAYOUT_H71XXACTIVITYSENSORBIND = 6;
    private static final int LAYOUT_H71XXACTIVITYUNBINDSENSOR = 7;
    private static final int LAYOUT_H71XXACTIVITYWASHREMIND = 8;
    private static final int LAYOUT_H71XXCOMPONENTACSETTIMEV3LAYOUT = 9;
    private static final int LAYOUT_H71XXCOMPONENTACSHOWTIMEV3 = 10;
    private static final int LAYOUT_H71XXCOMPONENTBINDAIRQUALITY = 11;
    private static final int LAYOUT_H71XXCOMPONENTCHARTDATA = 12;
    private static final int LAYOUT_H71XXCOMPONENTLIGHTINDICATOR = 13;
    private static final int LAYOUT_H71XXCOMPONENTLOCK = 14;
    private static final int LAYOUT_H71XXCOMPONENTTIMER = 15;
    private static final int LAYOUT_H71XXDELEGATEDIYMODE = 16;
    private static final int LAYOUT_H71XXDELEGATESCENEMODE = 17;
    private static final int LAYOUT_H71XXDELEGATESTATEMODE = 18;
    private static final int LAYOUT_H71XXDIALOGHALFSCREEN = 19;
    private static final int LAYOUT_H71XXDIALOGLIGHTDIYEFFECT = 20;
    private static final int LAYOUT_H71XXDIALOGLIGHTSTATETAB = 21;
    private static final int LAYOUT_H71XXDIALOGNIGHTLIGHTDETAIL = 22;
    private static final int LAYOUT_H71XXDIALOGNIGHTLIGHTRHYTHM = 23;
    private static final int LAYOUT_H71XXDIALOGTABLE = 24;
    private static final int LAYOUT_H71XXDIALOGTIME4DATEPERIOD = 25;
    private static final int LAYOUT_H71XXDIALOGWASHREMINDTIMERSET = 26;
    private static final int LAYOUT_H71XXFRAGMENTAUTOSCENELIST = 27;
    private static final int LAYOUT_H71XXFRAGMENTAUTOSCENERECOMMEND = 28;
    private static final int LAYOUT_H71XXFRAGMENTNIGHTLIGHTCOLOR = 29;
    private static final int LAYOUT_H71XXFRAGMENTNIGHTLIGHTDEFAULT = 30;
    private static final int LAYOUT_H71XXFRAGMENTNIGHTLIGHTDETAIL = 31;
    private static final int LAYOUT_H71XXFRAGMENTNIGHTLIGHTDIY = 32;
    private static final int LAYOUT_H71XXFRAGMENTNIGHTLIGHTRHYTHM = 33;
    private static final int LAYOUT_H71XXFRAGMENTNIGHTLIGHTSCENE = 34;
    private static final int LAYOUT_H71XXFRAGMENTRECOMMENDFEEDBACK = 35;
    private static final int LAYOUT_H71XXITEMAUTOSCENES = 36;
    private static final int LAYOUT_H71XXITEMCHARTMODE = 37;
    private static final int LAYOUT_H71XXITEMDIALOGTABLE = 38;
    private static final int LAYOUT_H71XXITEMFOLDNOTIFY = 39;
    private static final int LAYOUT_H71XXITEMLIGHTMODESTATECHILD = 40;
    private static final int LAYOUT_H71XXITEMLIGHTSCENE = 41;
    private static final int LAYOUT_H71XXITEMMODE = 42;
    private static final int LAYOUT_H71XXITEMRHYTHMGEAR = 43;
    private static final int LAYOUT_H71XXITEMRHYTHMMODE = 44;
    private static final int LAYOUT_H71XXITEMSENSORBIND = 45;
    private static final int LAYOUT_H71XXITEMTIMERMODE = 46;
    private static final int LAYOUT_H71XXLAYOUTABSITEMSWITCH = 47;
    private static final int LAYOUT_H71XXLAYOUTBINDSENSOR = 48;
    private static final int LAYOUT_H71XXLAYOUTBOTTOMITEM = 49;
    private static final int LAYOUT_H71XXLAYOUTCHARTVIEW = 50;
    private static final int LAYOUT_H71XXLAYOUTCONNECTSTATUS = 51;
    private static final int LAYOUT_H71XXLAYOUTFOLDNOTIFY = 52;
    private static final int LAYOUT_H71XXLAYOUTHEADERHUMIDIFIER = 53;
    private static final int LAYOUT_H71XXLAYOUTHEADERSTATUS = 54;
    private static final int LAYOUT_H71XXLAYOUTLIGHTMODEVIEW = 55;
    private static final int LAYOUT_H71XXLAYOUTRANGESEEKBARVIEW = 56;
    private static final int LAYOUT_H71XXLAYOUTRHYTHMNIGHTSWITCH = 57;
    private static final int LAYOUT_H71XXLAYOUTSETTIMERMODE = 58;
    private static final int LAYOUT_H71XXLAYOUTSETTINGWASHREMIND = 59;
    private static final int LAYOUT_H71XXLAYOUTSHAKEANGLE = 60;
    private static final int LAYOUT_H71XXLAYOUTSHOPACCESSORY = 61;
    private static final int LAYOUT_H71XXLAYOUTTIMERMODEAUTO = 62;
    private static final int LAYOUT_H71XXLAYOUTTIMERSETHEADER = 63;
    private static final int LAYOUT_H71XXLAYOUTTIMERSETHEADERV2 = 64;
    private static final int LAYOUT_H71XXPOPUPALERT = 65;

    private static class InnerBrLookup {

        /* renamed from: a, reason: collision with root package name */
        static final SparseArray<String> f75956a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(40);
            f75956a = sparseArray;
            sparseArray.put(1, "R");
            sparseArray.put(0, "_all");
            sparseArray.put(2, "addColor");
            sparseArray.put(3, "binding");
            sparseArray.put(4, "checked");
            sparseArray.put(5, "chooseColor");
            sparseArray.put(6, "click");
            sparseArray.put(7, "copy");
            sparseArray.put(8, "data");
            sparseArray.put(9, "delete");
            sparseArray.put(10, "des");
            sparseArray.put(11, "detail");
            sparseArray.put(12, "editable");
            sparseArray.put(13, ParamFixedValue.b3);
            sparseArray.put(14, "empty");
            sparseArray.put(15, "groupNum");
            sparseArray.put(16, "hadInput");
            sparseArray.put(17, "hadItemChoose");
            sparseArray.put(18, "item");
            sparseArray.put(19, "itemClick");
            sparseArray.put(20, "loadingDone");
            sparseArray.put(21, "mContext");
            sparseArray.put(22, "mainImg");
            sparseArray.put(23, "model");
            sparseArray.put(24, "moreDes");
            sparseArray.put(25, "needVerify");
            sparseArray.put(26, "oldItem");
            sparseArray.put(27, "onClickShape1");
            sparseArray.put(28, "onClickShape2");
            sparseArray.put(29, "onClickShape3");
            sparseArray.put(30, "position");
            sparseArray.put(31, "replyDes");
            sparseArray.put(32, "selectColor");
            sparseArray.put(33, "subImg");
            sparseArray.put(34, "subPosition");
            sparseArray.put(35, "uiResult");
            sparseArray.put(36, "userName");
            sparseArray.put(37, "util");
            sparseArray.put(38, "viewModel");
            sparseArray.put(39, "vm");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {

        /* renamed from: a, reason: collision with root package name */
        static final HashMap<String, Integer> f75957a;

        static {
            HashMap<String, Integer> map = new HashMap<>(65);
            f75957a = map;
            map.put("layout/ac_shared_setting_0", Integer.valueOf(R.layout.ac_shared_setting));
            map.put("layout/h71xx_ac_pre_guide_4_single_btn_0", Integer.valueOf(R.layout.h71xx_ac_pre_guide_4_single_btn));
            map.put("layout/h71xx_activity_abs_pact_adjust_0", Integer.valueOf(R.layout.h71xx_activity_abs_pact_adjust));
            map.put("layout/h71xx_activity_air_charts_0", Integer.valueOf(R.layout.h71xx_activity_air_charts));
            map.put("layout/h71xx_activity_light_0", Integer.valueOf(R.layout.h71xx_activity_light));
            map.put("layout/h71xx_activity_sensor_bind_0", Integer.valueOf(R.layout.h71xx_activity_sensor_bind));
            map.put("layout/h71xx_activity_un_bind_sensor_0", Integer.valueOf(R.layout.h71xx_activity_un_bind_sensor));
            map.put("layout/h71xx_activity_wash_remind_0", Integer.valueOf(R.layout.h71xx_activity_wash_remind));
            map.put("layout/h71xx_component_ac_set_time_v3_layout_0", Integer.valueOf(R.layout.h71xx_component_ac_set_time_v3_layout));
            map.put("layout/h71xx_component_ac_show_time_v3_0", Integer.valueOf(R.layout.h71xx_component_ac_show_time_v3));
            map.put("layout/h71xx_component_bind_airquality_0", Integer.valueOf(R.layout.h71xx_component_bind_airquality));
            map.put("layout/h71xx_component_chart_data_0", Integer.valueOf(R.layout.h71xx_component_chart_data));
            map.put("layout/h71xx_component_light_indicator_0", Integer.valueOf(R.layout.h71xx_component_light_indicator));
            map.put("layout/h71xx_component_lock_0", Integer.valueOf(R.layout.h71xx_component_lock));
            map.put("layout/h71xx_component_timer_0", Integer.valueOf(R.layout.h71xx_component_timer));
            map.put("layout/h71xx_delegate_diy_mode_0", Integer.valueOf(R.layout.h71xx_delegate_diy_mode));
            map.put("layout/h71xx_delegate_scene_mode_0", Integer.valueOf(R.layout.h71xx_delegate_scene_mode));
            map.put("layout/h71xx_delegate_state_mode_0", Integer.valueOf(R.layout.h71xx_delegate_state_mode));
            map.put("layout/h71xx_dialog_half_screen_0", Integer.valueOf(R.layout.h71xx_dialog_half_screen));
            map.put("layout/h71xx_dialog_light_diy_effect_0", Integer.valueOf(R.layout.h71xx_dialog_light_diy_effect));
            map.put("layout/h71xx_dialog_light_state_tab_0", Integer.valueOf(R.layout.h71xx_dialog_light_state_tab));
            map.put("layout/h71xx_dialog_nightlight_detail_0", Integer.valueOf(R.layout.h71xx_dialog_nightlight_detail));
            map.put("layout/h71xx_dialog_nightlight_rhythm_0", Integer.valueOf(R.layout.h71xx_dialog_nightlight_rhythm));
            map.put("layout/h71xx_dialog_table_0", Integer.valueOf(R.layout.h71xx_dialog_table));
            map.put("layout/h71xx_dialog_time4date_period_0", Integer.valueOf(R.layout.h71xx_dialog_time4date_period));
            map.put("layout/h71xx_dialog_wash_remind_timer_set_0", Integer.valueOf(R.layout.h71xx_dialog_wash_remind_timer_set));
            map.put("layout/h71xx_fragment_auto_scene_list_0", Integer.valueOf(R.layout.h71xx_fragment_auto_scene_list));
            map.put("layout/h71xx_fragment_auto_scene_recommend_0", Integer.valueOf(R.layout.h71xx_fragment_auto_scene_recommend));
            map.put("layout/h71xx_fragment_nightlight_color_0", Integer.valueOf(R.layout.h71xx_fragment_nightlight_color));
            map.put("layout/h71xx_fragment_nightlight_default_0", Integer.valueOf(R.layout.h71xx_fragment_nightlight_default));
            map.put("layout/h71xx_fragment_nightlight_detail_0", Integer.valueOf(R.layout.h71xx_fragment_nightlight_detail));
            map.put("layout/h71xx_fragment_nightlight_diy_0", Integer.valueOf(R.layout.h71xx_fragment_nightlight_diy));
            map.put("layout/h71xx_fragment_nightlight_rhythm_0", Integer.valueOf(R.layout.h71xx_fragment_nightlight_rhythm));
            map.put("layout/h71xx_fragment_nightlight_scene_0", Integer.valueOf(R.layout.h71xx_fragment_nightlight_scene));
            map.put("layout/h71xx_fragment_recommend_feedback_0", Integer.valueOf(R.layout.h71xx_fragment_recommend_feedback));
            map.put("layout/h71xx_item_auto_scenes_0", Integer.valueOf(R.layout.h71xx_item_auto_scenes));
            map.put("layout/h71xx_item_chart_mode_0", Integer.valueOf(R.layout.h71xx_item_chart_mode));
            map.put("layout/h71xx_item_dialog_table_0", Integer.valueOf(R.layout.h71xx_item_dialog_table));
            map.put("layout/h71xx_item_fold_notify_0", Integer.valueOf(R.layout.h71xx_item_fold_notify));
            map.put("layout/h71xx_item_light_mode_state_child_0", Integer.valueOf(R.layout.h71xx_item_light_mode_state_child));
            map.put("layout/h71xx_item_light_scene_0", Integer.valueOf(R.layout.h71xx_item_light_scene));
            map.put("layout/h71xx_item_mode_0", Integer.valueOf(R.layout.h71xx_item_mode));
            map.put("layout/h71xx_item_rhythm_gear_0", Integer.valueOf(R.layout.h71xx_item_rhythm_gear));
            map.put("layout/h71xx_item_rhythm_mode_0", Integer.valueOf(R.layout.h71xx_item_rhythm_mode));
            map.put("layout/h71xx_item_sensor_bind_0", Integer.valueOf(R.layout.h71xx_item_sensor_bind));
            map.put("layout/h71xx_item_timer_mode_0", Integer.valueOf(R.layout.h71xx_item_timer_mode));
            map.put("layout/h71xx_layout_abs_item_switch_0", Integer.valueOf(R.layout.h71xx_layout_abs_item_switch));
            map.put("layout/h71xx_layout_bind_sensor_0", Integer.valueOf(R.layout.h71xx_layout_bind_sensor));
            map.put("layout/h71xx_layout_bottom_item_0", Integer.valueOf(R.layout.h71xx_layout_bottom_item));
            map.put("layout/h71xx_layout_chart_view_0", Integer.valueOf(R.layout.h71xx_layout_chart_view));
            map.put("layout/h71xx_layout_connect_status_0", Integer.valueOf(R.layout.h71xx_layout_connect_status));
            map.put("layout/h71xx_layout_fold_notify_0", Integer.valueOf(R.layout.h71xx_layout_fold_notify));
            map.put("layout/h71xx_layout_header_humidifier_0", Integer.valueOf(R.layout.h71xx_layout_header_humidifier));
            map.put("layout/h71xx_layout_header_status_0", Integer.valueOf(R.layout.h71xx_layout_header_status));
            map.put("layout/h71xx_layout_light_mode_view_0", Integer.valueOf(R.layout.h71xx_layout_light_mode_view));
            map.put("layout/h71xx_layout_range_seek_bar_view_0", Integer.valueOf(R.layout.h71xx_layout_range_seek_bar_view));
            map.put("layout/h71xx_layout_rhythm_night_switch_0", Integer.valueOf(R.layout.h71xx_layout_rhythm_night_switch));
            map.put("layout/h71xx_layout_set_timer_mode_0", Integer.valueOf(R.layout.h71xx_layout_set_timer_mode));
            map.put("layout/h71xx_layout_setting_wash_remind_0", Integer.valueOf(R.layout.h71xx_layout_setting_wash_remind));
            map.put("layout/h71xx_layout_shake_angle_0", Integer.valueOf(R.layout.h71xx_layout_shake_angle));
            map.put("layout/h71xx_layout_shop_accessory_0", Integer.valueOf(R.layout.h71xx_layout_shop_accessory));
            map.put("layout/h71xx_layout_timer_mode_auto_0", Integer.valueOf(R.layout.h71xx_layout_timer_mode_auto));
            map.put("layout/h71xx_layout_timerset_header_0", Integer.valueOf(R.layout.h71xx_layout_timerset_header));
            map.put("layout/h71xx_layout_timerset_header_v2_0", Integer.valueOf(R.layout.h71xx_layout_timerset_header_v2));
            map.put("layout/h71xx_popup_alert_0", Integer.valueOf(R.layout.h71xx_popup_alert));
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(65);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.ac_shared_setting, 1);
        sparseIntArray.put(R.layout.h71xx_ac_pre_guide_4_single_btn, 2);
        sparseIntArray.put(R.layout.h71xx_activity_abs_pact_adjust, 3);
        sparseIntArray.put(R.layout.h71xx_activity_air_charts, 4);
        sparseIntArray.put(R.layout.h71xx_activity_light, 5);
        sparseIntArray.put(R.layout.h71xx_activity_sensor_bind, 6);
        sparseIntArray.put(R.layout.h71xx_activity_un_bind_sensor, 7);
        sparseIntArray.put(R.layout.h71xx_activity_wash_remind, 8);
        sparseIntArray.put(R.layout.h71xx_component_ac_set_time_v3_layout, 9);
        sparseIntArray.put(R.layout.h71xx_component_ac_show_time_v3, 10);
        sparseIntArray.put(R.layout.h71xx_component_bind_airquality, 11);
        sparseIntArray.put(R.layout.h71xx_component_chart_data, 12);
        sparseIntArray.put(R.layout.h71xx_component_light_indicator, 13);
        sparseIntArray.put(R.layout.h71xx_component_lock, 14);
        sparseIntArray.put(R.layout.h71xx_component_timer, 15);
        sparseIntArray.put(R.layout.h71xx_delegate_diy_mode, 16);
        sparseIntArray.put(R.layout.h71xx_delegate_scene_mode, 17);
        sparseIntArray.put(R.layout.h71xx_delegate_state_mode, 18);
        sparseIntArray.put(R.layout.h71xx_dialog_half_screen, 19);
        sparseIntArray.put(R.layout.h71xx_dialog_light_diy_effect, 20);
        sparseIntArray.put(R.layout.h71xx_dialog_light_state_tab, 21);
        sparseIntArray.put(R.layout.h71xx_dialog_nightlight_detail, 22);
        sparseIntArray.put(R.layout.h71xx_dialog_nightlight_rhythm, 23);
        sparseIntArray.put(R.layout.h71xx_dialog_table, 24);
        sparseIntArray.put(R.layout.h71xx_dialog_time4date_period, 25);
        sparseIntArray.put(R.layout.h71xx_dialog_wash_remind_timer_set, 26);
        sparseIntArray.put(R.layout.h71xx_fragment_auto_scene_list, 27);
        sparseIntArray.put(R.layout.h71xx_fragment_auto_scene_recommend, 28);
        sparseIntArray.put(R.layout.h71xx_fragment_nightlight_color, 29);
        sparseIntArray.put(R.layout.h71xx_fragment_nightlight_default, 30);
        sparseIntArray.put(R.layout.h71xx_fragment_nightlight_detail, 31);
        sparseIntArray.put(R.layout.h71xx_fragment_nightlight_diy, 32);
        sparseIntArray.put(R.layout.h71xx_fragment_nightlight_rhythm, 33);
        sparseIntArray.put(R.layout.h71xx_fragment_nightlight_scene, 34);
        sparseIntArray.put(R.layout.h71xx_fragment_recommend_feedback, 35);
        sparseIntArray.put(R.layout.h71xx_item_auto_scenes, 36);
        sparseIntArray.put(R.layout.h71xx_item_chart_mode, 37);
        sparseIntArray.put(R.layout.h71xx_item_dialog_table, 38);
        sparseIntArray.put(R.layout.h71xx_item_fold_notify, 39);
        sparseIntArray.put(R.layout.h71xx_item_light_mode_state_child, 40);
        sparseIntArray.put(R.layout.h71xx_item_light_scene, 41);
        sparseIntArray.put(R.layout.h71xx_item_mode, 42);
        sparseIntArray.put(R.layout.h71xx_item_rhythm_gear, 43);
        sparseIntArray.put(R.layout.h71xx_item_rhythm_mode, 44);
        sparseIntArray.put(R.layout.h71xx_item_sensor_bind, 45);
        sparseIntArray.put(R.layout.h71xx_item_timer_mode, 46);
        sparseIntArray.put(R.layout.h71xx_layout_abs_item_switch, 47);
        sparseIntArray.put(R.layout.h71xx_layout_bind_sensor, 48);
        sparseIntArray.put(R.layout.h71xx_layout_bottom_item, 49);
        sparseIntArray.put(R.layout.h71xx_layout_chart_view, 50);
        sparseIntArray.put(R.layout.h71xx_layout_connect_status, 51);
        sparseIntArray.put(R.layout.h71xx_layout_fold_notify, 52);
        sparseIntArray.put(R.layout.h71xx_layout_header_humidifier, 53);
        sparseIntArray.put(R.layout.h71xx_layout_header_status, 54);
        sparseIntArray.put(R.layout.h71xx_layout_light_mode_view, 55);
        sparseIntArray.put(R.layout.h71xx_layout_range_seek_bar_view, 56);
        sparseIntArray.put(R.layout.h71xx_layout_rhythm_night_switch, 57);
        sparseIntArray.put(R.layout.h71xx_layout_set_timer_mode, 58);
        sparseIntArray.put(R.layout.h71xx_layout_setting_wash_remind, 59);
        sparseIntArray.put(R.layout.h71xx_layout_shake_angle, 60);
        sparseIntArray.put(R.layout.h71xx_layout_shop_accessory, 61);
        sparseIntArray.put(R.layout.h71xx_layout_timer_mode_auto, 62);
        sparseIntArray.put(R.layout.h71xx_layout_timerset_header, 63);
        sparseIntArray.put(R.layout.h71xx_layout_timerset_header_v2, 64);
        sparseIntArray.put(R.layout.h71xx_popup_alert, 65);
    }

    private final ViewDataBinding internalGetViewDataBinding0(DataBindingComponent dataBindingComponent, View view, int i2, Object obj) {
        switch (i2) {
            case 1:
                if ("layout/ac_shared_setting_0".equals(obj)) {
                    return new AcSharedSettingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for ac_shared_setting is invalid. Received: " + obj);
            case 2:
                if ("layout/h71xx_ac_pre_guide_4_single_btn_0".equals(obj)) {
                    return new H71xxAcPreGuide4SingleBtnBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_ac_pre_guide_4_single_btn is invalid. Received: " + obj);
            case 3:
                if ("layout/h71xx_activity_abs_pact_adjust_0".equals(obj)) {
                    return new H71xxActivityAbsPactAdjustBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_activity_abs_pact_adjust is invalid. Received: " + obj);
            case 4:
                if ("layout/h71xx_activity_air_charts_0".equals(obj)) {
                    return new H71xxActivityAirChartsBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_activity_air_charts is invalid. Received: " + obj);
            case 5:
                if ("layout/h71xx_activity_light_0".equals(obj)) {
                    return new H71xxActivityLightBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_activity_light is invalid. Received: " + obj);
            case 6:
                if ("layout/h71xx_activity_sensor_bind_0".equals(obj)) {
                    return new H71xxActivitySensorBindBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_activity_sensor_bind is invalid. Received: " + obj);
            case 7:
                if ("layout/h71xx_activity_un_bind_sensor_0".equals(obj)) {
                    return new H71xxActivityUnBindSensorBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_activity_un_bind_sensor is invalid. Received: " + obj);
            case 8:
                if ("layout/h71xx_activity_wash_remind_0".equals(obj)) {
                    return new H71xxActivityWashRemindBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_activity_wash_remind is invalid. Received: " + obj);
            case 9:
                if ("layout/h71xx_component_ac_set_time_v3_layout_0".equals(obj)) {
                    return new H71xxComponentAcSetTimeV3LayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_component_ac_set_time_v3_layout is invalid. Received: " + obj);
            case 10:
                if ("layout/h71xx_component_ac_show_time_v3_0".equals(obj)) {
                    return new H71xxComponentAcShowTimeV3BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_component_ac_show_time_v3 is invalid. Received: " + obj);
            case 11:
                if ("layout/h71xx_component_bind_airquality_0".equals(obj)) {
                    return new H71xxComponentBindAirqualityBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_component_bind_airquality is invalid. Received: " + obj);
            case 12:
                if ("layout/h71xx_component_chart_data_0".equals(obj)) {
                    return new H71xxComponentChartDataBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_component_chart_data is invalid. Received: " + obj);
            case 13:
                if ("layout/h71xx_component_light_indicator_0".equals(obj)) {
                    return new H71xxComponentLightIndicatorBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_component_light_indicator is invalid. Received: " + obj);
            case 14:
                if ("layout/h71xx_component_lock_0".equals(obj)) {
                    return new H71xxComponentLockBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_component_lock is invalid. Received: " + obj);
            case 15:
                if ("layout/h71xx_component_timer_0".equals(obj)) {
                    return new H71xxComponentTimerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_component_timer is invalid. Received: " + obj);
            case 16:
                if ("layout/h71xx_delegate_diy_mode_0".equals(obj)) {
                    return new H71xxDelegateDiyModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_delegate_diy_mode is invalid. Received: " + obj);
            case 17:
                if ("layout/h71xx_delegate_scene_mode_0".equals(obj)) {
                    return new H71xxDelegateSceneModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_delegate_scene_mode is invalid. Received: " + obj);
            case 18:
                if ("layout/h71xx_delegate_state_mode_0".equals(obj)) {
                    return new H71xxDelegateStateModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_delegate_state_mode is invalid. Received: " + obj);
            case 19:
                if ("layout/h71xx_dialog_half_screen_0".equals(obj)) {
                    return new H71xxDialogHalfScreenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_half_screen is invalid. Received: " + obj);
            case 20:
                if ("layout/h71xx_dialog_light_diy_effect_0".equals(obj)) {
                    return new H71xxDialogLightDiyEffectBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_light_diy_effect is invalid. Received: " + obj);
            case 21:
                if ("layout/h71xx_dialog_light_state_tab_0".equals(obj)) {
                    return new H71xxDialogLightStateTabBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_light_state_tab is invalid. Received: " + obj);
            case 22:
                if ("layout/h71xx_dialog_nightlight_detail_0".equals(obj)) {
                    return new H71xxDialogNightlightDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_nightlight_detail is invalid. Received: " + obj);
            case 23:
                if ("layout/h71xx_dialog_nightlight_rhythm_0".equals(obj)) {
                    return new H71xxDialogNightlightRhythmBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_nightlight_rhythm is invalid. Received: " + obj);
            case 24:
                if ("layout/h71xx_dialog_table_0".equals(obj)) {
                    return new H71xxDialogTableBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_table is invalid. Received: " + obj);
            case 25:
                if ("layout/h71xx_dialog_time4date_period_0".equals(obj)) {
                    return new H71xxDialogTime4datePeriodBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_time4date_period is invalid. Received: " + obj);
            case 26:
                if ("layout/h71xx_dialog_wash_remind_timer_set_0".equals(obj)) {
                    return new H71xxDialogWashRemindTimerSetBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_dialog_wash_remind_timer_set is invalid. Received: " + obj);
            case 27:
                if ("layout/h71xx_fragment_auto_scene_list_0".equals(obj)) {
                    return new H71xxFragmentAutoSceneListBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_auto_scene_list is invalid. Received: " + obj);
            case 28:
                if ("layout/h71xx_fragment_auto_scene_recommend_0".equals(obj)) {
                    return new H71xxFragmentAutoSceneRecommendBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_auto_scene_recommend is invalid. Received: " + obj);
            case 29:
                if ("layout/h71xx_fragment_nightlight_color_0".equals(obj)) {
                    return new H71xxFragmentNightlightColorBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_nightlight_color is invalid. Received: " + obj);
            case 30:
                if ("layout/h71xx_fragment_nightlight_default_0".equals(obj)) {
                    return new H71xxFragmentNightlightDefaultBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_nightlight_default is invalid. Received: " + obj);
            case 31:
                if ("layout/h71xx_fragment_nightlight_detail_0".equals(obj)) {
                    return new H71xxFragmentNightlightDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_nightlight_detail is invalid. Received: " + obj);
            case 32:
                if ("layout/h71xx_fragment_nightlight_diy_0".equals(obj)) {
                    return new H71xxFragmentNightlightDiyBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_nightlight_diy is invalid. Received: " + obj);
            case 33:
                if ("layout/h71xx_fragment_nightlight_rhythm_0".equals(obj)) {
                    return new H71xxFragmentNightlightRhythmBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_nightlight_rhythm is invalid. Received: " + obj);
            case 34:
                if ("layout/h71xx_fragment_nightlight_scene_0".equals(obj)) {
                    return new H71xxFragmentNightlightSceneBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_nightlight_scene is invalid. Received: " + obj);
            case 35:
                if ("layout/h71xx_fragment_recommend_feedback_0".equals(obj)) {
                    return new H71xxFragmentRecommendFeedbackBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_fragment_recommend_feedback is invalid. Received: " + obj);
            case 36:
                if ("layout/h71xx_item_auto_scenes_0".equals(obj)) {
                    return new H71xxItemAutoScenesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_auto_scenes is invalid. Received: " + obj);
            case 37:
                if ("layout/h71xx_item_chart_mode_0".equals(obj)) {
                    return new H71xxItemChartModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_chart_mode is invalid. Received: " + obj);
            case 38:
                if ("layout/h71xx_item_dialog_table_0".equals(obj)) {
                    return new H71xxItemDialogTableBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_dialog_table is invalid. Received: " + obj);
            case 39:
                if ("layout/h71xx_item_fold_notify_0".equals(obj)) {
                    return new H71xxItemFoldNotifyBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_fold_notify is invalid. Received: " + obj);
            case 40:
                if ("layout/h71xx_item_light_mode_state_child_0".equals(obj)) {
                    return new H71xxItemLightModeStateChildBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_light_mode_state_child is invalid. Received: " + obj);
            case 41:
                if ("layout/h71xx_item_light_scene_0".equals(obj)) {
                    return new H71xxItemLightSceneBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_light_scene is invalid. Received: " + obj);
            case 42:
                if ("layout/h71xx_item_mode_0".equals(obj)) {
                    return new H71xxItemModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_mode is invalid. Received: " + obj);
            case 43:
                if ("layout/h71xx_item_rhythm_gear_0".equals(obj)) {
                    return new H71xxItemRhythmGearBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_rhythm_gear is invalid. Received: " + obj);
            case 44:
                if ("layout/h71xx_item_rhythm_mode_0".equals(obj)) {
                    return new H71xxItemRhythmModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_rhythm_mode is invalid. Received: " + obj);
            case 45:
                if ("layout/h71xx_item_sensor_bind_0".equals(obj)) {
                    return new H71xxItemSensorBindBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_sensor_bind is invalid. Received: " + obj);
            case 46:
                if ("layout/h71xx_item_timer_mode_0".equals(obj)) {
                    return new H71xxItemTimerModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_item_timer_mode is invalid. Received: " + obj);
            case 47:
                if ("layout/h71xx_layout_abs_item_switch_0".equals(obj)) {
                    return new H71xxLayoutAbsItemSwitchBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_abs_item_switch is invalid. Received: " + obj);
            case 48:
                if ("layout/h71xx_layout_bind_sensor_0".equals(obj)) {
                    return new H71xxLayoutBindSensorBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_bind_sensor is invalid. Received: " + obj);
            case 49:
                if ("layout/h71xx_layout_bottom_item_0".equals(obj)) {
                    return new H71xxLayoutBottomItemBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_bottom_item is invalid. Received: " + obj);
            case 50:
                if ("layout/h71xx_layout_chart_view_0".equals(obj)) {
                    return new H71xxLayoutChartViewBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_chart_view is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final ViewDataBinding internalGetViewDataBinding1(DataBindingComponent dataBindingComponent, View view, int i2, Object obj) {
        switch (i2) {
            case 51:
                if ("layout/h71xx_layout_connect_status_0".equals(obj)) {
                    return new H71xxLayoutConnectStatusBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_connect_status is invalid. Received: " + obj);
            case 52:
                if ("layout/h71xx_layout_fold_notify_0".equals(obj)) {
                    return new H71xxLayoutFoldNotifyBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_fold_notify is invalid. Received: " + obj);
            case 53:
                if ("layout/h71xx_layout_header_humidifier_0".equals(obj)) {
                    return new H71xxLayoutHeaderHumidifierBindingImpl(dataBindingComponent, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_header_humidifier is invalid. Received: " + obj);
            case 54:
                if ("layout/h71xx_layout_header_status_0".equals(obj)) {
                    return new H71xxLayoutHeaderStatusBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_header_status is invalid. Received: " + obj);
            case 55:
                if ("layout/h71xx_layout_light_mode_view_0".equals(obj)) {
                    return new H71xxLayoutLightModeViewBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_light_mode_view is invalid. Received: " + obj);
            case 56:
                if ("layout/h71xx_layout_range_seek_bar_view_0".equals(obj)) {
                    return new H71xxLayoutRangeSeekBarViewBindingImpl(dataBindingComponent, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_range_seek_bar_view is invalid. Received: " + obj);
            case 57:
                if ("layout/h71xx_layout_rhythm_night_switch_0".equals(obj)) {
                    return new H71xxLayoutRhythmNightSwitchBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_rhythm_night_switch is invalid. Received: " + obj);
            case 58:
                if ("layout/h71xx_layout_set_timer_mode_0".equals(obj)) {
                    return new H71xxLayoutSetTimerModeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_set_timer_mode is invalid. Received: " + obj);
            case 59:
                if ("layout/h71xx_layout_setting_wash_remind_0".equals(obj)) {
                    return new H71xxLayoutSettingWashRemindBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_setting_wash_remind is invalid. Received: " + obj);
            case 60:
                if ("layout/h71xx_layout_shake_angle_0".equals(obj)) {
                    return new H71xxLayoutShakeAngleBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_shake_angle is invalid. Received: " + obj);
            case 61:
                if ("layout/h71xx_layout_shop_accessory_0".equals(obj)) {
                    return new H71xxLayoutShopAccessoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_shop_accessory is invalid. Received: " + obj);
            case 62:
                if ("layout/h71xx_layout_timer_mode_auto_0".equals(obj)) {
                    return new H71xxLayoutTimerModeAutoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_timer_mode_auto is invalid. Received: " + obj);
            case 63:
                if ("layout/h71xx_layout_timerset_header_0".equals(obj)) {
                    return new H71xxLayoutTimersetHeaderBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_timerset_header is invalid. Received: " + obj);
            case 64:
                if ("layout/h71xx_layout_timerset_header_v2_0".equals(obj)) {
                    return new H71xxLayoutTimersetHeaderV2BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_timerset_header_v2 is invalid. Received: " + obj);
            case 65:
                if ("layout/h71xx_popup_alert_0".equals(obj)) {
                    return new H71xxPopupAlertBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for h71xx_popup_alert is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.chad.library.DataBinderMapperImpl());
        arrayList.add(new com.govee.base2home.DataBinderMapperImpl());
        arrayList.add(new com.govee.base2kt.DataBinderMapperImpl());
        arrayList.add(new com.govee.base2light.DataBinderMapperImpl());
        arrayList.add(new com.govee.base2newth.DataBinderMapperImpl());
        arrayList.add(new com.govee.ctlchannel.DataBinderMapperImpl());
        arrayList.add(new com.govee.matisse.DataBinderMapperImpl());
        arrayList.add(new com.ihoment.base2app.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i2) {
        return InnerBrLookup.f75956a.get(i2);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i2) {
        int i3 = INTERNAL_LAYOUT_ID_LOOKUP.get(i2);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i5 = (i3 - 1) / 50;
        if (i5 == 0) {
            return internalGetViewDataBinding0(dataBindingComponent, view, i3, tag);
        }
        if (i5 != 1) {
            return null;
        }
        return internalGetViewDataBinding1(dataBindingComponent, view, i3, tag);
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.f75957a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i2) {
        int i3;
        if (viewArr != null && viewArr.length != 0 && (i3 = INTERNAL_LAYOUT_ID_LOOKUP.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i3 == 53) {
                if ("layout/h71xx_layout_header_humidifier_0".equals(tag)) {
                    return new H71xxLayoutHeaderHumidifierBindingImpl(dataBindingComponent, viewArr);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_header_humidifier is invalid. Received: " + tag);
            }
            if (i3 == 56) {
                if ("layout/h71xx_layout_range_seek_bar_view_0".equals(tag)) {
                    return new H71xxLayoutRangeSeekBarViewBindingImpl(dataBindingComponent, viewArr);
                }
                throw new IllegalArgumentException("The tag for h71xx_layout_range_seek_bar_view is invalid. Received: " + tag);
            }
        }
        return null;
    }
}