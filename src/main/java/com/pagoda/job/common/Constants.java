package com.pagoda.job.common;

public class Constants {

	public static final String KOREA = "ko";
	public static final String ENGLISH = "en";
	public static final String CHINA = "zh";

	public static final String SYSTEM_ERROR_500 = "500";

	public static final String RET_CODE_SUCCESS = "100";
	public static final String RET_CODE_DUP = "101";
	public static final String RET_CODE_LOGIN_FAIL = "102";
	public static final String RET_CODE_LOGIN_FAIL_CHG_PW = "103";
	public static final String RET_CODE_ERROR = "200";
	public static final String ADMIN_LOG_NONE_IP= "201";

	/* USER SESSION CONSTANTS */
	public static final String PAGODA_SESSION_USER_MODE = "pagoda_user_mcode";
	public static final String PAGODA_SESSION_USER_EMAIL = "pagoda_user_email";
	public static final String PAGODA_SESSION_APP_ID = "pagoda_app_id";
	//public static final String PAGODA_LOG_SITE_NM = "JOPM";
	public static final String PAGODA_LOG_SITE_NM = "JPFT";
	public static final String PAGODA_LOG_LOGIN_NM = "잡파고다 사용자 사이트 로그인 성공";
	public static final String PAGODA_LOG_LOGOUT_NM = "잡파고다 사용자 사이트 로그아웃";
	public static final String PAGODA_LOG_LOGIN_FAIL_NM = "잡파고다 사용자 사이트 로그인 실패";

	public static final String PAGODA_LOG_SERCH_NM = "잡파고다 사용자 사이트 데이터 조회";
	public static final String PAGODA_LOG_CREATE_NM = "잡파고다 사용자 사이트 데이터 생성";
	public static final String PAGODA_LOG_UPDATE_NM = "잡파고다 사용자 사이트 데이터 저장";
	public static final String PAGODA_LOG_DELETE_NM = "잡파고다 사용자 사이트 데이터 삭제";

	/* ADMIN SESSION CONSTANTS */
	public static final String ADMIN_SESSION_ID = "pagoda_admin_id";
	public static final String ADMIN_SESSION_NM = "pagoda_admin_nm";
	public static final String ADMIN_SESSION_AUTH = "pagoda_admin_auth";
	public static final String ADMIN_SESSION_BRANCH = "pagoda_admin_branch";
	public static final String ADMIN_SESSION_MENUCD = "pagoda_admin_menucd";

	//public static final String ADMIN_LOG_SITE_NM = "JOPA";
	public static final String ADMIN_LOG_SITE_NM = "JPAM";
	public static final String ADMIN_LOG_LOGIN_NM = "잡파고다 어드민 사이트 로그인 성공";
	public static final String ADMIN_LOG_LOGOUT_NM = "잡파고다 어드민 사이트 로그아웃";
	public static final String ADMIN_LOG_LOGIN_FAIL_NM = "잡파고다 어드민 사이트 로그인 실패";

	public static final String ADMIN_LOG_SERCH_NM = "잡파고다 어드민 사이트 데이터 조회";
	public static final String ADMIN_LOG_CREATE_NM = "잡파고다 어드민 사이트 데이터 생성";
	public static final String ADMIN_LOG_UPDATE_NM = "잡파고다 어드민 사이트 데이터 저장";
	public static final String ADMIN_LOG_DELETE_NM = "잡파고다 어드민 사이트 데이터 삭제";


	/* PAMIS SESSION CONSTANTS */
	public static final String PAMIS_SESSION_ID = "pagoda_pamis_adminid";
	public static final String PAMIS_SESSION_LECTCODE = "pagoda_pamis_lectcode";

	/* LOG CONSTANTS */
	public static final int LOG_LOGIN = 1;
	public static final int LOG_LOGOUT = 2;
	public static final int LOG_LOGFAILE = 3;

	public static final int LOG_CREATE = 4;
	public static final int LOG_SEARCH = 5;
	public static final int LOG_UPDATE = 6;
	public static final int LOG_DELETE = 7;


	public static final String LOG_LOGIN_FLAG = "LI";
	public static final String LOG_LOGOUT_FLAG = "LO";
	public static final String LOG_LOGFAIL_FLAG = "LF";

	public static final String LOG_CREATE_FLAG = "C";
	public static final String LOG_SEARCH_FLAG = "R";
	public static final String LOG_UPDATE_FLAG = "U";
	public static final String LOG_DELETE_FLAG = "D";

}

