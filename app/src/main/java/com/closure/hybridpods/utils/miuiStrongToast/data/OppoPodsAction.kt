package com.closure.hybridpods.utils.miuiStrongToast.data

/**
 * Broadcast actions shared by the hooked processes (Bluetooth, Milink, SystemUI, Settings)
 * and the app UI. They are the one contract every layer agrees on, so every action either
 * predecessor defined is kept: the MOONDROP-only controls from HyperDrop and the OPPO-only
 * controls from OppoPods sit side by side, and a session only ever emits the ones its
 * vendor supports.
 */
object OppoPodsAction {
    const val ACTION_PODS_UI_INIT = "com.closure.hybridpods.action.ui_init"
    const val ACTION_PODS_UI_CLOSED = "com.closure.hybridpods.action.ui_closed"
    const val ACTION_MODULE_BLUETOOTH_SERVICE_ALIVE = "com.closure.hybridpods.action.module_bluetooth_service_alive"

    const val ACTION_PODS_CONNECTED = "com.closure.hybridpods.action.pods_connected"
    const val ACTION_PODS_DISCONNECTED = "com.closure.hybridpods.action.pods_disconnected"
    const val ACTION_CONNECT_POD_REQUEST = "com.closure.hybridpods.action.connect_pod_request"
    const val ACTION_DISCONNECT_POD_REQUEST = "com.closure.hybridpods.action.disconnect_pod_request"
    const val ACTION_PODS_CONNECTION_STATE_CHANGED = "com.closure.hybridpods.action.pods_connection_state_changed"

    const val ACTION_PODS_BATTERY_CHANGED = "com.closure.hybridpods.action.pods_battery_changed"
    const val ACTION_PODS_WEAR_STATUS_CHANGED = "com.closure.hybridpods.action.pods_wear_status_changed"

    const val ACTION_ANC_SELECT = "com.closure.hybridpods.action.anc_select"
    const val ACTION_PODS_ANC_CHANGED = "com.closure.hybridpods.action.pods_anc_select"
    const val ACTION_PODS_SMART_ANC_LEVEL_CHANGED = "com.closure.hybridpods.action.pods_smart_anc_level_changed"
    const val ACTION_CYCLE_ANC = "com.closure.hybridpods.action.cycle_anc"

    const val ACTION_GET_PODS_MAC = "com.closure.hybridpods.action.get_pods_mac"
    const val ACTION_PODS_MAC_RECEIVED = "com.closure.hybridpods.action.get_pods_mac"
    const val ACTION_REFRESH_STATUS = "com.closure.hybridpods.action.refresh_status"

    // Noise control extras.
    const val ACTION_TRANSPARENCY_VOCAL_ENHANCEMENT_SET = "com.closure.hybridpods.action.transparency_vocal_enhancement_set"
    const val ACTION_PODS_TRANSPARENCY_VOCAL_ENHANCEMENT_CHANGED = "com.closure.hybridpods.action.pods_transparency_vocal_enhancement_changed"
    const val ACTION_SPATIAL_AUDIO_SET = "com.closure.hybridpods.action.spatial_audio_set"
    const val ACTION_PODS_SPATIAL_AUDIO_CHANGED = "com.closure.hybridpods.action.pods_spatial_audio_changed"

    // EQ: MOONDROP presets, OPPO presets and custom slots, MOONDROP parametric bands.
    const val ACTION_EQ_PRESET_SET = "com.closure.hybridpods.action.eq_preset_set"
    const val ACTION_PODS_EQ_PRESET_CHANGED = "com.closure.hybridpods.action.pods_eq_preset_changed"
    const val ACTION_EQ_PRESET_SAVE = "com.closure.hybridpods.action.eq_preset_save"
    const val ACTION_EQ_PRESET_DELETE = "com.closure.hybridpods.action.eq_preset_delete"
    const val EXTRA_EQ_ENTRIES_JSON = "eq_entries_json"
    const val ACTION_PEQ_QUERY = "com.closure.hybridpods.action.peq_query"
    const val ACTION_PEQ_WRITE = "com.closure.hybridpods.action.peq_write"
    const val ACTION_PODS_PEQ_CHANGED = "com.closure.hybridpods.action.pods_peq_changed"

    // OPPO switch features.
    const val ACTION_GAME_MODE_SET = "com.closure.hybridpods.action.game_mode_set"
    const val ACTION_PODS_GAME_MODE_CHANGED = "com.closure.hybridpods.action.pods_game_mode_changed"
    const val ACTION_AUTO_GAME_MODE_CHANGED = "com.closure.hybridpods.action.auto_game_mode_changed"
    const val ACTION_HI_RES_SET = "com.closure.hybridpods.action.hi_res_set"
    const val ACTION_PODS_HI_RES_CHANGED = "com.closure.hybridpods.action.pods_hi_res_changed"
    const val ACTION_DUAL_DEVICE_CONNECTION_SET = "com.closure.hybridpods.action.dual_device_connection_set"
    const val ACTION_PODS_DUAL_DEVICE_CONNECTION_CHANGED = "com.closure.hybridpods.action.pods_dual_device_connection_changed"

