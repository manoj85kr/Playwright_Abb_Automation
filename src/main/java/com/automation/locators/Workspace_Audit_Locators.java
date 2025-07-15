package com.automation.locators;

/**
 * Locators for Workspace Audit functionality
 */
public class Workspace_Audit_Locators {

	// Workspace Audit Icon
	public static final String workspaceAuditIcon = "//button[contains(@class, 'MuiButton-outlined') and .//img[contains(@src, 'monitoring_btn.svg')]]";

	// Workspace Audit Tab
	public static final String workspaceAuditTab = "//*[contains(text(),'Workspace Audit')]";

	// Workspace Name in Audit Tab
	public static final String workspaceNameInAuditTab = "//span[@data-testid and @aria-label]";

	// Side Hug
	public static final String sideHug = "//div[contains(@class, 'MuiDrawer-paper') and contains(@class, 'MuiDrawer-paperAnchorRight') and .//h2[text()='Summary']]";

	// Module Name
	public static final String moduleName = "//td[contains(text(),'Module')]/following-sibling::td";

	// Training Details
	public static final String trainingDetails = "//td[contains(text(),'Training Details')]/following-sibling::td";

	// Training Status
	public static final String trainingStatus = "//td[contains(text(),'Training Status')]/following-sibling::td";

	    // Close Side Hug Button
    public static final String closeSideHugButton = "//*[@name='cross' and contains(@class, 'styles_cross_icon')]";

	// Alternative locators for better compatibility
	public static final String workspaceAuditIconAlt = "//*[contains(@class,'audit-icon') or contains(@aria-label,'audit') or contains(@class,'MuiButton') and .//img[contains(@src, 'monitoring')]]";

	public static final String workspaceAuditTabAlt = "//*[contains(text(),'Audit') or contains(@class,'audit-tab')]";

	public static final String workspaceNameInAuditTabAlt = "//span[@data-testid]";

	public static final String sideHugAlt = "//div[contains(@class,'MuiDrawer-paper') or contains(@class,'styles_summaryContainer__aShjT') or .//h2[text()='Summary']]";

	public static final String moduleNameAlt = "//*[contains(text(),'Content') or contains(@class,'module-name')]";

	public static final String trainingDetailsAlt = "//*[contains(text(),'Content Added') or contains(@class,'training-details')]";

	public static final String trainingStatusAlt = "//*[contains(text(),'Success') or contains(@class,'training-status')]";

	    public static final String closeSideHugButtonAlt = "//*[contains(@aria-label,'close') or contains(@class,'close-button') or contains(@class,'styles_cross_icon') or @name='cross']";
}