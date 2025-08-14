package com.automation.locators;

public class SkillsSettingsLocators {

// ==================== SKILLS LISTING PAGE ====================

	/**
	 * Skills listing page container
	 */
	public static final String SKILLS_LISTING_CONTAINER = "[data-testid='skills-listing-container']";

	/**
	 * Add Skills button
	 */
	public static final String ADD_SKILLS_BUTTON = "[data-testid='add-skills-button']";

	/**
	 * Individual skill item in the listing
	 */
	public static final String SKILL_ITEM = "[data-testid='skill-item']";

	/**
	 * Settings icon for each skill
	 */
	public static final String SETTINGS_ICON = "[data-testid='skill-settings-icon']";

	/**
	 * Skill name display
	 */
	public static final String SKILL_NAME = "[data-testid='skill-name']";

	/**
	 * Skill description display
	 */
	public static final String SKILL_DESCRIPTION = "[data-testid='skill-description']";

	// ==================== SETTINGS SIDE HUG ====================

	/**
	 * Settings Side Hug container
	 */
	public static final String SETTINGS_SIDE_HUG = "[data-testid='settings-side-hug']";

	/**
	 * Close button in Settings Side Hug
	 */
	public static final String CLOSE_BUTTON = "[data-testid='close-button']";

	/**
	 * Settings Side Hug header
	 */
	public static final String SIDE_HUG_HEADER = "[data-testid='side-hug-header']";

	// ==================== INHERIT AGENT SETTINGS ====================

	/**
	 * Inherit Agent Settings section
	 */
	public static final String INHERIT_AGENT_SETTINGS_SECTION = "[data-testid='inherit-agent-settings-section']";

	/**
	 * Inherit Agent Settings label
	 */
	public static final String INHERIT_AGENT_SETTINGS_LABEL = "[data-testid='inherit-agent-settings-label']";

	/**
	 * Inherit Agent Settings toggle button
	 */
	public static final String INHERIT_AGENT_SETTINGS_TOGGLE = "[data-testid='inherit-agent-settings-toggle']";

	/**
	 * Inherit Agent Settings sub text
	 */
	public static final String INHERIT_AGENT_SETTINGS_SUBTEXT = "[data-testid='inherit-agent-settings-subtext']";

	// ==================== CUSTOM SKILL SETTINGS ====================

	/**
	 * Custom Skill Settings section (when toggle is OFF)
	 */
	public static final String CUSTOM_SKILL_SETTINGS_SECTION = "[data-testid='custom-skill-settings-section']";

	/**
	 * LLM Configuration section
	 */
	public static final String LLM_CONFIGURATION_SECTION = "[data-testid='llm-configuration-section']";

	/**
	 * Model dropdown
	 */
	public static final String MODEL_DROPDOWN = "[data-testid='model-dropdown']";

	/**
	 * Model dropdown options
	 */
	public static final String MODEL_DROPDOWN_OPTIONS = "[data-testid='model-dropdown-option']";

	/**
	 * Max Token slider container
	 */
	public static final String MAX_TOKEN_SLIDER_CONTAINER = "[data-testid='max-token-slider-container']";

	/**
	 * Max Token slider
	 */
	public static final String MAX_TOKEN_SLIDER = "[data-testid='max-token-slider']";

	/**
	 * Max Token value display
	 */
	public static final String MAX_TOKEN_VALUE = "[data-testid='max-token-value']";

	/**
	 * Timeout configuration section
	 */
	public static final String TIMEOUT_CONFIGURATION_SECTION = "[data-testid='timeout-configuration-section']";

	/**
	 * Timeout input field
	 */
	public static final String TIMEOUT_INPUT = "[data-testid='timeout-input']";

	// ==================== ACTION BUTTONS ====================

	/**
	 * Save button for custom settings
	 */
	public static final String SAVE_BUTTON = "[data-testid='save-button']";

	/**
	 * Cancel button
	 */
	public static final String CANCEL_BUTTON = "[data-testid='cancel-button']";

	/**
	 * Reset button
	 */
	public static final String RESET_BUTTON = "[data-testid='reset-button']";

	// ==================== NOTIFICATIONS ====================

	/**
	 * Success notification toast
	 */
	public static final String SUCCESS_NOTIFICATION = "[data-testid='success-notification']";

	/**
	 * Error notification toast
	 */
	public static final String ERROR_NOTIFICATION = "[data-testid='error-notification']";

	/**
	 * Warning notification toast
	 */
	public static final String WARNING_NOTIFICATION = "[data-testid='warning-notification']";

	// ==================== LOADING STATES ====================

	/**
	 * Loading spinner
	 */
	public static final String LOADING_SPINNER = "[data-testid='loading-spinner']";

	/**
	 * Settings loading state
	 */
	public static final String SETTINGS_LOADING = "[data-testid='settings-loading']";

	// ==================== VALIDATION MESSAGES ====================

	/**
	 * Validation error messages
	 */
	public static final String VALIDATION_ERROR = "[data-testid='validation-error']";

	/**
	 * Required field indicators
	 */
	public static final String REQUIRED_FIELD_INDICATOR = "[data-testid='required-field-indicator']";

	// ==================== HELPER METHODS ====================

	/**
	 * Gets the settings icon for a specific skill by skill name
	 * 
	 * @param skillName the name of the skill
	 * @return selector for the specific skill's settings icon
	 */
	public static String getSettingsIconForSkill(String skillName) {
		return String.format("[data-testid='skill-item'][data-skill-name='%s'] %s", skillName, SETTINGS_ICON);
	}

	/**
	 * Gets the skill item by skill name
	 * 
	 * @param skillName the name of the skill
	 * @return selector for the specific skill item
	 */
	public static String getSkillItemByName(String skillName) {
		return String.format("[data-testid='skill-item'][data-skill-name='%s']", skillName);
	}

	/**
	 * Gets the model dropdown option by value
	 * 
	 * @param modelValue the model value to select
	 * @return selector for the specific model option
	 */
	public static String getModelOptionByValue(String modelValue) {
		return String.format("[data-testid='model-dropdown-option'][data-value='%s']", modelValue);
	}

	/**
	 * Gets the notification message by type
	 * 
	 * @param notificationType the type of notification (success, error, warning)
	 * @return selector for the specific notification
	 */
	public static String getNotificationByType(String notificationType) {
		return String.format("[data-testid='%s-notification']", notificationType);
	}

	// ==================== CSS SELECTORS (FALLBACK) ====================

	/**
	 * CSS selector for skills listing (fallback)
	 */
	public static final String SKILLS_LISTING_CSS = ".skills-listing";

	/**
	 * CSS selector for settings icon (fallback)
	 */
	public static final String SETTINGS_ICON_CSS = ".skill-settings-icon";

	/**
	 * CSS selector for side hug (fallback)
	 */
	public static final String SIDE_HUG_CSS = ".settings-side-hug";

	/**
	 * CSS selector for toggle button (fallback)
	 */
	public static final String TOGGLE_BUTTON_CSS = ".toggle-button";

	/**
	 * CSS selector for model dropdown (fallback)
	 */
	public static final String MODEL_DROPDOWN_CSS = ".model-dropdown";

	/**
	 * CSS selector for token slider (fallback)
	 */
	public static final String TOKEN_SLIDER_CSS = ".token-slider";
}