    // MOONDROP controls (GAIA feature-profile gated).
    const val ACTION_GAIN_LEVEL_SET = "com.closure.hybridpods.action.gain_level_set"
    const val ACTION_PODS_GAIN_LEVEL_CHANGED = "com.closure.hybridpods.action.pods_gain_level_changed"
    const val ACTION_LED_STATE_SET = "com.closure.hybridpods.action.led_state_set"
    const val ACTION_PODS_LED_STATE_CHANGED = "com.closure.hybridpods.action.pods_led_state_changed"
    const val ACTION_PROMPT_TONE_SET = "com.closure.hybridpods.action.prompt_tone_set"
    const val ACTION_PROMPT_VOLUME_SET = "com.closure.hybridpods.action.prompt_volume_set"
    const val ACTION_PROMPT_TONE_CHANGED = "com.closure.hybridpods.action.prompt_tone_changed"
    const val ACTION_HEAD_TRACKING_SET = "com.closure.hybridpods.action.head_tracking_set"
    const val ACTION_HEAD_TRACKING_CHANGED = "com.closure.hybridpods.action.head_tracking_changed"
    const val ACTION_LHDC_SET = "com.closure.hybridpods.action.lhdc_set"
    const val ACTION_LHDC_CHANGED = "com.closure.hybridpods.action.lhdc_changed"
    const val ACTION_LC3_SET = "com.closure.hybridpods.action.lc3_set"
    const val ACTION_LC3_CHANGED = "com.closure.hybridpods.action.lc3_changed"
    const val ACTION_LDAC_SET = "com.closure.hybridpods.action.ldac_set"
    const val ACTION_LDAC_CHANGED = "com.closure.hybridpods.action.ldac_changed"
    // HyperDrop used one action for both directions of the dual-connection switch; OppoPods
    // split them, and the session echoes the device state on the _CHANGED one.
    const val ACTION_DUAL_CONNECTION_SET = "com.closure.hybridpods.action.dual_connection_set"
    const val ACTION_DUAL_CONNECTION_CHANGED = "com.closure.hybridpods.action.dual_connection_changed"

    // OPPO connection popup and artwork colour.
    const val ACTION_PODS_CONNECTION_POPUP = "com.closure.hybridpods.action.pods_connection_popup"
    const val EXTRA_CONNECTION_POPUP_EVENT_TIME = "connection_popup_event_time"
    const val ACTION_PODS_ARTWORK_COLOR = "com.closure.hybridpods.action.pods_artwork_color"
    const val EXTRA_LE_AUDIO_ADDRESSES = "le_audio_addresses"

    // OPPO fit test and hearing enhancement.
    const val ACTION_CALIBRATION_COMMAND = "com.closure.hybridpods.action.calibration_command"
    const val ACTION_PODS_CALIBRATION_STATE = "com.closure.hybridpods.action.pods_calibration_state"
    const val EXTRA_CALIBRATION_JSON = "calibration_json"
    const val EXTRA_CALIBRATION_PROFILE = "calibration_profile_json"
    const val EXTRA_CALIBRATION_COMMAND = "calibration_command"
    const val EXTRA_CALIBRATION_HEARD = "calibration_heard"
    const val EXTRA_CALIBRATION_LEVEL = "calibration_level"
    const val EXTRA_CALIBRATION_RELEASED = "calibration_released"
    const val EXTRA_CALIBRATION_ENABLED = "calibration_enabled"
    const val EXTRA_CALIBRATION_NAME = "calibration_name"
    const val EXTRA_CALIBRATION_PREVIEW = "calibration_preview"

    // RFCOMM debug console.
    const val ACTION_RFCOMM_LOG_CONNECT = "com.closure.hybridpods.action.rfcomm_log_connect"
    const val ACTION_RFCOMM_LOG_DISCONNECT = "com.closure.hybridpods.action.rfcomm_log_disconnect"
    const val ACTION_RFCOMM_LOG_CLEAR = "com.closure.hybridpods.action.rfcomm_log_clear"
    const val ACTION_RFCOMM_LOG = "com.closure.hybridpods.action.rfcomm_log"
    const val ACTION_RFCOMM_DEBUG_SEND = "com.closure.hybridpods.action.rfcomm_debug_send"

    // Cross-process preference sync (app -> Bluetooth / Milink).
    const val ACTION_ADAPTIVE_MODE_CHANGED = "com.closure.hybridpods.action.adaptive_mode_changed"
    const val ACTION_CONFIG_CHANGED = "com.closure.hybridpods.action.config_changed"

    // Yielding the control channel to the official MOONDROP app while it is running.
    const val ACTION_OFFICIAL_APP_PRESENCE = "com.closure.hybridpods.action.official_app_presence"
    const val ACTION_CONTROL_YIELDED = "com.closure.hybridpods.action.control_yielded"
    const val ACTION_CONTROL_RESUMED = "com.closure.hybridpods.action.control_resumed"
    const val EXTRA_OFFICIAL_APP_PACKAGE = "com.closure.hybridpods.extra.official_app_package"
}
