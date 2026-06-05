package com.orangehrm.constants;


public final class AppConstants {

    private AppConstants() { /* No instantiation */ }

    public static final String LOGIN_PAGE_TITLE     = "OrangeHRM";
    public static final String DASHBOARD_PAGE_TITLE = "OrangeHRM";

    public static final String LOGIN_URL_PATH       = "/web/index.php/auth/login";
    public static final String DASHBOARD_URL_PATH   = "/web/index.php/dashboard/index";
    public static final String MY_INFO_URL_PATH     = "/web/index.php/pim/viewMyDetails";

    public static final String INVALID_CREDS_MSG    = "Invalid credentials";
    public static final String REQUIRED_FIELD_MSG   = "Required";

    public static final String MENU_ADMIN            = "Admin";
    public static final String MENU_PIM              = "PIM";
    public static final String MENU_LEAVE            = "Leave";
    public static final String MENU_TIME             = "Time";
    public static final String MENU_RECRUITMENT      = "Recruitment";
    public static final String MENU_MY_INFO          = "My Info";
    public static final String MENU_PERFORMANCE      = "Performance";
    public static final String MENU_DASHBOARD        = "Dashboard";
    public static final String MENU_DIRECTORY        = "Directory";
    public static final String MENU_MAINTENANCE      = "Maintenance";
    public static final String MENU_BUZZ             = "Buzz";

    public static final int SHORT_WAIT  = 5;
    public static final int MEDIUM_WAIT = 15;
    public static final int LONG_WAIT   = 30;

    public static final String EXCEL_DATA_PATH  =
            "src/test/resources/data/TestData.xlsx";
    public static final String LOGIN_SHEET      = "LoginData";
    public static final String EMPLOYEE_SHEET   = "EmployeeData";
}
