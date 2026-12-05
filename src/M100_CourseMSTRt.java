import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class M100_CourseMSTRt{
	/*
	コピペ用
	ArrayList<String>SearchWhCd					= new ArrayList<String>();
	ArrayList<String>SearchWHName				= new ArrayList<String>();
	ArrayList<String>SearchCourseGpCd			= new ArrayList<String>();
	ArrayList<String>SearchCourseGpName			= new ArrayList<String>();
	ArrayList<String>SearchCourseCd				= new ArrayList<String>();
	ArrayList<String>SearchCourseName			= new ArrayList<String>();
	ArrayList<String>SearchDriverWhCd			= new ArrayList<String>();
	ArrayList<String>SearchDriverWhName			= new ArrayList<String>();
	ArrayList<String>SearchDriverCompanyCd		= new ArrayList<String>();
	ArrayList<String>SearchDriverCompanyName	= new ArrayList<String>();
	ArrayList<String>SearchDriverCd				= new ArrayList<String>();
	ArrayList<String>SearchDriverName			= new ArrayList<String>();
	ArrayList<Integer>SearchSetBinNo			= new ArrayList<Integer>();
	ArrayList<String>SearchEntryDateStr			= new ArrayList<String>();
	ArrayList<String>SearchEntryDateEnd			= new ArrayList<String>();
	ArrayList<String>SearchUpdateDateStr		= new ArrayList<String>();
	ArrayList<String>SearchUpdateDateEnd		= new ArrayList<String>();
	boolean AllSearch	= false;
	
	Object[][] CourseMSTRt	= M100_CourseMSTRt.CourseMSTRt(
			SearchWhCd
			,SearchWHName
			,SearchCourseGpCd
			,SearchCourseGpName
			,SearchCourseCd
			,SearchCourseName
			,SearchDriverWhCd
			,SearchDriverWhName
			,SearchDriverCompanyCd
			,SearchDriverCompanyName
			,SearchDriverCd
			,SearchDriverName
			,SearchSetBinNo
			,SearchEntryDateStr
			,SearchEntryDateEnd
			,SearchUpdateDateStr
			,SearchUpdateDateEnd
			,AllSearch);
			
	String GetWhCd					= (String)CourseMSTRt[i][M100_CourseMSTRt.ColWhCd];
	String GetWHName				= (String)CourseMSTRt[i][M100_CourseMSTRt.ColWHName];
	String GetCourseGpCd			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseGpCd];
	String GetCourseGpName			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseGpName];
	String GetCourseCd				= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseCd];
	String GetCourseName			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseName];
	String GetDriverWhCd			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColDriverWhCd];
	String GetDriverWhName			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColDriverWhName];
	String GetDriverCompanyCd		= (String)CourseMSTRt[i][M100_CourseMSTRt.ColDriverCompanyCd];
	String GetDriverCompanyName		= (String)CourseMSTRt[i][M100_CourseMSTRt.ColDriverCompanyName];
	String GetDriverCd				= (String)CourseMSTRt[i][M100_CourseMSTRt.ColDriverCd];
	String GetDriverName			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColDriverName];
	int GetSetBinNo					= (int)CourseMSTRt[i][M100_CourseMSTRt.ColSetBinNo];
	String GetEntryDate				= (String)CourseMSTRt[i][M100_CourseMSTRt.ColEntryDate];
	String GetUpdateDate			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColUpdateDate];
	String GetEntryUser				= (String)CourseMSTRt[i][M100_CourseMSTRt.ColEntryUser];
	String GetUpdateUser			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColUpdateUser];
	int GetOnePitOneDeliveryFg		= (String)CourseMSTRt[i][M100_CourseMSTRt.ColOnePitOneDeliveryFg];
	
	*/
	static final int ColWhCd					=  0;
	static final int ColWHName					=  1;
	static final int ColCourseGpCd			=  2;
	static final int ColCourseGpName			=  3;
	static final int ColCourseCd				=  4;
	static final int ColCourseName			=  5;
	static final int ColDriverWhCd			=  6;
	static final int ColDriverWhName			=  7;
	static final int ColDriverCompanyCd		=  8;
	static final int ColDriverCompanyName	=  9;
	static final int ColDriverCd				= 10;
	static final int ColDriverName			= 11;
	static final int ColSetBinNo				= 12;
	static final int ColEntryDate				= 13;
	static final int ColUpdateDate			= 14;
	static final int ColEntryUser				= 15;
	static final int ColUpdateUser			= 16;
	static final int ColOnePitOneDeliveryFg	= 17;
	
	static final int ColSearchWhCd					=  0;
	static final int ColSearchWHName					=  1;
	static final int ColSearchCourseGpCd				=  2;
	static final int ColSearchCourseGpName			=  3;
	static final int ColSearchCourseCd				=  4;
	static final int ColSearchCourseName				=  5;
	static final int ColSearchDriverWhCd				=  6;
	static final int ColSearchDriverWhName			=  7;
	static final int ColSearchDriverCompanyCd		=  8;
	static final int ColSearchDriverCompanyName		=  9;
	static final int ColSearchDriverCd				= 10;
	static final int ColSearchDriverName				= 11;
	static final int ColSearchSetBinNo				= 12;
	static final int ColSearchEntryDateStr			= 13;
	static final int ColSearchEntryDateEnd			= 14;
	static final int ColSearchUpdateDateStr			= 15;
	static final int ColSearchUpdateDateEnd			= 16;
	
	public static Object[][] RtCourseMSTRt(){
		Object[][] RtCourseMSTRt = {
				  {"WhCd"					,ColWhCd						,"String"		,"出荷倉庫CD"			,"Key"	}
				 ,{"WHName"					,ColWHName						,"String"		,"出荷倉庫名"			,""		}
				 ,{"CourseGpCd"				,ColCourseGpCd				,"String"		,"コースグループCD"		,"Key"	}
				 ,{"CourseGpName"			,ColCourseGpName				,"String"		,"コースグループ名"		,""		}
				 ,{"CourseCd"				,ColCourseCd					,"String"		,"コースCd"				,"Key"	}
				 ,{"CourseName"				,ColCourseName				,"String"		,"コース名"				,""		}
				 ,{"DriverWhCd"				,ColDriverWhCd				,"String"		,"乗務員所属倉庫CD"		,""		}
				 ,{"DriverWhName"			,ColDriverWhName				,"String"		,"乗務員倉庫倉庫名"		,""		}
				 ,{"DriverCompanyCd"		,ColDriverCompanyCd			,"String"		,"運送会社CD"			,""		}
				 ,{"DriverCompanyName"		,ColDriverCompanyName		,"String"		,"運送会社名"			,""		}
				 ,{"DriverCd"				,ColDriverCd					,"String"		,"乗務員CD"				,""		}
				 ,{"DriverName"				,ColDriverName				,"String"		,"乗務員名"				,""		}
				 ,{"SetBinNo"				,ColSetBinNo					,"int"			,"二次配車便NO"			,""		}
				 ,{"EntryDate"				,ColEntryDate					,"DateTime"		,"登録日"				,""		}
				 ,{"UpdateDate"				,ColUpdateDate				,"DateTime"		,"更新日"				,""		}
				 ,{"EntryUser"				,ColEntryUser					,"String"		,"登録者"				,""		}
				 ,{"UpdateUser"				,ColUpdateUser				,"String"		,"更新者"				,""		}
				 ,{"OnePitOneDeliveryFg"	,ColOnePitOneDeliveryFg		,"int"			,"ピット割付フラグ"		,""		}
				};
		RtCourseMSTRt = B100_LanguageControl.RtControl(RtCourseMSTRt);
		return RtCourseMSTRt;
	}
	
	public static Object[][] DefinitionRt(){
		Object[][] Definition = {
					 {"String"		,null	,"Exact"			,ColSearchWhCd					,B100_DefaultVariable.SearchWhList				,"出荷倉庫CD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchWHName					,""													,"出荷倉庫名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchCourseGpCd				,""													,"コースグループCD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchCourseGpName			,""													,"コースグループ名"		,""		}
					,{"String"		,null	,"Exact"			,ColSearchCourseCd				,""													,"コースCd"				,""		}
					,{"String"		,null	,"Partial"			,ColSearchCourseName				,""													,"コース名"				,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverWhCd				,B100_DefaultVariable.SearchWhList				,"乗務員所属倉庫CD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverWhName			,""													,"乗務員倉庫倉庫名"		,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverCompanyCd		,B100_DefaultVariable.SearchShippingCompanyList	,"運送会社CD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverCompanyName		,""													,"運送会社名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverCd				,""													,"乗務員CD"				,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverName				,""													,"乗務員名"				,""		}
					,{"int"			,null	,"Exact"			,ColSearchSetBinNo				,""													,"二次配車便NO"			,""		}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchEntryDateStr			,""													,"登録日"				,"開始"	}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchEntryDateEnd			,""													,"登録日"				,"終了"	}
				 	,{"DateTime"	,null	,"RangeEnd"			,ColSearchUpdateDateStr			,""													,"更新日"				,"開始"	}
				 	,{"DateTime"	,null	,"RangeEnd"			,ColSearchUpdateDateEnd			,""													,"更新日"				,"終了"	}
					};		
		
		Definition = B100_LanguageControl.DefinitionControl(Definition);
		
		return Definition;
	}
	
	public static Object[][] CourseMSTRt(
			ArrayList<String>SearchWhCd
			,ArrayList<String>SearchWHName
			,ArrayList<String>SearchCourseGpCd
			,ArrayList<String>SearchCourseGpName
			,ArrayList<String>SearchCourseCd
			,ArrayList<String>SearchCourseName
			,ArrayList<String>SearchDriverWhCd
			,ArrayList<String>SearchDriverWhName
			,ArrayList<String>SearchDriverCompanyCd
			,ArrayList<String>SearchDriverCompanyName
			,ArrayList<String>SearchDriverCd
			,ArrayList<String>SearchDriverName
			,ArrayList<Integer>SearchSetBinNo
			,ArrayList<String>SearchEntryDateStr
			,ArrayList<String>SearchEntryDateEnd
			,ArrayList<String>SearchUpdateDateStr
			,ArrayList<String>SearchUpdateDateEnd
			,boolean AllSearch) {
		
		Object[][] Definition = DefinitionRt();
		
		for(int i=0;i<Definition.length;i++) {
			switch((int)Definition[i][3]) {
				case ColSearchWhCd:	
					Definition[i][1]	= SearchWhCd;
					break;
				case ColSearchWHName:	
					Definition[i][1]	= SearchWHName;
					break;
				case ColSearchCourseGpCd:	
					Definition[i][1]	= SearchCourseGpCd;
					break;
				case ColSearchCourseGpName:	
					Definition[i][1]	= SearchCourseGpName;
					break;
				case ColSearchCourseCd:	
					Definition[i][1]	= SearchCourseCd;
					break;
				case ColSearchCourseName:	
					Definition[i][1]	= SearchCourseName;
					break;
				case ColSearchDriverWhCd:	
					Definition[i][1]	= SearchDriverWhCd;
					break;
				case ColSearchDriverWhName:	
					Definition[i][1]	= SearchDriverWhName;
					break;
				case ColSearchDriverCompanyCd:	
					Definition[i][1]	= SearchDriverCompanyCd;
					break;
				case ColSearchDriverCompanyName:	
					Definition[i][1]	= SearchDriverCompanyName;
					break;
				case ColSearchDriverCd:	
					Definition[i][1]	= SearchDriverCd;
					break;
				case ColSearchDriverName:
					Definition[i][1]	= SearchDriverName;
					break;
				case ColSearchSetBinNo:	
					Definition[i][1]	= SearchSetBinNo;
					break;
				case ColSearchEntryDateStr:	
					Definition[i][1]	= SearchEntryDateStr;
					break;
				case ColSearchEntryDateEnd:	
					Definition[i][1]	= SearchEntryDateEnd;
					break;
				case ColSearchUpdateDateStr:	
					Definition[i][1]	= SearchUpdateDateStr;
					break;
				case ColSearchUpdateDateEnd:	
					Definition[i][1]	= SearchUpdateDateEnd;
					break;
				default:
					break;
			}
		}
		/*
		日付系検索最小は念のため00:00:00扱い
		日付系検索項目最大は一日進めて00:00:00扱い
		検索条件の重複除去
		*/
		Definition	= B100_ArraySearchControl.SearchDefinitionControl(Definition);
		
		for(int i=0;i<Definition.length;i++) {
			switch((int)Definition[i][3]) {
			case ColSearchWhCd:	
				SearchWhCd				= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchWHName:	
				SearchWHName			= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchCourseGpCd:	
				SearchCourseGpCd		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchCourseGpName:	
				SearchCourseGpName		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchCourseCd:	
				SearchCourseCd			= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchCourseName:	
				SearchCourseName		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchDriverWhCd:	
				SearchDriverWhCd		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchDriverWhName:	
				SearchDriverWhName		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchDriverCompanyCd:	
				SearchDriverCompanyCd	= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchDriverCompanyName:	
				SearchDriverCompanyName	= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchDriverCd:	
				SearchDriverCd			= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchDriverName:
					SearchDriverName	= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchSetBinNo:	
				SearchSetBinNo			= (ArrayList<Integer>)Definition[i][1];
				break;
			case ColSearchEntryDateStr:	
				SearchEntryDateStr		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchEntryDateEnd:	
				SearchEntryDateEnd		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchUpdateDateStr:	
				SearchUpdateDateStr		= (ArrayList<String>)Definition[i][1];
				break;
			case ColSearchUpdateDateEnd:	
				SearchUpdateDateEnd		= (ArrayList<String>)Definition[i][1];
				break;
			default:
				break;
			}
		}
		
		Object[][] rt = CourseMSTRtMain(
				SearchWhCd
				,SearchWHName
				,SearchCourseGpCd
				,SearchCourseGpName
				,SearchCourseCd
				,SearchCourseName
				,SearchDriverWhCd
				,SearchDriverWhName
				,SearchDriverCompanyCd
				,SearchDriverCompanyName
				,SearchDriverCd
				,SearchDriverName
				,SearchSetBinNo
				,SearchEntryDateStr
				,SearchEntryDateEnd
				,SearchUpdateDateStr
				,SearchUpdateDateEnd
				,AllSearch);
		
		return rt;
	}
	
	public static Object[][]  CourseMSTRtMain(
			ArrayList<String>SearchWhCd
			,ArrayList<String>SearchWHName
			,ArrayList<String>SearchCourseGpCd
			,ArrayList<String>SearchCourseGpName
			,ArrayList<String>SearchCourseCd
			,ArrayList<String>SearchCourseName
			,ArrayList<String>SearchDriverWhCd
			,ArrayList<String>SearchDriverWhName
			,ArrayList<String>SearchDriverCompanyCd
			,ArrayList<String>SearchDriverCompanyName
			,ArrayList<String>SearchDriverCd
			,ArrayList<String>SearchDriverName
			,ArrayList<Integer>SearchSetBinNo
			,ArrayList<String>SearchEntryDateStr
			,ArrayList<String>SearchEntryDateEnd
			,ArrayList<String>SearchUpdateDateStr
			,ArrayList<String>SearchUpdateDateEnd
			,boolean AllSearch) {
		boolean SearchKick = false;
		if(AllSearch) {SearchKick = true;}
		Object[][] rt = new Object[0][RtCourseMSTRt().length];
		
		String sql = "select "
				+"(KM0123_CourseMST.WhCd) as WhCd,\n"
				+"(WH.WHName) as WHName,\n"
				+"(KM0123_CourseMST.CourseGpCd) as CourseGpCd,\n"
				+"(KM0122_CourseGlpMST.CourseGpName) as CourseGpName,\n"
				+"(KM0123_CourseMST.CourseCd) as CourseCd,\n"
				+"(KM0123_CourseMST.CourseName) as CourseName,\n"
				+"(KM0123_CourseMST.DriverWhCd) as DriverWhCd,\n"
				+"(DWH.WHName) as DriverWhName,\n"
				+"(KM0123_CourseMST.DriverCompanyCd) as DriverCompanyCd,\n"
				+"(KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01) as DriverCompanyName,\n"
				+"(KM0123_CourseMST.DriverCd) as DriverCd,\n"
				+"(KM0020_USERMST.UserName01) as DriverName,\n"
				+"(KM0123_CourseMST.SetBinNo) as SetBinNo,\n"
				+"(KM0123_CourseMST.EntryDate) as EntryDate,\n"
				+"(KM0123_CourseMST.UpdateDate) as UpdateDate,\n"
				+"(KM0123_CourseMST.EntryUser) as EntryUser,\n"
				+"(KM0123_CourseMST.UpdateUser) as UpdateUser,\n"
				+"(KM0123_CourseMST.OnePitOneDeliveryFg) as OnePitOneDeliveryFg \n"
				
				+" from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0123_CourseMST \n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST as WH"
				+ " on(KM0123_CourseMST.WhCd = "+"WH.WHCD)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0122_CourseGlpMST"
				+ " on(KM0123_CourseMST.WhCd = KM0122_CourseGlpMST.WhCd"
				+ " and KM0123_CourseMST.CourseGpCd = KM0122_CourseGlpMST.CourseGpCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST as DWH"
				+ " on(KM0123_CourseMST.DriverWhCd = "+"DWH.WHCD)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0070_SHIPPINGCOMPANYMST"
				+ " on(KM0123_CourseMST.DriverCompanyCd = KM0070_SHIPPINGCOMPANYMST.ShippingCompanyCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0020_USERMST"
				+ " on(KM0123_CourseMST.DriverWhCd = KM0020_USERMST.WHCD"
				+ " and KM0123_CourseMST.DriverCompanyCd = KM0020_USERMST.ShippingCompanyCd"
				+ " and KM0123_CourseMST.DriverCd = KM0020_USERMST.UserCd)\n"
				
				+ " where 1=1 \n";
		
		if(null !=SearchWhCd && SearchWhCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchWhCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.WhCd =?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchWHName && SearchWHName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchWHName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " WH.WHName like ?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchCourseGpCd && SearchCourseGpCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseGpCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.CourseGpCd=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchCourseGpName && SearchCourseGpName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseGpName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0122_CourseGlpMST.CourseGpName like ?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchCourseCd && SearchCourseCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.CourseCd=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchCourseName && SearchCourseName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.CourseName like ?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchDriverWhCd && SearchDriverWhCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverWhCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.DriverWhCd=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchDriverWhName && SearchDriverWhName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverWhName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " DWH.WHName like ?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchDriverCompanyCd && SearchDriverCompanyCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverCompanyCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.DriverCompanyCd=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchDriverCompanyName && SearchDriverCompanyName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverCompanyName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName02 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName03 like ?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchDriverCd && SearchDriverCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.DriverCd=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchDriverName && SearchDriverName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0020_USERMST.UserName01 like ?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchSetBinNo && SearchSetBinNo.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchSetBinNo.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.SetBinNo=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchEntryDateStr && SearchEntryDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.EntryDate>=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchEntryDateEnd && SearchEntryDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.EntryDate<=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchUpdateDateStr && SearchUpdateDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.UpdateDate>=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchUpdateDateEnd && SearchUpdateDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.EntryDate<=?";
			}
			sql = sql +")\n";
		}
		
		
		sql = sql + " order by KM0123_CourseMST.WhCd,KM0123_CourseMST.CourseGpCd,KM0123_CourseMST.CourseCd \n";
		
		//System.out.println(sql);
		
		if(SearchKick) {
			A100_DbConnect.DB_CONN("NYANKO");
			
			ResultSet rset01 = null;
			PreparedStatement stmt01 = null;
			try {
				stmt01 = A100_DbConnect.conn.prepareStatement(sql);
				int StmtCount = 0;
				
				if(null !=SearchWhCd && SearchWhCd.size()>0) {
					for(int i=0;i<SearchWhCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchWhCd.get(i)+"");
					}
				}
				
				if(null !=SearchWHName && SearchWHName.size()>0) {
					for(int i=0;i<SearchWHName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchWHName.get(i)+"%");
					}
				}
				
				if(null !=SearchCourseGpCd && SearchCourseGpCd.size()>0) {
					for(int i=0;i<SearchCourseGpCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchCourseGpCd.get(i)+"");
					}
				}
				
				if(null !=SearchCourseGpName && SearchCourseGpName.size()>0) {
					for(int i=0;i<SearchCourseGpName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchCourseGpName.get(i)+"%");
					}
				}
				
				if(null !=SearchCourseCd && SearchCourseCd.size()>0) {
					for(int i=0;i<SearchCourseCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchCourseCd.get(i)+"");
					}
				}
				
				if(null !=SearchCourseName && SearchCourseName.size()>0) {
					for(int i=0;i<SearchCourseName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchCourseName.get(i)+"%");
					}
				}
				
				if(null !=SearchDriverWhCd && SearchDriverWhCd.size()>0) {
					for(int i=0;i<SearchDriverWhCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverWhCd.get(i)+"");
					}
				}
				
				if(null !=SearchDriverWhName && SearchDriverWhName.size()>0) {
					for(int i=0;i<SearchDriverWhName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverWhName.get(i)+"%");
					}
				}
				
				if(null !=SearchDriverCompanyCd && SearchDriverCompanyCd.size()>0) {
					for(int i=0;i<SearchDriverCompanyCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverCompanyCd.get(i)+"");
					}
				}
				
				if(null !=SearchDriverCompanyName && SearchDriverCompanyName.size()>0) {
					for(int i=0;i<SearchDriverCompanyName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverCompanyName.get(i)+"%");
					}
				}
				
				if(null !=SearchDriverCd && SearchDriverCd.size()>0) {
					for(int i=0;i<SearchDriverCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverCd.get(i)+"");
					}
				}
				
				if(null !=SearchDriverName && SearchDriverName.size()>0) {
					for(int i=0;i<SearchDriverName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverName.get(i)+"%");
					}
				}
				
				if(null !=SearchSetBinNo && SearchSetBinNo.size()>0) {
					for(int i=0;i<SearchSetBinNo.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchSetBinNo.get(i)+"");
					}
				}
				
				if(null !=SearchEntryDateStr && SearchEntryDateStr.size()>0) {
					for(int i=0;i<SearchEntryDateStr.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchEntryDateStr.get(i)+"");
					}
				}
				
				if(null !=SearchEntryDateEnd && SearchEntryDateEnd.size()>0) {
					for(int i=0;i<SearchEntryDateEnd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchEntryDateEnd.get(i)+"");
					}
				}
				
				if(null !=SearchUpdateDateStr && SearchUpdateDateStr.size()>0) {
					for(int i=0;i<SearchUpdateDateStr.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUpdateDateStr.get(i)+"");
					}
				}
				
				if(null !=SearchUpdateDateEnd && SearchUpdateDateEnd.size()>0) {
					for(int i=0;i<SearchUpdateDateEnd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUpdateDateEnd.get(i)+"");
					}
				}
				
				rset01 = stmt01.executeQuery();
				
				rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtCourseMSTRt());
				
				if(rset01!=null){rset01.close();}
				if(stmt01!=null){stmt01.close();}
			}catch (SQLException e) {
				e.printStackTrace();
			}finally{
				try {
					if(rset01!=null){rset01.close();}
					if(stmt01!=null){stmt01.close();}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			A100_DbConnect.close();
		}
		return rt;
	}
	
}