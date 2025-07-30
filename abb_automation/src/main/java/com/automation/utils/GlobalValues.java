package com.automation.utils;

public class GlobalValues {

	private static String generic_Workspace_Name;
	private static String commerce_Workspace_Name;

	public static String getGeneric_Workspace_Name() {
		return generic_Workspace_Name;
	}

	public static void setGeneric_Workspace_Name(String generic_Workspace_Name) {
		GlobalValues.generic_Workspace_Name = generic_Workspace_Name;
	}

	public static String getCommerce_Workspace_Name() {
		return commerce_Workspace_Name;
	}

	public static void setCommerce_Workspace_Name(String commerce_Workspace_Name) {
		GlobalValues.commerce_Workspace_Name = commerce_Workspace_Name;
	}

}
